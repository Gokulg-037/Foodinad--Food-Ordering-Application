import { useEffect, useState } from "react";
import API from "../../services/api";

function ManageOrders() {
    const [orders, setOrders] = useState([]);
    const [message, setMessage] = useState("");

    const statuses = [
        "PLACED",
        "PREPARING",
        "OUT_FOR_DELIVERY",
        "DELIVERED",
        "CANCELLED"
    ];

    useEffect(() => {
        fetchOrders();
    }, []);

    const fetchOrders = async () => {
        try {
            const response = await API.get("/orders/admin/all");
            setOrders(response.data);
        } catch (error) {
            setMessage("Failed to load orders.");
        }
    };

    const updateStatus = async (orderId, status) => {
        try {
            await API.put(
                `/orders/admin/${orderId}/status?status=${status}`
            );

            setMessage("Order status updated!");
            fetchOrders();
        } catch (error) {
            setMessage("Failed to update order status.");
        }
    };

    return (
        <div className="restaurants">
            <h1>Manage Orders</h1>

            <p>{message}</p>

            {orders.map((order) => (
                <div className="restaurant-card" key={order.id}>
                    <h3>Order #{order.id}</h3>

                    <p>User ID: {order.userId}</p>
                    <p>Date: {order.orderDate}</p>
                    <p>Total: ₹{order.totalAmount}</p>
                    <p>Current Status: {order.status}</p>

                    <h4>Ordered Items</h4>

                    {order.items?.map((item) => (
                        <p key={item.id}>
                            {item.foodName} × {item.quantity}
                        </p>
                    ))}

                    <select
                        value={order.status}
                        onChange={(e) =>
                            updateStatus(order.id, e.target.value)
                        }
                    >
                        {statuses.map((status) => (
                            <option key={status} value={status}>
                                {status}
                            </option>
                        ))}
                    </select>
                </div>
            ))}
        </div>
    );
}

export default ManageOrders;