import { useDispatch, useSelector } from "react-redux";
import { clearCart, decItem, incItem, removeItem } from "../redux/cartSlice";
import { toast } from "react-toastify";
import { saveOrder } from "../services/orders";
import { useNavigate } from "react-router";

function FoodCart() {
	const cart = useSelector((state) => state.cart.items);
	const dispatch = useDispatch();
	const navigate = useNavigate();
	const handlePlaceOrder = async () => {
		try {
			const items = cart.map((item) => ({
				foodId: item.fid,
				quantity: item.qty,
			}));
			const { oid, message } = await saveOrder(items);
			toast.success(message + " Id: " + oid);
			const clearCartAction = clearCart();
			dispatch(clearCartAction);
			navigate("/user/dashboard");
		} catch (err) {
			toast.error(err.message);
		}
	};
	return (
		<div className="container">
			<div className=" row row-cols-6">
				{cart.map((item) => (
					<div
						key={item.fid}
						className="col"
						style={{
							border: "1px solid black",
							margin: "5px",
							padding: "5px",
						}}
					>
						<h4>{item.name}</h4>
						<div className="mb-3">Qty: {item.qty}</div>
						<div>
							<button
								className="btn btn-light mx-1"
								onClick={() => {
									const incItemAction = incItem({
										fid: item.fid,
									});
									dispatch(incItemAction);
								}}
							>
								➕
							</button>
							<button
								className="btn btn-light mx-1"
								onClick={() => {
									const decItemAction = decItem({
										fid: item.fid,
									});
									dispatch(decItemAction);
								}}
							>
								➖
							</button>
							<button
								className="btn btn-light mx-1"
								onClick={() => {
									const removeItemAction = removeItem({
										fid: item.fid,
									});
									dispatch(removeItemAction);
								}}
							>
								✖️
							</button>
						</div>
					</div>
				))}
			</div>
			<button className="btn btn-primary" onClick={handlePlaceOrder}>
				Place Order
			</button>
		</div>
	);
}
export default FoodCart;
