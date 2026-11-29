import { useState } from "react"
import { Link, useNavigate } from "react-router"
import { toast } from "react-toastify";
import { useContext } from "react";
import { AuthContext } from "../App";
import { useEffect } from "react";
import { updateUserById } from "../services/users";

function UpdateProfile() {
    const {user} = useContext(AuthContext)
   const {uid}=user;
  const [formData, setFormData] = useState({
    name: '',
    mobile: '',
    // id: uid
  })

  console.log("form data is: ",formData)
  
    // console.log("user id...17: ",user)
    
  const handleChange = (e) => setFormData({...formData, [e.target.id]: e.target.value})

  const handleSubmitClick = async () => {
    try {
      const msg = await updateUserById({formData,uid})
      toast.success(msg)
    }
    catch(err) {
      // otherwise toast error
      toast.error(err.message)
    }
  }
  return <div className='col-6 m-3 p-3 box border border-2'>
    <h3>Update User details</h3>
    <div className='form-group mb-3'>
      <label htmlFor='name'>User Name: </label>
      <input type='text' id='name' className='form-control' onChange={handleChange}/>
    </div>
    <div className='form-group mb-3'>
      <label htmlFor='mobile'>Mobile Number: </label>
      <input type='number' id='mobile' className='form-control' onChange={handleChange}/>
    </div>
    <div className='form-group mb-3'>
      <button className='btn btn-primary mx-3' onClick={handleSubmitClick}>Update Details</button>
    </div>
  </div>
}

export default UpdateProfile
