import React from "react";
import "../assets/css/styles.css";
function Books({ data, url }) {
  const { srno, title, author, category, price } = data;
  return (
    <div className="box">
      <div>
        <img className="poster" src={url} height={"150px"} alt="book1" />
      </div>
      <div>
        <div>Serial no - {srno}</div>
        <div>{title}</div>
        <div>{author}</div>
        <div>{category}</div>
        <div>{price}</div>
      </div>
    </div>
  );
}

export default Books;
