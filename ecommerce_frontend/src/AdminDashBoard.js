import axios from "axios";
import React, { useEffect, useState } from "react";
import './AdminDashboard.css'

const AdminDashBoard = () => {

    const [dashboarddata, setdashboarddata] = useState({
        totalAmount: 0,
        customerCount: 0,
        orderCount: 0,
        productCount: 0
    })
    
    //console.log("token in dashborad "+ token)

    useEffect(() => {
        const token=localStorage.getItem("token");
        console.log("before making order creation request ",token)
        axios.get("http://localhost:4444/admin/getdashboard",
           {headers :{
            "Content-Type":"application/json",
            "authorization": token
            }} 
        )
            .then((res) => {
                console.log(res.data)
                setdashboarddata({
                    totalAmount: res.data.totalAmount,
                    customerCount: res.data.customerCount,
                    orderCount: res.data.orderCount,
                    productCount: res.data.productCount
                })
            })
    }, [])


    // customerCount
    // : 
    // 8
    // orderCount
    // : 
    // 17
    // productCount
    // : 
    // 9
    // totalAmount
    // : 
    // 4498

    return (
        <>
            <div className="dashboard-div">
                <div className="icon-div"><i class="fa-solid fa-users my-icon"></i><br />

                    <div className="icon-body">
                        <p>CustomerCount </p>
                        <h2>+{dashboarddata.customerCount}</h2>
                    </div>
                </div>
                <div className="icon-div"><i class="fa-solid fa-money-check-dollar my-icon"></i><br />
                    <div className="icon-body">
                        <p>TotalAmountEarned </p>
                        <h2>+{dashboarddata.totalAmount}</h2>
                    </div>
                </div>
                <div className="icon-div"><i class="fa-solid fa-bag-shopping my-icon"></i><br />
                    <div className="icon-body">
                        <p>OrderCount </p>
                        <h2>+{dashboarddata.orderCount}</h2>
                    </div>
                </div>
                <div className="icon-div"><i class="fa-solid fa-box my-icon"></i><br />
                    <div className="icon-body">
                        <p>ProductCount </p>
                        <h2>+{dashboarddata.productCount}</h2>
                    </div>
                </div>
            </div>
        </>
    )
}

export default AdminDashBoard;