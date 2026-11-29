import React, { createContext, useState } from 'react'
import Child from './Child'
// import Child from './Child'
export const CounterContext = createContext();
const Parent = () => {
    const[count,setCount]=useState(0);
  return (
    <div style={{border:'2px solid #fff',width:'500px',padding:'10px',borderRadius:'8px',backgroundColor:'#000',color:'beige',fontSize:'18px'}}>
        Parent
        <div>count:{count}</div>
        <CounterContext.Provider value={{count,setCount}}><Child/></CounterContext.Provider>
    </div>
  )
}

export default Parent