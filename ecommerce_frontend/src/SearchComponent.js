import axios from "axios";
import React, { useEffect, useState } from "react";
import { useNavigate } from "react-router-dom";
import styles from './SearchComponent.module.css'


const SearchComponent = () => {

    const [keyword, setKeyword] = useState("")

    const navigate = useNavigate();

    // useEffect(()=>{
    //     if(keyword !== ""){
    //         axios.get(`http://localhost:8080/ecomm/product/search/findByNameContaining?name=${keyword}`)
    //   .then((res)=>{
    // console.log(res)
    //   })
    //     }

    // },[keyword])

    const handleSearch = () => {
        navigate(`/search/${keyword}`)
    }


    return (
        <>
            <form className="form-header" onsubmit="return false;" method="GET">
                <input className={`au-input au-input-xl ${styles.input}`} type="text" name="search"
                    placeholder="Search for data ..." value={keyword}
                    onChange={(e) => {
                        setKeyword(e.target.value)
                    }}
                onKeyUp={(e)=>{ if(e.key == "Enter")handleSearch()   } }
                />
                <button className="au-btn-submit" type="submit"
                    onClick={() => {
                        handleSearch()
                    }}
                >
                    Search
                </button>
            </form>
        </>
    )
}

export default SearchComponent;