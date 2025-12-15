async function loadData(){
    
    const response = await fetch("LoadData");
    
    const popup = Notification();

    if (response.ok) {
        
        const json = await response.json();
        
        //load Category List
        function loadOption("category", json.categoryList,"name");
        
        //load Condition List
        function loadOption("condition", json.conditionList,"name");
        
        //load Color List
//        function loadOption("condition", json.conditionList);

        //load Storage List
        function loadOption("storage", json.storageList,"value");
            
    }else{
        popup.error({
            message: "Try Again Later"
        });
    }
    
}

function loadOption(prefix, dataList, property){
    let options = document.getElementById(prefix+"-options");
    let condition_li = document.getElementById(prefix+"-li");
    options.innerHTML = "";
        
    dataList.forEach(data => {
        let li_clone = condition_li.cloneNode(true);
        
        if(prefix = "color"){
            li_clone.style.borderColor = data[property];
            li_clone.querySelectorAll("#"+prefix+"-a").style.backgroundColor = data[property];
        }else{
            li_clone.querySelectorAll("#"+prefix+"-a").innerHTML = data[property];
        }
        
        options.appendChild(li_clone);
    });
        
    const all_li = document.querySelectorAll("#"+prefix+"-options li");
    all_li.forEach(x => {
        x.addEventListener('click', function() {
            all_li.forEach(y => y.classList.remove('chosen'));
            this.classList.add('chosen');
        });
    });
}