import React from 'react'

const Signin = () => {
    function Signin(){
        alert("hello")
    }
  return (
   <>
    <div>
        <input type="text" placeholder='Enter name'/><br/><br/>
    </div>
    <div>
        <input type="password" placeholder='Enter password'/><br/><br/>
    </div>
    <div><button onClick={Signin}>Signin</button></div>
   </>
  )
}

export default Signin