import React from "react";

const Products = (props) => {
  return (
    <div>
      <div>Products</div>
      <div
        style={{
          width: "250px",
          height:props.height||"auto",
          border: "1px solid gray",
          borderRadius: "5px",
          marginTop: "10px",
          padding:'15px'
        }}
      >
        <div>
            Product Name: Default name
        </div>
        {props.children}
      </div>
    </div>
  );
};

export default Products;
