import './App.css';
import ProductService from './ProductService';
import './App.css'
import ProductCategory from './ProductCategory';
import SearchComponent from './SearchComponent';
import { Link, NavLink, Outlet, Route, Routes, useNavigate } from 'react-router-dom';
import { useEffect, useState } from 'react';
import CartIcon from './CartIcon';
import AuthMenu from './AuthMenu';
import StartTimer from './StartTimer';

function App() {
  useEffect(()=>{
    StartTimer();
  },[])

  const [isLogin, setIsLogin] = useState(false)

const [roles, setRoles] = useState(localStorage.getItem("customer_role") || "")

  const navigate = useNavigate()

  const [data, setdata] = useState({
    quantity: 0,
    totalAmount: 0.0,
    items:[]
  })

  const handleCartData = (Product) => {

    setdata((prev) => {

      let updatedItems = prev.items.map((item, i) => {
        if (Product.product_id === item.product_id) {
          return { ...item, quantity: (item.quantity || 0) + 1 };
        }
        return item;
      })

      const isItemExisted = prev.items.some(item => Product.product_id === item.product_id)
      if (!isItemExisted) {
        updatedItems.push({ ...Product, quantity: 1 })
      }
      return {
        ...prev,
        quantity: prev.quantity + 1,
        totalAmount: prev.totalAmount + Product.unit_price,
        items: updatedItems
      }


    })


  }

  return (

    <div class="page-wrapper">
      {/* <!-- HEADER DESKTOP--> */}
      <header class="header-desktop">
        <div class="section-content section-content-p30 m-0">
          <div class="container-fluid">

            <div className="d-none d-md-flex flex-lg-flex flex-row justify-content-between align-items-center py-2">
              <div class="logo">
                <Link to={'/'} >
                  <img src="/assets/logo.png" alt="ashokit" class="img-responsive" />
                </Link>
              </div>
              <div><SearchComponent /></div>
              <CartIcon cartData={data} />
              {!isLogin ? <button className="btn btn-primary login-btn" onClick={() => {
                navigate('/login')
              }} >Login</button> : <AuthMenu setRoles={setRoles} setLogin={setIsLogin} />}
            </div>
            </div>
            {/* //for small screen */}
            {/* <div class="container-fluid"> */}
            <div className="d-flex d-md-none flex-column align-items-center">
              <div className='d-flex justify-content-between w-100 desktop-div'>
                <div class="logo">
                  <Link to={'/'} >
                    <img src="/assets/logo.png" alt="ashokit" class="img-responsive"
                    />
                  </Link>
                </div>

                <div className="d-flex align-items-center gap-4">
                  <CartIcon cartData={data} />
                  {!isLogin ? <button className="btn btn-primary login-btn" onClick={() => {
                    navigate('/login')
                  }} >Login</button> : <AuthMenu setRoles={setRoles} setLogin={setIsLogin} />}
                </div>
              </div>
              <SearchComponent />
              
            </div>
            {/* sidebar in small screen */}
      <div className='menu-sidebar d-block d-md-none'>
                <nav class="navbar-sidebar">
              <ul class="list-unstyled navbar-list d-flex gap-2">
                {roles?.includes("ROLE_ADMIN") ?
                <>
                    <li class="list-group-item"> <NavLink className="user-side-list" to={'/dashboard'}>Dashboard</NavLink>  </li>
                    <li class="list-group-item"><NavLink className="user-side-list" to={'/analysis'}>FilterAnalysis</NavLink></li>
                    <li class="list-group-item"><NavLink className="user-side-list" to={'/products'}>Products</NavLink></li>
                 </> : <ProductCategory setRoles={setRoles} customerRole={roles} />}
              </ul>
            </nav>
              </div>
          {/* </div> */}
        </div>
      </header>
      

      {/* <!-- END HEADER DESKTOP--> */}

      {/* <!-- MENU SIDEBAR--> */}
      <aside class="menu-sidebar d-none d-md-block">
        <div class="menu-sidebar-content js-scrollbar1">
          <nav class="navbar-sidebar">
            <ul class="list-unstyled navbar-list">
              {roles?.includes("ROLE_ADMIN") ?
                <ul>
                  <li class="list-group-item"> <NavLink className="user-side-list" to={'/dashboard'}>Dashboard</NavLink>  </li>
                  <li class="list-group-item"><NavLink className="user-side-list" to={'/analysis'}>FilterAnalysis</NavLink></li>
                  <li class="list-group-item"><NavLink className="user-side-list" to={'/products'}>Products</NavLink></li>
                </ul> : <ProductCategory setRoles={setRoles} customerRole={roles} />}
            </ul>
          </nav>
        </div>
      </aside>
      {/* <div className='d-flex d-md-none w-100 menubar'>
        <aside class="menu-sidebar">
          <div class="menu-sidebar-content js-scrollbar1">
            <nav class="navbar-sidebar">
              <ul class="list-unstyled navbar-list">
                {roles?.includes("ROLE_ADMIN") ?
                  <ul>
                    <li class="list-group-item"> <NavLink className="user-side-list" to={'/dashboard'}>Dashboard</NavLink>  </li>
                    <li class="list-group-item"><NavLink className="user-side-list" to={'/analysis'}>FilterAnalysis</NavLink></li>
                    <li class="list-group-item"><NavLink className="user-side-list" to={'/products'}>Products</NavLink></li>
                  </ul> : <ProductCategory setRoles={setRoles} customerRole={roles} />}
              </ul>
            </nav>
          </div>
        </aside>
      </div> */}
      {/* <!-- END MENU SIDEBAR--> */}
      {/* <!-- MAIN CONTENT--> */}
      <div class="page-container">
        <Outlet context={{ handleCartData, setdata, cartData: data, setRoles, customerRole: roles, setIsLogin, islogin: isLogin }} />
      </div>
      <footer>
        <ul>
          <li><a href="#">About Us</a></li>
          <li><a href="#">Contact Us</a></li>
          <li><a href="#">Help</a></li>
        </ul>
      </footer>
    </div>
  );
}

export default App;
