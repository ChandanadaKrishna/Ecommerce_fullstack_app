import axios from "axios";
import React, { useState } from "react";
import { useOutlet, useOutletContext } from "react-router-dom";

const CheckoutComponent = () => {
  const email=localStorage.getItem("email");
  let isLogin=localStorage.getItem("setIsLogin");

  const { cartData, setdata } = useOutletContext()
  const [successMessage, setSuccessMessage] = useState("")
 const token=localStorage.getItem("token");
  let myOrder = null;
 

  const handelSubmit = async (e) => {
    e.preventDefault();
    const formdata = new FormData(e.target)
    myOrder = {
      customer: {
        name: formdata.get("customer_name"),
        email: formdata.get("customer_email"),
        phone: formdata.get("customer_phone")
      },
      address: {
        hno: formdata.get("house_no"),
        street: formdata.get("street"),
        city: formdata.get("city"),
        state: formdata.get("state"),
        zipcode: formdata.get("zip_code")
      },
      order: {
        totalPrice: parseInt(cartData.totalAmount),
        totalQuantity: parseInt(cartData.quantity),
        email:email,
      },
      orderItem: cartData?.items?.map((item, i) => ({
        productName: item.title,
        quantity: parseInt(item.quantity),
        unit_price: parseInt(item.unit_price),
        image_url: item.image_url
      })),

    };

    console.log("this is lime before api call :"+email)
    try {
     
      const response = await axios.post("http://localhost:4444/orders/create-order", myOrder, {
        headers: {
          "Content-Type": "application/json",
          "authorization" : token
        }
      })
      console.log(response.data.razorpayid)
      const { razorpayid, orderTrakingid } = response.data

      var options = {
        key: "rzp_test_mOD8IRgqoi1FwD",
        amount: parseInt(cartData.totalAmount),
        currency: "INR",
        name: "krishna",
        receipt: email,
        description: "test transaction",
        order_id: razorpayid,
        prefill: {
          name: "kirshna",
          email: email
          // phone: myOrder.customer.phone
        },
        handler: async function (res) {
          console.log(res)
          const paymentData = {
            razorpayorderid: res.razorpay_order_id,
            razorpaypaymentid: res.razorpay_payment_id,
            razorpaysignature: res.razorpay_signature
          }
          try {
            const finalresult = await axios.post("http://localhost:4444/orders/payment-verify", paymentData, {
              headers: {
                "Content-Type": "application/json",
                "authorization" : token
              }
            })

            setdata({
              totalAmount: 0, quantity: 0, items: []
            })

           
             if(!isLogin){
                 setSuccessMessage(`your order is placed successfully 
                  Please check your email for login credentials and log in to continue`)
             }else{
              setSuccessMessage("your order is placed successfully")
             } 
            console.log(finalresult)
          } catch (err) {
            setSuccessMessage("your paymnet is failed ")
            console.log("payment is failed :" + err)
          }
        }, modal: {
          ondismiss: function () {
            setSuccessMessage("payment was not completed order is not placed")
          }
        }
      };
      var razorpay = new window.Razorpay(options);
      razorpay.open();
    } catch (err) {
      setSuccessMessage("order creation is failed please try again...")
      console.log("order creation error : " + err)
    }
  }

  return (
    <div  className="container d-flex justify-content-center w-100">
      {successMessage ? <p style={{ marginTop: "100px",width:"100%",maxWidth:"700px",textAlign:"center",backgroundColor:"#205b8d" }}>{successMessage}</p> : <div className="mx-auto w-100" style={{maxWidth:"500px",marginTop:"100px"}}>
        <h2>customer details</h2>
        <form onSubmit={handelSubmit} style={{ border: "1px solid black", padding: "30px" }}>
          <div class="row mb-3">
            <label for="inputEmail3" class="col-sm-2 col-form-label">Name</label>
            <div class="col-sm-10">
              <input type="text" name="customer_name" class="form-control" id="inputEmail3" />
            </div>
          </div>
          <div class="row mb-3">
            <label for="inputPassword3" class="col-sm-2 col-form-label">Email</label>
            <div class="col-sm-10">
              <input type="email" name="customer_email" class="form-control" id="inputPassword3" />
            </div>
          </div>
          <div class="row mb-3">
            <label for="inputPassword3" class="col-sm-2 col-form-label">Phone number</label>
            <div class="col-sm-10">
              <input type="number" name="customer_phone" class="form-control" id="inputPassword3" />
            </div>
          </div>
          <h2>shipping address</h2>
          <div class="row mb-3">
            <label for="inputEmail3" class="col-sm-2 col-form-label">House no</label>
            <div class="col-sm-10">
              <input type="text" name="house_no" class="form-control" id="inputEmail3" />
            </div>
          </div>
          <div class="row mb-3">
            <label for="inputPassword3" class="col-sm-2 col-form-label">Street</label>
            <div class="col-sm-10">
              <input type="text" name="street" class="form-control" id="inputPassword3" />
            </div>
          </div>
          <div class="row mb-3">
            <label for="inputPassword3" class="col-sm-2 col-form-label">city</label>
            <div class="col-sm-10">
              <input type="text" name="city" class="form-control" id="inputPassword3" />
            </div>
          </div>
          <div class="row mb-3">
            <label for="inputPassword3" class="col-sm-2 col-form-label">state</label>
            <div class="col-sm-10">
              <input type="text" name="state" class="form-control" id="inputPassword3" />
            </div>
          </div>
          <div class="row mb-3">
            <label for="inputPassword3" class="col-sm-2 col-form-label">zipcode</label>
            <div class="col-sm-10">
              <input type="text" name="zip_code" class="form-control" id="inputPassword3" />
            </div>
          </div>

          <h2>order summary</h2>
          <p>Total price : {cartData.totalAmount}</p>
          <p>Shipping : FREE</p>
          <p>Total Quantity : {cartData.quantity}</p>
          <button type="submit" class="btn btn-primary col-12">order</button>
        </form>
      </div>}
    </div>
  )
}

export default CheckoutComponent;