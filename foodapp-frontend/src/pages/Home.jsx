import { useEffect, useState } from "react";
import { Link, useNavigate } from "react-router-dom";
import API from "../services/api";

function Home() {
    const [restaurants, setRestaurants] = useState([]);
    const [loading, setLoading] = useState(true);
    const [search, setSearch] = useState("");
    const navigate = useNavigate();

    useEffect(() => {
        fetchRestaurants();
    }, []);

    const fetchRestaurants = async () => {
        try {
            const response = await API.get("/restaurants");
            setRestaurants(response.data);
        } catch (error) {
            console.error("Failed to fetch restaurants:", error);
        } finally {
            setLoading(false);
        }
    };

    const filteredRestaurants = restaurants.filter((restaurant) =>
        `${restaurant.name} ${restaurant.location}`
            .toLowerCase()
            .includes(search.toLowerCase())
    );

    return (
        <div className="home-page">

            <nav className="navbar">
                <Link to="/" className="logo">Mini Zomato</Link>

                <div className="nav-links">
    {localStorage.getItem("token") ? (
        <>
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
        </>
    ) : (
        <>
            <Link to="/login">Login</Link>
            <Link to="/register">Register</Link>
        </>
    )}
</div>
            </nav>

            <section className="hero">
                <div className="hero-content">
                    <h1>Discover the best food around you.</h1>
                    <p>Delicious food, amazing restaurants, delivered to your doorstep.</p>

                    <div className="search-box">
                        <input
                            type="text"
                            placeholder="Search restaurants or locations..."
                            value={search}
                            onChange={(e) => setSearch(e.target.value)}
                        />
                    </div>
                </div>
            </section>

            <section className="restaurants">
                <div className="section-heading">
                    <h2>Explore Restaurants</h2>
                    <p>Find your next favourite meal.</p>
                </div>

                {loading ? (
                    <p>Loading restaurants...</p>
                ) : filteredRestaurants.length === 0 ? (
                    <p>No restaurants found.</p>
                ) : (
                    <div className="restaurant-grid">
                        {filteredRestaurants.map((restaurant) => (
                            <div
                                className="restaurant-card"
                                key={restaurant.id}
                                onClick={() => navigate(`/restaurant/${restaurant.id}`)}
                            >
                                <img
                                    src={restaurant.imageUrl || "/placeholder.png"}
                                    alt={restaurant.name}
                                />

                                <div className="restaurant-info">
                                    <h3>{restaurant.name}</h3>
                                    <p>{restaurant.description}</p>
                                    <p>📍 {restaurant.location}</p>
                                    <p>⭐ {restaurant.rating || "New"}</p>

                                    <button>Explore Menu</button>
                                </div>
                            </div>
                        ))}
                    </div>
                )}
            </section>

            <footer className="footer">
                <h2>Mini Zomato</h2>
                <p>Good food. Good mood.</p>
                <p>© 2026 Mini Zomato. All rights reserved.</p>
            </footer>

        </div>
    );
}

export default Home;