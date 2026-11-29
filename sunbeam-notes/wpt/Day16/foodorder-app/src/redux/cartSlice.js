import { createSlice } from "@reduxjs/toolkit";
const cartSlice = createSlice({
	name: "cart",
	initialState: { items: [] },
	reducers: {
		addItem: (state, action) => {
			const itemsInCart = state.items.filter(
				(item) => item.fid === action.payload.fid
			);
			if (itemsInCart.length > 0) itemsInCart[0].qty += 1;
			else state.items.push(action.payload); // payload = new item {fid, name, qty}
		},
		incItem: (state, action) => {
			const itemsInCart = state.items.filter(
				(item) => item.fid === action.payload.fid
			);
			if (itemsInCart.length > 0) itemsInCart[0].qty += 1;
		},
		decItem: (state, action) => {
			const itemsInCart = state.items.filter(
				(item) => item.fid === action.payload.fid
			);
			if (itemsInCart.length > 0) {
				itemsInCart[0].qty -= 1;
				if (itemsInCart[0].qty === 0)
					state.items = state.items.filter(
						(item) => item.fid !== action.payload.fid
					);
			}
		},
		removeItem: (state, action) => {
			state.items = state.items.filter(
				(item) => item.fid !== action.payload.fid
			);
		},
		clearCart: (state, action) => {
			state.items = [];
		},
	},
});
export const { addItem, removeItem, incItem, decItem, clearCart } =
	cartSlice.actions;
export default cartSlice.reducer;
