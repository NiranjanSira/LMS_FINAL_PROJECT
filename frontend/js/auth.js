function login(){
fetch("http://localhost:8080/api/auth/login",{
method:"POST",
headers:{"Content-Type":"application/json"},
body:JSON.stringify({username:username.value,password:password.value})
})
.then(r=>r.json())
.then(d=>{
if(d.role==="ADMIN") location="admin.html";
else location="user.html";
})
.catch(()=>alert("Invalid login"));
}