const menuBtn = document.getElementById("menuBtn");
if(menuBtn){
  menuBtn.addEventListener("click",()=>{
    const nav=document.querySelector(".navbar nav");
    nav.style.display=nav.style.display==="flex"?"none":"flex";
    nav.style.position="absolute"; nav.style.top="76px"; nav.style.left="0"; nav.style.right="0";
    nav.style.background="#fff"; nav.style.padding="20px"; nav.style.flexDirection="column";
  });
}
document.querySelectorAll(".slot.available").forEach(slot=>{
  slot.addEventListener("click",()=> {
    document.querySelectorAll(".slot.available").forEach(s=>s.classList.remove("selected"));
    slot.classList.add("selected");
  });
});
