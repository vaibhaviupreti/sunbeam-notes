import React from 'react'
import { BASE_URL } from '../services/config';
// import Card from 'react-bootstrap/Card';
// import Button from 'react-bootstrap/Button';

const FoodCard = ({data}) => {
    console.log("data////",data)
    const {description,fid,image,name,price,type} = data;
    const imageUrl=`${BASE_URL}/images/${image}`
  return (
    <div className="card" style={{ width: '12rem' }}>
      <img width={'200px'} height='140px' src={imageUrl} className="card-img-top" alt={image} />
      <div className="card-body">
        <h5 className="card-title">{name}</h5>
        <p className="card-title"><b>{type}</b></p>
        <p className="card-title"><b>{price}</b></p>
        <p className="card-text">{description}</p>
        <a href={"/"} className="btn btn-primary">{"Add to cart"}</a>
      </div>
    </div>
  )
}

export default FoodCard