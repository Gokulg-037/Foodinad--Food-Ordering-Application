import { Link } from "react-router-dom";

function AdminDashboard() {
    const sections = [
        {
            title: "Restaurant Management",
            description: "Add, view and manage restaurants.",
            link: "/admin/restaurants",
            button: "Manage Restaurants",
            icon: "🍽️"
        },
        {
            title: "Food Management",
            description: "Add, update and manage food items.",
            link: "/admin/foods",
            button: "Manage Food Items",
            icon: "🍔"
        },
        {
            title: "Order Management",
            description: "View customer orders and update their status.",
            link: "/admin/orders",
            button: "Manage Orders",
            icon: "📦"
        }
    ];

    return (
        <div className="admin-page">
            <nav className="navbar">
                <Link to="/" className="logo">Mini Zomato</Link>
                <div className="nav-links">
                    <Link to="/">Home</Link>
                    <Link to="/admin">Dashboard</Link>
                    <Link to="/orders">My Orders</Link>
                </div>
            </nav>

            <div className="admin-container">
                <h1>Admin Dashboard</h1>
                <p className="admin-subtitle">
                    Manage your Mini Zomato platform from one place.
                </p>

                <div className="admin-grid">
                    {sections.map((section) => (
                        <div className="admin-card" key={section.title}>
                            <div className="admin-icon">{section.icon}</div>
                            <h2>{section.title}</h2>
                            <p>{section.description}</p>
                            <Link to={section.link} className="admin-button">
                                {section.button} →
                            </Link>
                        </div>
                    ))}
                </div>
            </div>
        </div>
    );
}

export default AdminDashboard;