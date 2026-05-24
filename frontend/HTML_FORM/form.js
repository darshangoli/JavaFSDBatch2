document.getElementById("signupForm").addEventListener("submit", function(e){
    e.preventDefault();

    let name = document.getElementById("name").value.trim();
    let age = document.getElementById("age").value;
    let email = document.getElementById("email").value.trim();
    let password = document.getElementById("password").value;
    let location = document.getElementById("location").value;

    if(name === ""){
        alert("Name is Required");
        return;
    }

    if(age === "" || age<=0){
        alert("enter the valid age");
        return;
    }

    if(!email.includes("@")){
        alert("Enter the valid email");
        return;
    }

    if(password.length < 6){
        alert("password must have atleast 6 charecters");
        return;
    }
    
})