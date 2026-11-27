document.addEventListener("DOMContentLoaded",async()=>{
 if(!apiToken()){location.href="login.html";return;}
 const user=JSON.parse(localStorage.getItem("parkease_user")||"{}");if(user.role!=="ADMIN"){location.href="login.html";return;}
 document.getElementById("logoutBtn").onclick=logoutParkEase;
 try{const stats=await apiRequest("/admin/stats");document.getElementById("totalBookings").textContent=stats.totalBookings;document.getElementById("totalSlots").textContent=stats.totalSlots;document.getElementById("pendingBookings").textContent=stats.pendingBookings;document.getElementById("locationCount").textContent=stats.locations;
 const pending=await apiRequest("/admin/bookings/pending"),body=document.getElementById("pendingRows");body.innerHTML="";
 if(!pending.length){body.innerHTML='<tr><td colspan="7">No pending requests.</td></tr>';return;}
 pending.forEach(b=>{const tr=document.createElement("tr");[b.userName,b.email,b.location,b.slotNumber,`${new Date(b.startTime).toLocaleString()} - ${new Date(b.endTime).toLocaleTimeString()}`,"Pending"].forEach(v=>{const td=document.createElement("td");td.textContent=v;tr.appendChild(td);});
 const td=document.createElement("td"),approve=document.createElement("button");approve.className="btn btn-primary";approve.textContent="Approve";approve.onclick=async()=>{try{await apiRequest(`/admin/bookings/${b.id}/approve`,{method:"PUT"});tr.remove();}catch(e){alert(e.message);}};
 const reject=document.createElement("button");reject.className="btn btn-outline";reject.textContent="Reject";reject.style.marginLeft="6px";reject.onclick=async()=>{try{await apiRequest(`/admin/bookings/${b.id}/reject`,{method:"PUT"});tr.remove();}catch(e){alert(e.message);}};td.append(approve,reject);tr.appendChild(td);body.appendChild(tr);});
 }catch(e){document.getElementById("pendingRows").innerHTML=`<tr><td colspan="7">${e.message}</td></tr>`;}
});
