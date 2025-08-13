import "bootstrap/dist/css/bootstrap.min.css"
import "@fortawesome/fontawesome-free/css/all.min.css";
import "@fontsource/montserrat";
import React from 'react';
import ReactDOM from 'react-dom/client';
import './index.css';
import App from './App';
import reportWebVitals from './reportWebVitals';
import { BrowserRouter, Route, Routes } from "react-router-dom";
import ProductService from "./ProductService";
import CartDetails from "./CartDetails";
import CheckoutComponent from "./CheckoutComponent";
import LoginComponent from "./LoginComponent";
import RegistrationComponent from "./RegistrationComponent";
import ForgotComponent from "./FotrgotComponent";
import ResetPassword from "./ResetPassword";
import AdminAnalysis from "./AdminAnalysis";
import ViewDetails from "./ViewDetails";
import CustomerOrders from "./CustomerOrders";
import ProductDetails from "./ProductDetails";
import AdminDashBoard from "./AdminDashBoard";


const root = ReactDOM.createRoot(document.getElementById('root'));
root.render(
  
    <BrowserRouter>
     <Routes>
      <Route path="/" element={<App />}>
      <Route path="/" element={<ProductService />} />
      <Route path="/search/:keyword" element={<ProductService />}></Route>
      <Route path="/category/:id" element={<ProductService />}></Route>
      <Route path="/cart" element={<CartDetails />}></Route>
      <Route path="/checkout" element={<CheckoutComponent />}></Route>
      <Route path="/login" element={<LoginComponent />}></Route>
      <Route path="/forgot" element={<ForgotComponent />}></Route>
      <Route path="/register" element={<RegistrationComponent />}></Route>
      <Route path="/resetPwd/:email" element={<ResetPassword />}></Route>
      <Route path="/admin" element={<AdminDashBoard />}></Route>
      <Route path="/products" element={<ProductService />}></Route>
      <Route path="/dashboard" element={<AdminDashBoard />}></Route>
      <Route path="/analysis" element={<AdminAnalysis />}></Route>
      <Route path="/item-details" element={<ViewDetails />}></Route>
      <Route path="/userOrder" element={<CustomerOrders />}></Route>
      <Route path="/productDetails" element={<ProductDetails />}></Route>
      </Route>
    </Routes>
    </BrowserRouter>
    

);

// If you want to start measuring performance in your app, pass a function
// to log results (for example: reportWebVitals(console.log))
// or send to an analytics endpoint. Learn more: https://bit.ly/CRA-vitals
reportWebVitals();
