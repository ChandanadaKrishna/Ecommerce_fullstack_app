import axios from "axios";
import React, { useState } from "react";
import './LoginComponent.css'
import { useLocation, useNavigate, useOutletContext } from "react-router-dom";

const RegistrationComponent = () => {
    const [msg, setmsg] = useState("")
    const [emsg, setEmsg] = useState("")
    const [passwordError,setPassworderror]=useState("")
    const navigate=useNavigate()

    const handleSubmit = (e) => {
        e.preventDefault();
         e.target.classList.add("was-validated");
        const formData = new FormData(e.target)
        const pattern=/^(?=.*[A-Za-z])(?=.*\d)(?=.*[@$!%*?&])[A-Za-z\d@$!%*?&]{6,}$/;
        const password=formData.get("password")
         if (!pattern.test(password)){
           setPassworderror("Password must be at least 8 characters Include one uppercase, one lowercase, one number, and one special character.")
           return; 
        }
        let ReigtserData = {
            name: formData.get("name"),
            email: formData.get("email"),
            password: password,
            phone: formData.get("phone")
        }

        axios.post("http://localhost:4444/customer/register", ReigtserData, {
            headers: {
                "Content-Tye": "application/json"
            }
        })
            .then((res) => {
                console.log(res)
                if (res.data) {
                    setmsg("Register successfully...!")
                } else {
                    setEmsg("Email is already existed...!");
                }

            })
            .catch(err => {
                setEmsg("Registration failed try again...!")
            })


    }

    return (
        <div className="main-div">
            <div className="image-container">
                <img className="register-img" src="https://pg.payripe.in/assets/img/signin_bg.png"></img>
            </div>
            <div className="login-div">

                <form class="row g-3 needs-validation" noValidate  onSubmit={handleSubmit}>

                    <h2 style={{ textAlign: "center" }}>Register Here</h2>
                    {msg && <p style={{ color: "green" }}>{msg} please to login to continue</p>}
                    {emsg && <p style={{ color: "red" }}>{emsg}</p>}
                    <div className="col-12">
                        <label  className="form-label">Name</label>
                        <input type="text" name="name" className="form-control" placeholder="enter name"  required />
                        <div className="invalid-feedback">Name is required!</div>
                    </div>

                    <div className="col-12">
                        <label  className="form-label">Email</label>
                        <input type="email" name="email" className="form-control" placeholder="enter email"  required />
                        <div className="invalid-feedback">Email is required!</div>
                    </div>

                    <div className="col-12">
                        <label  className="form-label">Password</label>
                        <input type="password" name="password" placeholder="enter password" className="form-control"  required />
                        <div className="invalid-feedback">Password required!</div>
                        {passwordError && <p style={{color:"red"}}>{passwordError}</p>}
                    </div>

                    <div className="col-12">
                        <label htmlFor="validationServer01" className="form-label">Phone</label>
                        <input type="text" name="phone" placeholder="enter phone" className="form-control"  required />
                        <div className="invalid-feedback">phone required!</div>
                    </div>
                    <div className="col-12 login-bottom">
                        <button type="submit" class="btn btn-primary col-12 loginbtn">Register</button>

                    </div>

                </form>


            </div>
        </div>
    )
}

export default RegistrationComponent;