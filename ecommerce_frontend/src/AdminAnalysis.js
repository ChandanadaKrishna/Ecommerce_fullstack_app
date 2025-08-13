import axios from "axios";
import React, { useState } from "react";
import { NavLink } from "react-router-dom";
import './AdminAnalysis.css';
const AdminAnalysis = () => {

    const [ordersData, setOrdersData] = useState(null)
   const token=localStorage.getItem("token");
    const handleSubmit = (e) => {
        e.preventDefault();
        const formdata = new FormData(e.target)
        const myformdata = {
            email: formdata.get("email"),
            startdate: formdata.get("startdate"),
            enddate: formdata.get("enddate")
        }

        axios.post("http://localhost:4444/admin/filterOrders", myformdata,{
            headers :{
            "Content-Type":"application/json",
            "Authorization": token
            }
        })
            .then((res) => {
                console.log(res.data)
                setOrdersData(res.data)
            })
    }

    return (
        <>
            <form class="row g-3 filterAnalysis-form" onSubmit={handleSubmit} >
                <div class="col-12">
                    <label for="inputAddress" class="form-label">Email</label>
                    <input type="email" name="email" class="form-control" id="inputAddress" placeholder="enter email id..." />
                </div>
                <div class="col-md-6">
                    <label for="inputEmail4" class="form-label">start date</label>
                    <input type="date" name="startdate" class="form-control" id="inputEmail4" />
                </div>
                <div class="col-md-6">
                    <label for="inputPassword4" class="form-label">End date</label>
                    <input type="date" name="enddate" class="form-control" id="inputPassword4" />
                </div>
                <div class="col-12">
                    <button type="submit" class="btn btn-primary">submit</button>
                </div>

            </form>

            {ordersData?.length > 0 ?
                <div  className="table-responsive adminAnalysis-table">
                    <table className="table table-bordered table-striped">
                        <thead>
                            <tr>
                                <th>SNO</th>
                                <th>RazorpayId</th>
                                <th>OrdertrakingId</th>
                                <th>OrderId</th>
                                <th>TotalPrice</th>
                                <th>TotalQuantity</th>
                                <th>Email</th>
                                <th>Item details</th>
                            </tr>
                        </thead>
                        <tbody>
                            {ordersData?.map((item, i) => {
                                return <tr>
                                    <td>{i + 1}</td>
                                    <td>{item.razorpayOrderId}</td>
                                    <td>{item.ordertrakingiId}</td>
                                    <td>{item.orderId}</td>
                                    <td>{item.totalPrice}</td>
                                    <td>{item.totalQuantity}</td>
                                    <td>{item.email}</td>
                                    <td><NavLink to={'/item-details'} state={{orderItems:item}}>view details</NavLink></td>
                                </tr>
                            })}

                        </tbody>
                    </table>
                </div>
                : ordersData !=null ?<h3 style={{textAlign:"center"}}>"Orders not found"</h3> :""
            }
        </>
    )
}
export default AdminAnalysis;