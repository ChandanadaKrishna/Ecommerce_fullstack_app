import React from "react";
import { useLocation, useOutletContext } from "react-router-dom";
import './ProductDetails.css'

const ProductDetails= ()=>{
    const location =useLocation();
    const { handleCartData } = useOutletContext();
   const Item= location?.state.item
    return(
        <>
        <div className="productdetails-main-div">
            <div className="prodctdetails-image">
                <img className="prodctdetails-img" src={`/${Item.image_url}`}></img>
            </div>
            <div className="productdetails-body">
                <h1>{Item.name}</h1>
                <p>{Item.title} </p>
                <p>In Stock:  {JSON.stringify(Item.active) ? "Yes" : "No"}</p>
                <p>Price: <b> ${Item.unit_price}</b></p>
                <p>Stcok Items:  {Item.units_stock}</p>
                <div className="specification">
                <h3 >Specification:</h3>
                <p>{Item.description}</p>
                
                </div>
                
                <button className="btn btn-primary addcart-btn" 
                onClick={()=>{
                    handleCartData(Item)
                }}
                >Add To Cart</button>
            </div>
        </div>
        </>
    )
}
export default ProductDetails;