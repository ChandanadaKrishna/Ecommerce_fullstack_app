import React, { useState } from "react";
import { useNavigate, useOutletContext } from "react-router-dom";
import './CartDetails.css'

const CartDetails = () => {

    const { setdata, cartData,setIsLogin,islogin } = useOutletContext();
  const navigate=useNavigate();

    const handleIncrement = (index) => {

        setdata((prev) => {
            const cartItemList = [...prev.items]
            const total = prev.totalAmount + cartItemList[index].unit_price
            cartItemList[index].quantity = cartItemList[index].quantity + 1
            return {
                ...prev,
                quantity: prev.quantity + 1,
                totalAmount: total,
                items: cartItemList

            }
        })
    }

    const handleDecrement = (index) => {
        setdata((prev) => {
            const cartItemList = [...prev.items]
            const total = prev.totalAmount - cartItemList[index].unit_price
            if (cartItemList[index].quantity > 1) {
                cartItemList[index].quantity = cartItemList[index].quantity - 1
            } else {
                cartItemList.splice(index, 1)
                // cartItemList[index].quantity=0;

            }

            return {
                ...prev,
                quantity: prev.quantity - 1,
                totalAmount: total,
                items: cartItemList
            }
        })
    }

    const hanldeRemove = (index) => {
        setdata((prev) => {
            const updatedItems = [...prev.items]
            const total= prev.totalAmount - updatedItems[index].unit_price
            updatedItems.splice(index, 1)
            
            return {
                ...prev,
                quantity:prev.quantity -1,
                totalAmount:total,
                items: updatedItems
            }
        })
    }

    return (
        <div className="cartlist-div table-responsive">
            {!cartData || cartData?.items.length == 0 ? <h2 style={{textAlign:"center"}}>cart is empty</h2>:""}
           {cartData?.items.length > 0 ? <div className="table-responsive mt-0 mt-lg-100"><table className="table table-bordered">
                <thead>
                    <tr>
                        <th>Title</th>
                        <th>image</th>
                        <th>unit cost</th>
                        <th>action</th>
                        <th></th>
                    </tr>
                </thead>
                <tbody>
                   {cartData?.items?.map((item, i) => {
                        return <tr>
                            <td>{item.title}</td>
                            <td><img className="cartItem-image" src={`/${item.image_url}`}></img></td>
                            <td>{item.unit_price}</td>
                            <td>
                                <button
                                    className="btn btn-danger"
                                    onClick={() => {
                                        handleIncrement(i)
                                    }}
                                >+</button>
                                {/* {count} */} {item.quantity}
                                <button
                                    className="btn btn-danger"
                                    onClick={() => {
                                        handleDecrement(i)
                                    }}
                                >-</button>
                            </td>
                            <td>
                                <button className="btn btn-danger"
                                    onClick={() => {
                                        hanldeRemove(i)
                                    }}
                                >Remove</button>
                            </td>
                        </tr>
                        
                    })}
                 <tr>
                    <td colspan="2" style={{textAlign:"center"}}>cart summary</td>
                    <td colspan="3">
                    <div style={{textAlign:"center"}}>
                    <p>total price : {cartData.totalAmount}</p>
                    <p>total quantity : {cartData.quantity}</p>
                    <button className="btn btn-primary" onClick={ ()=>{
                        // if (!islogin) {
                        //     localStorage.setItem("redirectionpath", "/checkout"); // Store path in localStorage
                        // }
                        // navigate(islogin ? '/checkout' : '/login')  
                        navigate('/checkout')        
                          } } >Proceed to checkout</button>
                    </div>
                    </td>
                   
                 </tr>
                </tbody>
            </table> 
            </div>
            :""} 
        </div>
    )
}

export default CartDetails;