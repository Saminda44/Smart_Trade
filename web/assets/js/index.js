async function checkSignIn() {

    const response = await fetch("checkSignIn");

    if (response.ok) {

        const json = await response.json();
        console.log(json);
        
        const response_DTO = json.response_DTO;

        if (response_DTO.success) {
            //signed in
            
            const user = response_DTO.content;
            console.log(user);
            
            let st_quick_link = document.getElementById("st-quick-link");
            
            let st_quick_link_li_1 = document.getElementById("st-quick-link-li-1");
            st_quick_link_li_1.remove();
            
            let st_quick_link_li_2 = document.getElementById("st-quick-link-li-2");
            st_quick_link_li_2.remove();
            
            let new_li_tag1 = document.createElement("li");
            let new_li_tag = document.createElement("a");
            new_li_tag.href = "#";
            new_li_tag.innerHTML = user.first_name+ " " + user.last_name;
            new_li_tag1.appendChild(new_li_tag);
            st_quick_link.appendChild(new_li_tag1);
            
            let st_button_1 = document.getElementById("st-button-1");
            st_button_1.href = "SignOut";
            st-button-1.InnerHTML = "Sign Out";
            
            let st_div_1 = document.getElementById("st-div-1");
            st_div_1.remove();
            
        } else {
            //not signed in
        }
        
        //display last 3 products
        const productList = json.products;
        
        let i = 1;
        
        productList.forEach(product => {
            
            document.getElementById("st-product-title-"+i).innerHTML = product.title;
            document.getElementById("st-product-link-"+i).href = "single-product.html?id=" + product.id;
            document.getElementById("st-product-image-"+i).src = "product-images/"+product.id+"/image1.png";
            document.getElementById("st-product-price-"+i).innerHTML = new Intl.NumberFormat(
                        "en-US",
                        {
                            minimumFractionDigits: 2
                        }
                ).format(product.price);
            i++;

        });

    }

}

async function viewCart(){
    
    const response = await fetch("cart.html");
    
    if(response.ok){
        
        const cartHtmlText = await response.text();
        
        const parser = new DOMParser();
        const cartHtml = parser.parseFromString(cartHtmlText,"text/html");
        
        const cart_main = cartHtml.querySelector("#cart-main");
        
        document.querySelector("#cart-main").innerHTML = cart_main.innerHTML;
        loadCartItems();
        
    }
    
}