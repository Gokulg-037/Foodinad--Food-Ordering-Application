import { useEffect, useState } from "react";
import { useNavigate, Link } from "react-router-dom";
import API from "../services/api";

function Checkout() {
    const navigate = useNavigate();
    const userId = localStorage.getItem("userId");

    const [cart, setCart] = useState(null);
    const [message, setMessage] = useState("");
    const [loading, setLoading] = useState(false);

    useEffect(() => {
        if (!userId) {
            navigate("/login");
            return;
        }
        fetchCart();
    }, []);

    const fetchCart = async () => {
        try {
            const response = await API.get(`/cart/${userId}`);
            setCart(response.data);
        } catch (error) {
            console.error("Failed to load checkout:", error);
        }
    };

    const placeOrder = async () => {
        try {
            setLoading(true);
            setMessage("");

            await API.post(`/orders/place/${userId}`);

            alert("Your order has been placed successfully!");
            navigate("/orders");

        } catch (error) {
            setMessage(
                error.response?.data?.message ||
                error.response?.data ||
                "Order placement failed."
            );
        } finally {
            setLoading(false);
        }
    };

    if (!cart) return <h2>Loading checkout...</h2>;

    return (
        <div className="checkout-page">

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

            <div className="checkout-container">

                <h1>Checkout</h1>
                <p className="cart-subtitle">
                    Almost there! Review your order.
                </p>

                {cart.items?.length === 0 ? (
                    <div className="empty-cart">
                        <h2>Your cart is empty.</h2>
                        <button onClick={() => navigate("/")}>
                            Explore Restaurants
                        </button>
                    </div>
                ) : (
                    <div className="checkout-card">

                        <h2>Order Summary</h2>

                        {cart.items?.map((item) => (
                            <div className="checkout-item" key={item.id}>
                                <div>
                                    <h3>{item.foodName}</h3>
                                    <p>Quantity: {item.quantity}</p>
                                </div>

                                <strong>
                                    ₹{(item.price * item.quantity).toFixed(2)}
                                </strong>
                            </div>
                        ))}

                        <div className="checkout-total">
                            <span>Total Amount</span>
                            <h2>₹{cart.totalAmount}</h2>
                        </div>

                        {message && (
                            <p className="error-message">{message}</p>
                        )}

                        <button
                            className="checkout-button"
                            onClick={placeOrder}
                            disabled={loading}
                        >
                            {loading ? "Placing Order..." : "Confirm & Place Order"}
                        </button>

                        <button
                            className="back-button"
                            onClick={() => navigate("/cart")}
                        >
                            Back to Cart
                        </button>

                    </div>
                )}

            </div>
        </div>
    );
}

export default Checkout;