
import React, { useContext } from 'react'
import { CounterContext } from './Parent';

const GrandChild = () => {
    const {count,setCount}  = useContext(CounterContext);
  return (
    <div  style={{border:'2px solid #fff',width:'320px',padding:'10px',borderRadius:'8px',backgroundColor:'#000',color:'beige',fontSize:'18px'}}>
        Grand child
        <div><button onClick={()=>{setCount(count+1)}}>count ++</button></div>
    </div>
  )
}

export default GrandChild