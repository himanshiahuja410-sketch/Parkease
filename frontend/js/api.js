const API_BASE=`http://${location.hostname||"localhost"}:8080/api`;
const apiToken=()=>localStorage.getItem("parkease_token");
async function apiRequest(path,options={}){
 const headers={"Content-Type":"application/json",...(options.headers||{})};
 if(apiToken()) headers.Authorization=`Bearer ${apiToken()}`;
 let response;
 try{response=await fetch(`${API_BASE}${path}`,{...options,headers});}
 catch(e){throw new Error("Cannot reach the ParkEase server at "+API_BASE+". Start the backend (mvn spring-boot:run) and check http://localhost:8080/api/health opens.");}
 const raw=await response.text();let data=null;try{data=raw?JSON.parse(raw):null}catch{data=raw}
 if(!response.ok)throw new Error((data&&(data.detail||data.message||data.error))||raw||`Request failed (${response.status})`);
 return data;
}
function logoutParkEase(){localStorage.removeItem("parkease_token");localStorage.removeItem("parkease_user");location.href="../user/login.html";}