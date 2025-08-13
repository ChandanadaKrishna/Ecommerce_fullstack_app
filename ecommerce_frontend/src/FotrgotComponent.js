import axios from "axios";
import React, { useState } from "react";

const ForgotComponent = () => {
   const [msg,setMsg] =useState("")
    const handleSubmit= (e)=>{
        e.preventDefault()
        const formData = new FormData(e.target)
        const email=formData.get("email")
        axios.post(`http://localhost:4444/customer/forgot-password/${email}`)
        .then((res)=>{
            console.log(res.data)
            if(res.data ==="invalid email!"){
            setMsg("invalid email!")
            }else{
                setMsg(res.data)
            }
        })
        .catch((err)=>[
            setMsg("please try again...")
        ])
    }

    

    return (
        <div className='container d-flex justify-content-center'>
        <div style={{ width: "100%",maxWidth:"500px", margin: "100px auto", padding: "30px 40px", border: "1px solid gray"}}>
            
            <form class="row g-3" onSubmit={handleSubmit}>
            {msg && <p>{msg}</p>}
                <div class="col-12">
                    <label for="inputAddress2" class="form-label">Email</label>
                    <input type="email" name="email" class="form-control" id="inputAddress2" placeholder="Apartment, studio, or floor" />
                </div>
                <button className="btn btn-primary col-2 w-100" style={{margin:"10px auto"}}>submit</button>
            </form>
        </div >
         </div>
    )
}

export default ForgotComponent;