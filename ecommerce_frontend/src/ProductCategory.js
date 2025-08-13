import axios from "axios";
import './App.css';

import React, { useEffect, useState } from "react";
import { NavLink } from "react-router-dom";

const ProductCategory = ({ setRoles}) => {

    const [categories, setCategories] = useState([])
    useEffect(() => {
        axios.get("http://localhost:4444/ecomm/category")
            .then((res) => {
                console.log(res.data._embedded.productCategories)
                setCategories(res.data._embedded.productCategories)
            })
            .catch(err => {
                console.log(err)
            })
    }, [])
    return (
        <>
                <ul >
                    {categories.map((item, i) => {
                        return <li class="list-group-item"><NavLink className="user-side-list" to={`/category/${i + 1}`}>{item.categoryName}</NavLink></li>
                    })}
                </ul>
        </>
    )
}
export default ProductCategory;