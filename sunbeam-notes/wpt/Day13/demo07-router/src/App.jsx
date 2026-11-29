import { useState } from 'react'
import { Link, Route, Routes, useLocation, useNavigate } from 'react-router'
import { toast } from 'react-toastify'

// Assignment: Move components to separate JSX

function Home() {
  return <div>
    <h3>Home</h3>
  </div>
}

function Login() {
  const [formData, setFormData] = useState({
    email: '',
    passwd: ''
  })
  const navigate = useNavigate()
  
  const handleChange = (e) => setFormData({...formData, [e.target.id]: e.target.value})

  const handleSubmitClick = () => {
    // validate login 
    if(formData.email === 'nilesh@gmail.com' && formData.passwd === 'nilesh') {
      // if success, go to welcome
      navigate("/welcome", {
        state: {
          email: formData.email
        }
      })
    }
    else {
      // otherwise toast error
      toast.error("Invalid email or password.")
    }
  }
  return <div className='col-6 m-3 p-3 box border border-2'>
    <h3>Login</h3>
    <div className='form-group mb-3'>
      <label htmlFor='email'>Email: </label>
      <input type='text' id='email' className='form-control' onChange={handleChange}/>
    </div>
    <div className='form-group mb-3'>
      <label htmlFor='passwd'>Password: </label>
      <input type='password' id='passwd' className='form-control' onChange={handleChange}/>
    </div>
    <div className='form-group mb-3'>
      <button className='btn btn-primary' onClick={handleSubmitClick}>Sign In</button>
    </div>
  </div>
}

function Welcome() {
  const location = useLocation()
  // get the email from the navigate state
  return <div>
    <h3>Welcome</h3>
    <div>Hello, {location.state?.email || "Unknown"}</div>
  </div>
}

function AboutUs() {
  return <div>
    <h3>About Us</h3>
  </div>
}

function NotFound() {
  return <div>
    <h3 className='text-danger'>404 - Not Found</h3>
  </div>
}


function App() {
  return (
    <div>
      <h1>React Router Demo</h1>
      <button onClick={() => toast.info("Hello World!")}>Toast</button>
      <hr/>
      <Link className='btn btn-link' to="/home">Home</Link>
      <Link className='btn btn-link' to="/login">Login</Link>
      <Link className='btn btn-link' to="/about">About Us</Link>
      <hr/>
      <Routes>
        <Route index element=<Home/> />
        <Route path='/home' element=<Home/> />
        <Route path='/login' element=<Login/> />
        <Route path='/welcome' element=<Welcome/> />
        <Route path='/about' element=<AboutUs/> />
        <Route path='*' element=<NotFound/> />
      </Routes>
    </div>
  )
}

export default App
