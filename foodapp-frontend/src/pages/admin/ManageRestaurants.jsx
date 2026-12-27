import { useEffect, useState } from "react";
import API from "../../services/api";

function ManageRestaurants() {
    const [restaurants, setRestaurants] = useState([]);
    const [name, setName] = useState("");
    const [location, setLocation] = useState("");
    const [message, setMessage] = useState("");

    useEffect(() => {
        fetchRestaurants();
    }, []);

    const fetchRestaurants = async () => {
        try {
            const response = await API.get("/restaurants");
            setRestaurants(response.data);
        } catch (error) {
            setMessage("Failed to load restaurants. Check admin access.");
        }
    };

    const addRestaurant = async (e) => {
        e.preventDefault();

        try {
            await API.post("/restaurants", {
                name,
                location
            });

            setName("");
            setLocation("");
            setMessage("Restaurant added successfully!");
            fetchRestaurants();
        } catch (error) {
            setMessage("Failed to add restaurant.");
        }
    };

    const deleteRestaurant = async (id) => {
        if (!window.confirm("Delete this restaurant?")) return;

        try {
            await API.delete(`/restaurants/${id}`);
            setMessage("Restaurant deleted successfully!");
            fetchRestaurants();
        } catch (error) {
            setMessage("Failed to delete restaurant.");
        }
    };

    return (
        <div className="restaurants">
            <h1>Manage Restaurants</h1>

            <form onSubmit={addRestaurant}>
                <h2>Add Restaurant</h2>

                <input
                    type="text"
                    placeholder="Restaurant Name"
                    value={name}
                    onChange={(e) => setName(e.target.value)}
                    required
                />

                <input
                    type="text"
                    placeholder="Location"
                    value={location}
                    onChange={(e) => setLocation(e.target.value)}
                    required
                />

                <button type="submit">Add Restaurant</button>
            </form>

            <p>{message}</p>

            <h2>Restaurant List</h2>

            {restaurants.map((restaurant) => (
                <div className="restaurant-card" key={restaurant.id}>
                    <h3>{restaurant.name}</h3>
                    <p>{restaurant.location}</p>

                    <button onClick={() => deleteRestaurant(restaurant.id)}>
                        Delete
                    </button>
                </div>
            ))}
        </div>
    );
}

export default ManageRestaurants;