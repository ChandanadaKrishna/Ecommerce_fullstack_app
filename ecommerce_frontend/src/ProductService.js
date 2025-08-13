import axios from "axios";
import React, {  useEffect, useState } from "react";
// import styles from './ProductService.module.css'
import './ProductService.css'
import { useNavigate, useOutletContext, useParams } from "react-router-dom";




const ProductService = () => {
    const [searchProduct, setSearchProduct] = useState([])

    const navigate=useNavigate();

    const [products, setProduts] = useState([])
    const { keyword,id } = useParams();
    console.log("keyword is :"+keyword + " and id is :"+id)

    // const {handleCartData}=useContext(CartContext);
    

    useEffect(() => {
        axios.get("http://localhost:4444/ecomm/product")
            .then((res) => {
                // console.log(res.data._embedded.products)
                // console.log(res.data._embedded.products[0].image_url)
                setProduts(res.data._embedded.products)
            })
    }, [])

    useEffect(() => {
        setSearchProduct([])
        if (keyword && keyword.trim() !== "") {
            axios.get(`http://localhost:4444/ecomm/product/search/findByNameContaining?name=${keyword}`)
                .then((res) => {
                    console.log(res.data._embedded.products)
                    setSearchProduct(res.data._embedded.products)
                })
                .catch(err=>{
                    console.log(err)
                })
        }else if(id){
           setSearchProduct([])
           axios.get(`http://localhost:8080/ecomm/product/search/findByCategoryId?id=${id}`)
           .then((res)=>{
            console.log(res.data._embedded.products)
            setSearchProduct(res.data._embedded.products)
           })
           .catch(err=>{
            console.log(err)
           })
        }
    }, [keyword,id])

    console.log(searchProduct)

    return (
         <div className="container mt-3">
        <div class="row row-cols-1 row-cols-sm-2 row-cols-md-3 row-cols-lg-4 g-4 productDiv" >
            {searchProduct?.length == 0 && keyword?.trim() && products?.length != 0 ? <p style={{ textAlign: "center" }}>no produts found</p> : ""}
            {searchProduct?.length == 0 && !keyword ? products?.map((item, i) => {
                return <div class="col">
                    <div className="card h-100 product-card">
                      
                        <img src={`/${item.image_url}`} className="card-img-top product_img" alt="produtc" />
                        <div className="card-body card-details">
                            <h5 class="card-title">{item.name}</h5>
                            <p class="card-text price"><b>${item.unit_price}</b></p>
                            <button class="btn btn-danger"
                            onClick={()=>{
                               // handleCartData(item)
                               navigate("/productDetails", {state:{item:item}})
                            }}
                            >View</button>
                        </div>
                    </div>
                </div>
            }) :   searchProduct?.map((item, i) => {
                return <div class="col">
                    <div className="card h-100 product-card">
                      
                        <img src={`/${item.image_url}`} className="card-img-top product_img" alt="produtc" />
                        <div className="card-body card-details">
                            <h5 class="card-title">{item.name}</h5>
                            <p class="card-text price"><b>${item.unit_price}</b></p>
                            <button class="btn btn-danger"
                            onClick={()=>{
                                // handleCartData(item)
                                navigate("/productDetails", {state:{item:item}})
                            }}
                            >View</button>
                        </div>
                    </div>
                </div>
            }) }
        </div>
        </div>
    )
}

export default ProductService;