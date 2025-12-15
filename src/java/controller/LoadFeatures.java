package controller;

import com.google.gson.Gson;
import com.google.gson.JsonObject;
import dto.Response_DTO;
import entity.Category;
import entity.Color;
import entity.Condition;
import entity.Model;
import entity.Storage;
import java.io.IOException;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import model.HibernateUtil;
import org.hibernate.Criteria;
import org.hibernate.Session;
import org.hibernate.criterion.Order;

@WebServlet(name = "LoadFeatures", urlPatterns = {"/LoadFeatures"})
public class LoadFeatures extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)throws ServletException, IOException {
        
        Response_DTO response_DTO = new Response_DTO();
        Gson gson = new Gson();
        
        Session session = HibernateUtil.getSessionFactory().openSession();
        
        //search category from DB
        Criteria criteria1 = session.createCriteria(Category.class);
        criteria1.addOrder(Order.asc("name"));
        List<Category> categoryList = criteria1.list();
        
        //search model from DB
        Criteria criteria2 = session.createCriteria(Model.class);
        criteria2.addOrder(Order.asc("name"));
        List<Model> modelList = criteria2.list();
        
        //search color from DB
        Criteria criteria3 = session.createCriteria(Color.class);
        criteria3.addOrder(Order.asc("name"));
        List<Color> colorList = criteria3.list();
        
        //search storage from DB
        Criteria criteria4 = session.createCriteria(Storage.class);
        criteria4.addOrder(Order.asc("id"));
        List<Storage> storageList = criteria4.list();
        
        //search condition from DB
        Criteria criteria5 = session.createCriteria(Condition.class);
        criteria5.addOrder(Order.asc("value"));
        List<Condition> conditionList = criteria5.list();
        
        //add above search lists to json object
        JsonObject jsonObject = new JsonObject();
        jsonObject.add("categoryList", gson.toJsonTree(categoryList));
        jsonObject.add("modelList", gson.toJsonTree(modelList));
        jsonObject.add("colorList", gson.toJsonTree(colorList));
        jsonObject.add("storageList", gson.toJsonTree(storageList));
        jsonObject.add("conditionList", gson.toJsonTree(conditionList));
        
        response.setContentType("application/json");
        response.getWriter().write(gson.toJson(jsonObject));
        
        session.close();

    }

}
