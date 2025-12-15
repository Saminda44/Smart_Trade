async function loadCartItems() {

    const response = await fetch("LoadCartItems");

    const popup = Notification();

    if (response.ok) {

        const json = await response.json();

        if (json.length == 0) {

            popup.error({
                message: "Your Cart is Empty"
            });

            window.location = "index.html";

        } else {

            let cartItemContainer = document.getElementById("cart-item-container");
            let cartItemRow = document.getElementById("cart-item-row");

            cartItemContainer.innerHTML = "";
            
            let totalQty = 0;
            let total = 0;

            json.forEach(item => {
                
                let itemSubTotal = item.product.price * item.qty;
                
                totalQty += item.qty; 
                total + itemSubTotal;
                
                let cartItemRowClone = cartItemRow.cloneNode(true);
                cartItemRowClone.querySelector("#cart-item-a").href = "single-product.html?id=" + item.product.id;
                cartItemRowClone.querySelector("#cart-item-img").src = "product-images/" + item.product.id + "/image1.png";
                cartItemRowClone.querySelector("#cart-item-title").innerHTML = item.product.title;
                cartItemRowClone.querySelector("#cart-item-price").innerHTML = new Intl.NumberFormat(
                        "en-US",
                        {
                            minimumFractionDigits: 2
                        }
                ).format(item.product.price);
                cartItemRowClone.querySelector("#cart-item-qty").value = item.qty;
                cartItemRowClone.querySelector("#cart-item-subtotal").innerHTML = new Intl.NumberFormat(
                        "en-US",
                        {
                            minimumFractionDigits: 2
                        }
                ).format(item.product.price*item.qty);
                
                cartItemContainer.appendChild(cartItemRowClone);
                
                cartItemRowClone.querySelector("#cart-total-qty").value = totalQty;
                cartItemRowClone.querySelector("#cart-total").innerHTML = new Intl.NumberFormat(
                        "en-US",
                        {
                            minimumFractionDigits: 2
                        }
                ).format(total);
                
            });

        }

    } else {
        popup.error({
            message: "Unable to process your request"
        });
    }

}


