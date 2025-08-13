import axios from "axios";
import React, { useState } from "react";
import { Link, useLocation, useNavigate, useOutletContext } from "react-router-dom";
import './LoginComponent.css'
import { jwtDecode } from "jwt-decode";
import StartTimer from "./StartTimer";

const LoginComponent = () => {

    const [errMsg, setErrMsg] = useState("")

    const location=useLocation()
    const { setRoles, customerRole,setIsLogin } = useOutletContext()

    const [roles, setRolels] = useState()

    const navigate = useNavigate()
    // const redirectionPath=localStorage.getItem("redirectionpath")

    const handleSubmit = (e) => {
        e.preventDefault();
        const formData = new FormData(e.target)

        let LoginData = {
            email: formData.get("email"),
            password: formData.get("password")
        }

        axios.post("http://localhost:4444/customer/login", LoginData, {
            headers: {
                "Content-Tye": "application/json"
            }
        })
            .then((res) => {
                console.log(res.data)
                if (res.status == 200) {
                    setErrMsg("login success!")
                    setIsLogin(true)
                    
                    localStorage.setItem("setIsLogin",true)
                    const decoded = jwtDecode(res.data)
                    console.log("user roles are: ", decoded.roles)
                    localStorage.setItem("customer_role", decoded.roles)
                    localStorage.setItem("token",res.data)
                    localStorage.setItem("email",decoded.sub)
                    localStorage.setItem("loginTime",Date.now())
                    StartTimer();
                   // sessionStorage.setItem("customer_role", decoded.roles)
                   // sessionStorage.setItem("token",res.data)
                    setRoles(decoded.roles)
                    const user_role = decoded.roles
                    // if(redirectionPath){
                    //     navigate(redirectionPath)
                    //     localStorage.removeItem("redirectionpath")
                    // }else{
                    //     navigate(user_role.includes("ROLE_ADMIN") ? "/admin" : "/products")
                    // }
                    navigate(user_role.includes("ROLE_ADMIN") ? "/admin" : "/products")
                } else {
                    setErrMsg("invalid email..! or password..!")
                }
            })
            .catch(err => {
                setErrMsg("login faliure.. try again")
                console.log(err)
            })
    }

    return (
        <div className="main-div">
            <div className="image-container">
                <img className="logim-image" src="https://pg.payripe.in/assets/img/signin_bg.png"></img>
            </div>
            <div className="login-div">
                <form class="row g-3" onSubmit={handleSubmit}>

                    <h2 style={{ textAlign: "center" }}>Login Here</h2>
                    {errMsg && <p style={{ textAlign: "center" }}>{errMsg}</p>}
                    <div class="col-12">
                        <label for="inputAddress2" class="form-label">Email</label>
                        <input type="email" name="email" class="form-control" id="inputAddress2" placeholder="enter email" />
                    </div>
                    <div class="col-12">
                        <label for="inputAddress" class="form-label">password</label>
                        <input type="password" name="password" class="form-control" id="inputAddress" placeholder="enter password" />
                    </div>
                    <div className="refer-div">
                        <Link to={'/register'}
                        >create account</Link>
                        <Link to={'/forgot'}>forgot password</Link>
                    </div>

                    <div className="col-12 login-bottom">
                        <button type="submit" class="btn btn-primary col-12 loginbtn">Login</button>

                    </div>

                </form>


            </div>
        </div>
    )
}

export default LoginComponent;