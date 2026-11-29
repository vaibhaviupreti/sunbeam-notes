import { useDispatch, useSelector } from "react-redux";
import { toast } from "react-toastify";
import { useEffect, useState } from "react";
import { getAllOrders } from "../services/orders";

function OrderList() {
	const [orders, setOrders] = useState([]);

	useEffect(() => {
		async function fetchData() {
			const data = await getAllOrders();
			setOrders(data);
		}
		fetchData();
	}, []);

	return (
		<div className="container">
			<div className=" row row-cols-6">
				{orders.map((order) => (
					<div
						key={order.oid}
						className="col"
						style={{
							border: "1px solid black",
							margin: "5px",
							padding: "5px",
						}}
					>
						<h4>Order Id: {order.id}</h4>
						<div>Date: {order.odate}</div>
						<div>Customer: {order.name}</div>
						<div>Amount: Rs.{order.total_amount}/-</div>
						<div>Status: {order.status}</div>
					</div>
				))}
			</div>
		</div>
	);
}
export default OrderList;
