let selectedSlotId=null;
const $=id=>document.getElementById(id);
function toLocalInput(date){const d=new Date(date.getTime()-date.getTimezoneOffset()*60000);return d.toISOString().slice(0,16);}
async function loadLocations(){
 const list=$("locationList"),select=$("locationSelect");
 try{const locations=await apiRequest("/locations");list.innerHTML="";select.innerHTML='<option value="">Choose location</option>';
 locations.forEach(loc=>{const op=document.createElement("option");op.value=loc.id;op.textContent=loc.name;select.appendChild(op);
 const item=document.createElement("div");item.className="location-item";item.innerHTML='<div class="location-icon">🅿️</div><div class="info"><h4></h4><p></p><span class="available-count"></span></div><button class="btn btn-primary choose-location">View slots</button>';
 item.querySelector("h4").textContent=loc.name;item.querySelector("p").textContent=`${loc.address} • ₹${loc.pricePerHour}/hour • ${loc.openingHours}`;item.querySelector(".available-count").textContent=`${loc.totalSlots} total slots`;
 item.querySelector("button").onclick=()=>{select.value=loc.id;$("slots").scrollIntoView({behavior:"smooth"});loadSlots();};list.appendChild(item);});
 }catch(e){list.textContent=e.message;}
}
async function loadHistory(){
 try{const rows=await apiRequest("/bookings/mine"),body=$("bookingHistory");body.innerHTML="";
 if(!rows.length){body.innerHTML='<tr><td colspan="6">No bookings yet.</td></tr>';return;}
 rows.forEach(b=>{const tr=document.createElement("tr");[new Date(b.startTime).toLocaleString(),b.location,b.slotNumber,`${((new Date(b.endTime)-new Date(b.startTime))/3600000).toFixed(1)} hrs`,`₹${b.amount}`,b.status].forEach(v=>{const td=document.createElement("td");td.textContent=v;tr.appendChild(td);});
 if(["PENDING","APPROVED"].includes(b.status)){const td=document.createElement("td"),btn=document.createElement("button");btn.className="btn btn-outline";btn.textContent="Cancel";btn.onclick=async()=>{try{await apiRequest(`/bookings/${b.id}/cancel`,{method:"PUT"});loadHistory();}catch(e){alert(e.message);}};td.appendChild(btn);tr.appendChild(td);}body.appendChild(tr);});
 }catch(e){$("bookingHistory").innerHTML=`<tr><td colspan="6">${e.message}</td></tr>`;}
}
async function loadSlots(){
 selectedSlotId=null;$("bookBtn").disabled=true;
 const loc=$("locationSelect").value,start=$("startTime").value,end=$("endTime").value,grid=$("slotGrid");
 if(!loc||!start||!end||new Date(end)<=new Date(start)){grid.textContent="Choose a location and valid start/end time.";return;}
 try{const slots=await apiRequest(`/locations/${loc}/slots?startTime=${encodeURIComponent(start+":00")}&endTime=${encodeURIComponent(end+":00")}`);grid.innerHTML="";
 slots.forEach(slot=>{const btn=document.createElement("button");btn.type="button";btn.className=`slot ${slot.available?"available":"occupied"}`;btn.innerHTML=`<small>${slot.slotNumber}</small><b>${slot.available?"Free":"Booked"}</b>`;btn.disabled=!slot.available;
 btn.onclick=()=>{grid.querySelectorAll(".slot").forEach(x=>x.classList.remove("selected"));btn.classList.add("selected");selectedSlotId=slot.id;$("bookBtn").disabled=false;};grid.appendChild(btn);});
 if(!slots.length)grid.textContent="No slots configured."; }catch(e){grid.textContent=e.message;}
}
document.addEventListener("DOMContentLoaded",()=>{
 if(!apiToken()){location.href="login.html";return;}
 const user=JSON.parse(localStorage.getItem("parkease_user")||"{}");$("welcomeHeading").textContent=`Welcome, ${user.name||"Driver"} 👋`;
 const now=new Date();$("startTime").value=toLocalInput(new Date(now.getTime()+30*60000));$("endTime").value=toLocalInput(new Date(now.getTime()+150*60000));
 $("checkSlotsBtn").onclick=loadSlots;$("logoutBtn").onclick=logoutParkEase;
 $("bookBtn").onclick=async()=>{if(!selectedSlotId)return;try{const result=await apiRequest("/bookings",{method:"POST",body:JSON.stringify({slotId:selectedSlotId,startTime:$("startTime").value+":00",endTime:$("endTime").value+":00"})});$("bookingMessage").textContent=`Booking #${result.id} created. Amount ₹${result.amount}. Status: ${result.status}.`;await loadSlots();await loadHistory();}catch(e){$("bookingMessage").textContent=e.message;}};
 loadLocations();loadHistory();
});
