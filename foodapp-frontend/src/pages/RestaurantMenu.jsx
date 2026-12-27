import { useEffect, useState } from "react";
import { useParams, useNavigate, Link } from "react-router-dom";
import API from "../services/api";

function RestaurantMenu() {
    const { id } = useParams();
    const navigate = useNavigate();

    const [restaurant, setRestaurant] = useState(null);
    const [foodItems, setFoodItems] = useState([]);
    const [loading, setLoading] = useState(true);

    useEffect(() => {
        fetchMenu();
    }, [id]);

    const fetchMenu = async () => {
        setLoading(true);

        try {
            const restaurantResponse = await API.get(`/restaurants/${id}`);
            const foodResponse = await API.get(`/food-items/restaurant/${id}`);

            setRestaurant(restaurantResponse.data);
            setFoodItems(foodResponse.data);
        } catch (error) {
            console.error("Failed to load menu:", error);
            setRestaurant(null);
        } finally {
            setLoading(false);
        }
    };

    const addToCart = async (food) => {
        const userId = localStorage.getItem("userId");

        if (!userId) {
            alert("Please login to add items to cart.");
            navigate("/login");
            return;
        }

        try {
            await API.post(`/cart/${userId}/add/${food.id}?quantity=1`);
            alert(`${food.name} added to cart!`);
        } catch (error) {
            alert(error.response?.data || "Failed to add item.");
        }
    };

    if (loading) return <h2>Loading menu...</h2>;

    if (!restaurant) return <h2>Restaurant not found.</h2>;

    return (
        <div className="menu-page">

            <nav className="navbar">
                <Link to="/" className="logo">Mini Zomato</Link>

                <div className="nav-links">
                    <Link to="/">Home</Link>
                    <Link to="/cart">Cart</Link>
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

            <section className="menu-hero">
                <h1>{restaurant.name}</h1>
                <p>{restaurant.description}</p>
                <p>📍 {restaurant.location}</p>
                <p>⭐ {restaurant.rating || "New Restaurant"}</p>
            </section>

            <section className="restaurants">

                <div className="section-heading">
                    <h2>Explore Our Menu</h2>
                    <p>Choose your favourite dishes.</p>
                </div>

                {foodItems.length === 0 ? (
                    <p>No food items available.</p>
                ) : (
                    <div className="restaurant-grid">

                        {foodItems.map((food) => (
                            <div className="restaurant-card food-card" key={food.id}>

                                <img
                                    src={food.imageUrl || "/placeholder.png"}
                                    alt={food.name}
                                />

                                <div className="restaurant-info">

                                    <span className="food-category">
                                        {food.category}
                                    </span>

                                    <h3>{food.name}</h3>

                                    <p>{food.description}</p>

                                    <h3 className="food-price">
                                        ₹{food.price}
                                    </h3>

                                    <button onClick={() => addToCart(food)}>
                                        Add to Cart
                                    </button>

                                </div>
                            </div>
                        ))}

                    </div>
                )}

            </section>
        </div>
    );
}

export default RestaurantMenu;