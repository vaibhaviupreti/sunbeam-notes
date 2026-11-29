
import React, { useContext } from 'react'
import GrandChild from './GrandChild'

const Child = () => {
    
  return (
    <div style={{border:'2px solid #fff',width:'420px',padding:'10px',borderRadius:'8px',backgroundColor:'#000',color:'beige',fontSize:'18px'}}>
        Child
        <GrandChild/>
    </div>
  )
}

export default Child