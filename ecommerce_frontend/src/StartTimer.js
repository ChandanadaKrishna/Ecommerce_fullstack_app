const StartTimer=()=>{
    const data=localStorage.getItem("loginTime");
    if(!data){
        return false;
    }
    const now=Date.now();
    const sessionTime=30*60*1000;
    let timePassed=now-Number(data)
    let timeRemain=sessionTime-timePassed

    if(timeRemain <=0){
         localStorage.removeItem("loginTime");
         localStorage.clear();
         return 
    }
    setTimeout(()=>{
        localStorage.removeItem("loginTime");
        localStorage.clear();   
    },timeRemain) 
}
export default StartTimer;