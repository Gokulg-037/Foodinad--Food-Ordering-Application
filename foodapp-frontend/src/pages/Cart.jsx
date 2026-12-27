import { useEffect, useState } from "react";
import { useNavigate, Link } from "react-router-dom";
import API from "../services/api";

function Cart() {
    const [cart, setCart] = useState(null);
    const [loading, setLoading] = useState(true);
    const navigate = useNavigate();
    const userId = localStorage.getItem("userId");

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
            console.error("Failed to load cart:", error);
        } finally {
            setLoading(false);
        }
    };

    const removeItem = async (itemId) => {
        try {
            await API.delete(`/cart/${userId}/remove/${itemId}`);
            fetchCart();
        } catch (error) {
            alert("Unable to remove item");
        }
    };

    if (loading) return <h2>Loading cart...</h2>;

    if (!cart) return <h2>Unable to load cart.</h2>;

    return (
        <div className="cart-page">

            <nav className="navbar">
                <Link to="/" className="logo">Mini Zomato</Link>
                <div className="nav-links">
                    <Link to="/">Home</Link>
                    <Link to="/orders">My Orders</Link>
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

            <div className="cart-container">

                <h1>Your Shopping Cart</h1>
                <p className="cart-subtitle">Review your delicious choices.</p>

                {cart.items?.length === 0 ? (
                    <div className="empty-cart">
                        <h2>Your cart is empty!</h2>
                        <p>Looks like you haven't added anything yet.</p>
                        <button onClick={() => navigate("/")}>
                            Explore Restaurants
                        </button>
                    </div>
                ) : (
                    <div className="cart-layout">

                        <div className="cart-items">

                            {cart.items?.map((item) => (
                                <div className="cart-item" key={item.id}>

                                    <div className="cart-item-info">
                                        <h3>{item.foodName}</h3>
                                        <p>Quantity: {item.quantity}</p>
                                        <p>₹{item.price} per item</p>
                                        <h3>
                                            ₹{(item.price * item.quantity).toFixed(2)}
                                        </h3>
                                    </div>

                                    <button
                                        className="remove-button"
                                        onClick={() => removeItem(item.id)}
                                    >
                                        Remove
                                    </button>

                                </div>
                            ))}

                        </div>

                        <div className="cart-summary">
                            <h2>Order Summary</h2>
                            <div className="summary-row">
                                <span>Items</span>
                                <span>{cart.items.length}</span>
                            </div>

                            <div className="summary-row total-row">
                                <span>Total Amount</span>
                                <span>₹{cart.totalAmount}</span>
                            </div>

                            <button
                                className="checkout-button"
                                onClick={() => navigate("/checkout")}
                            >
                                Proceed to Checkout
                            </button>
                        </div>

                    </div>
                )}

            </div>
        </div>
    );
}

export default Cart;