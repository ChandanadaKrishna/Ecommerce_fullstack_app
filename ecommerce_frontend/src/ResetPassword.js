import axios from "axios";
import React, { useState } from "react";
import { useNavigate, useParams } from "react-router-dom";
import './LoginComponent.css'

const ResetPassword = () => {
 const navigate=   useNavigate();
    const [nmsg,setNMsg]=useState();
    const [cmsg,setCMsg]=useState();
    const [checkPassword,setCheckpassword]=useState("")
  const {email} = useParams();
    const handleSubmit = (e) => {
        e.preventDefault();
   const formData=new FormData(e.target)
   const pattern = /^(?=.*[A-Za-z])(?=.*\d)(?=.*[@$!%*?&])[A-Za-z\d@$!%*?&]{8,}$/;

   const newpassword=formData.get("newpassword")
   const confirmpassword=formData.get("repeatpassword")
   if(!pattern.test(newpassword)){
    setNMsg("Password must be at least 8 characters Include one uppercase, one lowercase, one number, and one special character.")
    return
   }
   if(!pattern.test(confirmpassword)){
    setCMsg("Password must be at least 8 characters Include one uppercase, one lowercase, one number, and one special character.")
    return
   }
   

   const myFormData= {
    newPassword:newpassword,
    confirmPassword:confirmpassword,
    email:email
   }
   if( myFormData.newPassword !== myFormData.confirmPassword){
    setCheckpassword("new password must be match with repeat password")
    return
   }
   
   axios.post(`http://localhost:4444/customer/reset-password/${email}`,myFormData)
   .then((res)=>{
    console.log(res.data)
    if(res.data === "password reset sucessfully"){
        navigate('/login')
    }
   })
   .catch(err=>{
    setCheckpassword("please tey again...")
   })

    }
    return (
        <div style={{margin:"120px auto 10px",width:"400px"}}>
            <form class="row g-3" onSubmit={handleSubmit}>
                 {checkPassword && <p style={{ color: "red" }}>{checkPassword}</p>}
                <h2 style={{ textAlign: "center" }}>Login Here</h2>
                
                <div class="col-12">
                    <label for="inputAddress2" class="form-label">Email</label>
                    <input type="email"  value={email} class="form-control" id="inputAddress2"  />
                </div>
                <div class="col-12">
                    <label for="inputAddress2" class="form-label">New Password</label>
                    <input type="password" name="newpassword" class="form-control" id="inputAddress2" placeholder="enter new password" />
                    {nmsg && <p style={{color:"red"}}>{nmsg}</p>}
                </div>

                <div class="col-12">
                    <label for="inputAddress2" class="form-label">Repeat New Password</label>
                    <input type="password" name="repeatpassword" class="form-control" id="inputAddress2" placeholder="enter repeat password" />
                    {cmsg && <p style={{color:"red"}}>{cmsg}</p>}
                </div>
                <div className="col-12 login-bottom">
                    <button type="submit" class="btn btn-primary col-12 loginbtn">Reset password</button>
                </div>
            </form>
        </div>
    )
}

export default ResetPassword;