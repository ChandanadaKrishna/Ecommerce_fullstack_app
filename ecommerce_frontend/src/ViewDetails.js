import React from "react";
import { useLocation } from "react-router-dom";
import './ViewDetails.css'

const ViewDetails = () => {
    const location = useLocation();
    const myOrderItems = location.state?.orderItems;
    const userorderItems=location.state?.userorderItems
    console.log(myOrderItems)
    console.log(userorderItems)

    const OrderItems=myOrderItems || userorderItems;
    console.log(OrderItems)
    console.log(OrderItems.orderItems)
    return (
        <>
            <div className="mt-0 mt-lg-120 table-responsive">
                <h3 style={{fontWeight:"200",marginBottom:"20px"}}>Items available in orderId : {OrderItems?.orderId}</h3>
                <table className="table table-bordered table-striped table-responsive">
                    <thead>
                        <tr>
                            <th>OrderItemId</th>
                            <th>ProductName</th>
                            <th>Image</th>
                            <th>UnitPrice</th>
                            <th>quantity</th>
                          
                        </tr>
                    </thead>
                    <tbody >
                        {OrderItems?.orderItems?.map((item, i) => {
                           
                            return <tr>
                                <td>{item.orderItemId}</td>
                                <td>{item.productName}</td>
                                <td><img className="viewOrder-img" src={`/${item.image_url}`}></img></td>
                                <td>{item.unit_price}</td>
                                <td>{item.quantity}</td>
                                
                            </tr>
                        })}

                    </tbody>
                </table>
            </div>
        </>
    )
}
export default ViewDetails;