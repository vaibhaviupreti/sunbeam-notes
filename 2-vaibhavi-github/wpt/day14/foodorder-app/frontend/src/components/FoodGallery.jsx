import React, { useEffect, useState } from 'react'
import FoodCard from './FoodCard'
import { findAllFoods } from '../services/foods'
import { Navigate, useNavigate } from 'react-router'

const FoodGallery = () => {
    const [foodItems,setFoodItems]=useState(null)
    const navigate = useNavigate();
    useEffect(()=>{
        fetchAllFoodItems();
    },[])
    
    async function fetchAllFoodItems(){
        const result = await findAllFoods();
        setFoodItems(result)
    }

  return (
   <div>
    <div style={{display:'flex',justifyContent:'space-between',marginTop:'20px'}}>
    <h4>Food Gallery</h4>
    <button onClick={()=>{navigate('/user/update')}} className='btn btn-primary'>Update User</button>
    </div>
    <div style={{
        display:'flex',
        flexWrap:'wrap',gap:12
        }} className='fluid-container d-flex align-items-center p-3'>
       {foodItems?.map((data,index,arr)=>(
        <FoodCard key={index} data={data}/>
       ))}
    </div>
   </div>
  )
}

export default FoodGallery