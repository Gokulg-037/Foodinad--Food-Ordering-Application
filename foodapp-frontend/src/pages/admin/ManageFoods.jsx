import { useEffect, useState } from "react";
import API from "../../services/api";

function ManageFoods() {
    const [foods, setFoods] = useState([]);
    const [restaurants, setRestaurants] = useState([]);

    const [food, setFood] = useState({
        name: "",
        description: "",
        price: "",
        category: "",
        imageUrl: "",
        isAvailable: true
    });

    const [restaurantId, setRestaurantId] = useState("");
    const [editingId, setEditingId] = useState(null);
    const [message, setMessage] = useState("");

    useEffect(() => {
        fetchFoods();
        fetchRestaurants();
    }, []);

    const fetchFoods = async () => {
        try {
            const response = await API.get("/food-items");
            setFoods(response.data);
        } catch (error) {
            setMessage("Failed to load food items.");
        }
    };

    const fetchRestaurants = async () => {
        try {
            const response = await API.get("/restaurants");
            setRestaurants(response.data);
        } catch (error) {
            setMessage("Failed to load restaurants.");
        }
    };

    const handleChange = (e) => {
        const { name, value } = e.target;

        setFood({
            ...food,
            [name]: name === "isAvailable" ? value === "true" : value
        });
    };

    const handleSubmit = async (e) => {
        e.preventDefault();

        try {
            const foodData = {
                ...food,
                price: Number(food.price)
            };

            if (editingId) {
                await API.put(`/food-items/${editingId}`, foodData);
                setMessage("Food item updated successfully!");
            } else {
                await API.post(
                    `/food-items/restaurant/${restaurantId}`,
                    foodData
                );
                setMessage("Food item added successfully!");
            }

            resetForm();
            fetchFoods();

        } catch (error) {
            console.error("FOOD ERROR:", error.response);
            setMessage("Operation failed. Check console for details.");
        }
    };

    const editFood = (item) => {
        setEditingId(item.id);

        setFood({
            name: item.name || "",
            description: item.description || "",
            price: item.price || "",
            category: item.category || "",
            imageUrl: item.imageUrl || "",
            isAvailable: item.isAvailable ?? true
        });

        setRestaurantId(item.restaurantId);
    };

    const deleteFood = async (id) => {
        if (!window.confirm("Delete this food item?")) return;

        try {
            await API.delete(`/food-items/${id}`);
            setMessage("Food item deleted successfully!");
            fetchFoods();
        } catch (error) {
            console.error("FOOD ERROR:", error.response?.data || error.message);
            setMessage("Failed to delete food item.");
        }
    };

    const resetForm = () => {
        setEditingId(null);
        setRestaurantId("");

        setFood({
            name: "",
            description: "",
            price: "",
            category: "",
            imageUrl: "",
            isAvailable: true
        });
    };

    return (
        <div className="restaurants">
            <h1>Manage Food Items</h1>

            <form onSubmit={handleSubmit}>
                <h2>{editingId ? "Update Food Item" : "Add Food Item"}</h2>

                <input
                    name="name"
                    placeholder="Food Name"
                    value={food.name}
                    onChange={handleChange}
                    required
                />

                <input
                    name="description"
                    placeholder="Description"
                    value={food.description}
                    onChange={handleChange}
                />

                <input
                    name="price"
                    type="number"
                    placeholder="Price"
                    min="0"
                    step="0.01"
                    value={food.price}
                    onChange={handleChange}
                    required
                />

                <input
                    name="category"
                    placeholder="Category"
                    value={food.category}
                    onChange={handleChange}
                    required
                />

                <input
                    name="imageUrl"
                    placeholder="Image URL"
                    value={food.imageUrl}
                    onChange={handleChange}
                />

                <select
                    value={restaurantId}
                    onChange={(e) => setRestaurantId(e.target.value)}
                    required
                >
                    <option value="">Select Restaurant</option>

                    {restaurants.map((restaurant) => (
                        <option key={restaurant.id} value={restaurant.id}>
                            {restaurant.name}
                        </option>
                    ))}
                </select>

                <select
                    name="isAvailable"
                    value={String(food.isAvailable)}
                    onChange={handleChange}
                >
                    <option value="true">Available</option>
                    <option value="false">Unavailable</option>
                </select>

                <button type="submit">
                    {editingId ? "Update Food Item" : "Add Food Item"}
                </button>

                {editingId && (
                    <button type="button" onClick={resetForm}>
                        Cancel Edit
                    </button>
                )}
            </form>

            <p>{message}</p>

            <h2>Food Items List</h2>

            {foods.map((item) => (
                <div className="restaurant-card" key={item.id}>
                    <h3>{item.name}</h3>
                    <p>{item.description}</p>
                    <p>Price: ₹{item.price}</p>
                    <p>Category: {item.category}</p>
                    <p>Restaurant: {item.restaurantName}</p>
                    <p>Status: {item.isAvailable ? "Available" : "Unavailable"}</p>

                    <button onClick={() => editFood(item)}>
                        Edit
                    </button>

                    <button onClick={() => deleteFood(item.id)}>
                        Delete
                    </button>
                </div>
            ))}
        </div>
    );
}

export default ManageFoods;