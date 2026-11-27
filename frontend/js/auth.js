const messageEl=document.getElementById("formMessage");
const showAuthMessage=(text,error=false)=>{messageEl.textContent=text;messageEl.style.color=error?"#c0392b":"#16804a";};
const fillDemoCredentialsButton=document.getElementById("fillDemoCredentials");
if(fillDemoCredentialsButton)fillDemoCredentialsButton.addEventListener("click",()=>{
 document.getElementById("email").value="admin@parkease.com";
 document.getElementById("password").value="Admin@123";
});
const loginForm=document.getElementById("loginForm");
if(loginForm)loginForm.addEventListener("submit",async e=>{
 e.preventDefault();showAuthMessage("Signing in...");
 try{const result=await apiRequest("/auth/login",{method:"POST",body:JSON.stringify({email:document.getElementById("email").value,password:document.getElementById("password").value})});
 if(document.body.dataset.loginRole&&result.role!==document.body.dataset.loginRole)throw new Error("This account does not have admin access.");
 localStorage.setItem("parkease_token",result.token);localStorage.setItem("parkease_user",JSON.stringify(result));
 location.href=result.role==="ADMIN"?"../admin/dashboard.html":"dashboard.html";
 }catch(err){showAuthMessage(err.message,true);}
});
const registerForm=document.getElementById("registerForm");
if(registerForm)registerForm.addEventListener("submit",async e=>{
 e.preventDefault();showAuthMessage("Creating your account...");
 try{const result=await apiRequest("/auth/register",{method:"POST",body:JSON.stringify({name:document.getElementById("name").value,email:document.getElementById("email").value,phone:document.getElementById("phone").value,password:document.getElementById("password").value})});
 localStorage.setItem("parkease_token",result.token);localStorage.setItem("parkease_user",JSON.stringify(result));location.href="dashboard.html";
 }catch(err){showAuthMessage(err.message,true);}
});
