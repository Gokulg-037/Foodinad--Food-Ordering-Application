import { BrowserRouter, Routes, Route } from "react-router-dom";
import "./App.css";
import RestaurantMenu from "./pages/RestaurantMenu";
import Home from "./pages/Home";
import Login from "./pages/Login";
import Register from "./pages/Register";
import Cart from "./pages/Cart";
import Checkout from "./pages/Checkout";
import Orders from "./pages/Orders";
import AdminDashboard from "./pages/admin/AdminDashboard";
import ManageRestaurants from "./pages/admin/ManageRestaurants";
import ManageFoods from "./pages/admin/ManageFoods";
import ManageOrders from "./pages/admin/ManageOrders";

function App() {
    return (
        <BrowserRouter>
            <Routes>
                <Route path="/cart" element={<Cart />} />
                <Route path="/restaurant/:id" element={<RestaurantMenu />} />
                <Route path="/" element={<Home />} />
                <Route path="/login" element={<Login />} />
                <Route path="/register" element={<Register />} />
                <Route path="/checkout" element={<Checkout />} />
                <Route path="/orders" element={<Orders />} />
                <Route path="/admin" element={<AdminDashboard />} />
                <Route path="/admin/restaurants" element={<ManageRestaurants />} />
                <Route path="/admin/foods" element={<ManageFoods />} />
                <Route path="/admin/orders" element={<ManageOrders />} />
            </Routes>
        </BrowserRouter>
    );
}

export default App;