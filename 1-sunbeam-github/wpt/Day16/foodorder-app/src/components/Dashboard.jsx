import { useAuth } from "../providers/AuthProvider";
import OrderList from "./OrderList";

const Dashboard = () => {
	return (
		<div className="container">
			<h2>Dashboard</h2>
			<OrderList />
		</div>
	);
};

export default Dashboard;
