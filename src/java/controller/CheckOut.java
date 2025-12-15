package controller;

import com.google.gson.Gson;
import com.google.gson.JsonObject;
import dto.User_DTO;
import entity.Address;
import entity.Cart;
import entity.City;
import entity.OrderItem;
import entity.OrderStatus;
import entity.Product;
import entity.User;
import java.io.IOException;
import java.util.Date;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import model.HibernateUtil;
import model.Validations;
import org.hibernate.Criteria;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.criterion.Order;
import org.hibernate.criterion.Restrictions;

@WebServlet(name = "CheckOut", urlPatterns = {"/CheckOut"})
public class CheckOut extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

        Gson gson = new Gson();

        JsonObject requestJsonObject = gson.fromJson(request.getReader(), JsonObject.class);
        HttpSession httpSession = request.getSession();
        Session session = HibernateUtil.getSessionFactory().openSession();

        JsonObject responseJsonObject = new JsonObject();
        responseJsonObject.addProperty("success", false);

        Transaction transaction = session.beginTransaction();

        boolean isCurrentAddress = requestJsonObject.get("isCurrentAddress").getAsBoolean();
        String first_name = requestJsonObject.get("first_name").getAsString();
        String last_name = requestJsonObject.get("last_name").getAsString();
        String city_id = requestJsonObject.get("city").getAsString();
        String address1 = requestJsonObject.get("address1").getAsString();
        String address2 = requestJsonObject.get("address2").getAsString();
        String postal_code = requestJsonObject.get("postal_code").getAsString();
        String mobile = requestJsonObject.get("mobile").getAsString();

        if (httpSession.getAttribute("user") != null) {
            //user signed in

            //get user from db
            User_DTO user_DTO = (User_DTO) httpSession.getAttribute("user");
            Criteria criteria1 = session.createCriteria(User.class);
            criteria1.add(Restrictions.eq("email", user_DTO.getEmail()));
            User user = (User) criteria1.uniqueResult();

            if (isCurrentAddress) {
                //get current address

                //get user's last address from db
                Criteria criteria2 = session.createCriteria(Address.class);
                criteria2.add(Restrictions.eq("user", user));
                criteria2.addOrder(Order.desc("id"));
                criteria2.setMaxResults(1);

                if (criteria2.list().isEmpty()) {
                    //Current address not found.Please create a new address
                    responseJsonObject.addProperty("message", "Current address not found.Please create a new address");
                } else {
                    //Get current address found
                    Address address = (Address) criteria2.list().get(0);

                    //***complete checkout process
                    saveOrders(session, transaction, user, address, responseJsonObject);
                }

            } else {
                //create new address

                if (first_name.isEmpty()) {
                    responseJsonObject.addProperty("message", "Please Fill Your First Name");
                } else if (last_name.isEmpty()) {
                    responseJsonObject.addProperty("message", "Please Fill Your Last Name");
                } else if (!Validations.isInteger(city_id)) {
                    responseJsonObject.addProperty("message", "Invalid city Selected");
                } else {
                    //check City from DB

                    Criteria criteria3 = session.createCriteria(City.class);
                    criteria3.add(Restrictions.eq("id", Integer.parseInt(city_id)));

                    if (criteria3.list().isEmpty()) {
                        responseJsonObject.addProperty("message", "Invalid city Selected");
                    } else {
                        //city found
                        City city = (City) criteria3.list().get(0);

                        if (address1.isEmpty()) {
                            responseJsonObject.addProperty("message", "Please Fill Address Line 1");
                        } else if (address2.isEmpty()) {
                            responseJsonObject.addProperty("message", "Please Fill Address Line 1");
                        } else if (postal_code.isEmpty()) {
                            responseJsonObject.addProperty("message", "Please Fill Postal Code");
                        } else if (postal_code.length() > 5) {
                            responseJsonObject.addProperty("message", "Invalid Postal Code");
                        } else if (mobile.isEmpty()) {
                            responseJsonObject.addProperty("message", "Please Fill Your Mobile Nimber");
                        } else if (!Validations.isMobileNumberValid(mobile)) {
                            responseJsonObject.addProperty("message", "Invalid Mobile Nimber");
                        } else {
                            //create new address

                            Address address = new Address();
                            address.setCity(city);
                            address.setFirst_name(first_name);
                            address.setLast_name(last_name);
                            address.setLine1(address1);
                            address.setLine2(address2);
                            address.setMobile(mobile);
                            address.setPostal_code(postal_code);
                            address.setUser(user);
                            session.save(address);

                        }

                    }

                }

            }

        } else {
            //user not signed in
            responseJsonObject.addProperty("message", "User not signed in");
        }

        response.setContentType("application/json");
        response.getWriter().write(gson.toJson(responseJsonObject));

    }

    private void saveOrders(Session session, Transaction transaction, User user, Address address, JsonObject responseJsonObject) {
        try {
            //Create Order in DB
            entity.Orders order = new entity.Orders();
            order.setAddress(address);
            order.setDatetime(new Date());
            order.setUser(user);
            session.save(order);

            //Get Cart Items
            Criteria criteria4 = session.createCriteria(Cart.class);
            criteria4.add(Restrictions.eq("user", user));
            List<Cart> cartList = criteria4.list();

            //Get order Status (1=paid) from DB
            OrderStatus orderStatus = (OrderStatus) session.get(OrderStatus.class, 1);

            for (Cart cartItem : cartList) {

                //Get Product
                Product product = cartItem.getProduct();

                OrderItem orderItem = new OrderItem();
                orderItem.setOrder(order);
                orderItem.setOrderStatus(orderStatus);
                orderItem.setProduct(cartItem.getProduct());
                orderItem.setQty(cartItem.getQty());
                session.save(orderItem);

                //Update Product Qty in DB
                product.setQty(product.getQty() - cartItem.getQty());
                session.update(product);

                //Delete cart items from DB
                session.delete(cartItem);

            }
            transaction.commit();

            responseJsonObject.addProperty("success", true);
            responseJsonObject.addProperty("message", "Checkout Completed");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

}
