import React from "react";
import { NavLink, useNavigate } from "react-router-dom";
import './AuthMenu.css'
const AuthMenu = ({ setRoles, setLogin }) => {
    const role = localStorage.getItem("customer_role")
    console.log("use rrole is in auth.js ",role)
    const navigate = useNavigate();
    let handleLogout = () => {
        localStorage.clear();
        setRoles("")
        localStorage.setItem("setIsLogin",false)
    }

    return (
        <>
            <div class="dropdown">
                <button className="btn dropdown-toggle dropdown-btn" type="button" data-bs-toggle="dropdown" aria-expanded="false">
                    {role.includes("ROLE_ADMIN") ?  "Admin":"User"}
                </button>
                <ul class="dropdown-menu list">
                    {role.includes("ROLE_ADMIN") ? <div style={{textAlign:"center"}}>
                        <li>
                            <NavLink class="dropdown-item" to={'/dashboard'} >MyDashboard</NavLink></li>
                        <li></li>
                        <li>
                            <NavLink class="dropdown-item" to={'/userOrder'} >MyOrders</NavLink></li>
                        <li></li>
                        <li>
                            <NavLink class="dropdown-item" to={'/products'} onClick={() => {
                            setLogin(false)
                            localStorage.setItem("setIsLogin",false)
                            handleLogout()
                        }}>Logout</NavLink>
                        </li>
                        </div> : 
                        <div style={{textAlign:"center"}}> 
                        <li>
                            <NavLink class="dropdown-item" to={'/userOrder'} >MyOrders</NavLink></li>
                        <li>
                            <NavLink class="dropdown-item" to={'/products'} onClick={() => {
                            setLogin(false)
                            localStorage.setItem("setIsLogin",false)
                            handleLogout()
                        }}>Logout</NavLink></li></div>}

                </ul>
            </div>
        </>
    )
}
export default AuthMenu;