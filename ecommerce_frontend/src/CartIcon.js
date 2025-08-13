import React, { useContext } from "react";

import { NavLink } from "react-router-dom";

const CartIcon = ({cartData})=>{
    return(     
 <div class="cart-area">
                  <NavLink to={'/cart'}>
                    <div class="total">{cartData.totalAmount} <span> {cartData.quantity}</span> </div> 
                    <i class="fa fa-shopping-cart"
                      aria-hidden="true"></i>
                  </NavLink>
                </div>
    )
}

export default CartIcon;