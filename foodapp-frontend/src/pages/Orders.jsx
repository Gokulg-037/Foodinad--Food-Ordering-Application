import { useEffect, useState } from "react";
import { Link, useNavigate } from "react-router-dom";
import API from "../services/api";

function Orders() {
    const [orders, setOrders] = useState([]);
    const [loading, setLoading] = useState(true);
    const navigate = useNavigate();

    const userId = localStorage.getItem("userId");

    useEffect(() => {
        if (!userId) {
            navigate("/login");
            return;
        }
        fetchOrders();
    }, []);

    const fetchOrders = async () => {
        try {
            const response = await API.get(`/orders/user/${userId}`);
            setOrders(response.data);
        } catch (error) {
            console.error("Failed to fetch orders:", error);
        } finally {
            setLoading(false);
        }
    };

    const getStatusClass = (status) => {
        switch (status) {
            case "DELIVERED":
                return "status-delivered";
            case "CANCELLED":
                return "status-cancelled";
            case "PREPARING":
                return "status-preparing";
            case "OUT_FOR_DELIVERY":
                return "status-delivery";
            default:
                return "status-placed";
        }
    };

    if (loading) return <h2>Loading orders...</h2>;

    return (
        <div className="orders-page">

            <nav className="navbar">
                <Link to="/" className="logo">Mini Zomato</Link>
                <div className="nav-links">
                    <Link to="/">Home</Link>
                    <Link to="/cart">Cart</Link>
                </div>
            </nav>

            <nav className="navbar">
                <Link to="/" className="logo">Mini Zomato</Link>

                <div className="nav-links">
                    <Link to="/">Home</Link>
                    <Link to="/cart">Cart</Link>
                    <Link to="/orders">My Orders</Link>

                    {localStorage.getItem("role") === "ADMIN" && (
                        <Link to="/admin">Admin Dashboard</Link>
                    )}

                    <button onClick={() => {
                        localStorage.clear();
                        navigate("/");
                        window.location.reload();
                    }}>
                        Logout
                    </button>
                </div>
            </nav>

            <div className="orders-container">

                <h1>My Orders</h1>
                <p className="cart-subtitle">
                    Track and manage your previous orders.
                </p>

                {orders.length === 0 ? (
                    <div className="empty-cart">
                        <h2>No orders yet!</h2>
                        <p>Your delicious journey starts here.</p>
                        <button onClick={() => navigate("/")}>
                            Explore Restaurants
                        </button>
                    </div>
                ) : (
                    orders.map((order) => (
                        <div className="order-card" key={order.id}>

                            <div className="order-header">
                                <div>
                                    <h3>Order #{order.id}</h3>
                                    <p>
                                        {order.orderDate
                                            ? new Date(order.orderDate).toLocaleString()
                                            : ""}
                                    </p>
                                </div>

                                <span className={`order-status ${getStatusClass(order.status)}`}>
                                    {order.status.replaceAll("_", " ")}
                                </span>
                            </div>

                            <div className="order-items">
                                {order.items?.map((item) => (
                                    <div className="order-item" key={item.id}>
                                        <span>
                                            {item.foodName} × {item.quantity}
                                        </span>
                                        <span>
                                            ₹{(item.price * item.quantity).toFixed(2)}
                                        </span>
                                    </div>
                                ))}
                            </div>

                            <div className="order-footer">
                                <strong>Total Amount</strong>
                                <h3>₹{order.totalAmount}</h3>
                            </div>

                        </div>
                    ))
                )}

            </div>
        </div>
    );
}

export default Orders;