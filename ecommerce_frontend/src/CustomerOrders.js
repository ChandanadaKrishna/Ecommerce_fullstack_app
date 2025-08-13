import axios from "axios";
import React, { useEffect, useState } from "react";
import { NavLink } from "react-router-dom";
import './CustomerOrders.css'

const CustomerOrders = () => {
    const email = localStorage.getItem("email")
    const [customerOrders, setCustomerOrders] = useState([])
    const [successMessage, setSuccessMessage] = useState("")
    const token=localStorage.getItem("token");
    useEffect(() => {
        if(email){
            axios.get(`http://localhost:4444/orders/getOrderDetails/${email}`,{
                headers :{
            "Content-Type":"application/json",
            "authorization": token
            }
            })
            .then((res) => {
                console.log(res.data)
                setCustomerOrders(res.data)
            }).catch(err=>{
                console.log("error fetching orders: "+err)
            })
        }
    }, [])


    const handlePayment = (order) => {
        const options = {
          key: "rzp_test_mOD8IRgqoi1FwD",
          amount:parseInt( order.totalPrice) , 
          currency: "INR",
          name: "Your Store",
          order_id: order.razorpayOrderId, // Use existing order ID
          prefill: { email: order.email },
          handler: async (res) => {
            console.log(res); // Razorpay response
            try{
                await axios.post("http://localhost:4444/orders/payment-verify", {
                    razorpayorderid: res.razorpay_order_id,
                    razorpaypaymentid: res.razorpay_payment_id,
                    razorpaysignature: res.razorpay_signature
                  },{
                    headers:{
                         "Content-Type":"application/json",
                            "Authorization": token
                    }
                  });
            
                  setSuccessMessage(`your order is placed successfully with oderid `)
                }catch(err){
                   console.log("payment error :"+err)
                   setSuccessMessage("your payment is failed")
                }
            }
           
        };
      
        const razorpay = new window.Razorpay(options);
        razorpay.open();
      };
      



    return (
        <div>
        {successMessage ? <p style={{textAlign:"center",marginTop:"120px"}}>{successMessage}</p> : customerOrders?.length >0 ? <div className="table-responsive mt-0 mt-lg-100">
            <table className="table table-bordered table-striped">
                <thead>
                    <tr>
                    <th>RazorpayId</th>
                    <th>Ordertracking id</th>
                                <th>OrderId</th>
                                <th>TotalPrice</th>
                                <th>TotalQuantity</th>
                                <th></th>
                        <th></th>
                    </tr>
                </thead>
                <tbody>
                    {customerOrders?.map((order, orderIndex)=>{
                      return <tr>
                        <td>{order.razorpayOrderId}</td>
                        <td>{order.ordertrakingiId}</td>
                        <td>{order.orderId}</td>
                        <td>{order.totalPrice}</td>
                        <td>{order.totalQuantity}</td>
                        <td>{order.status == "created" ? <button className="btn btn-primary"
                        onClick={()=>{
                            handlePayment(order)
                        }}
                        >Proceed to pay</button>:<NavLink to={'/item-details'} state={{userorderItems:order}}>view details</NavLink>}</td>
                      </tr>
                    })}

                </tbody>
            </table>

        </div>:<p style={{textAlign:"center",marginTop:"120px"}}>No Orders Found</p>}
        </div>
    )
}
export default CustomerOrders;