import { use, useState } from "react"

// Assignment: Move Counter to separate file Counter.jsx
function Counter() {
  const [count, setCount] = useState(0)

  const handleIncrClick = () => {
    //alert("Incr Btn Clicked!")
    setCount(count + 1)
    console.log("Incr Clicked: " + count)
  }
  const handleDecrClick = () => {
    //alert("Decr Btn Clicked!")
    setCount(count - 1)
    console.log("Decr Clicked: " + count)
  }
  return <div style={{border: '2px solid black', padding: '5px', margin: '5px', display: 'inline-block'}}>
    <h3>Counter: {count}</h3>
    <button id="incr" onClick={handleIncrClick}>Inc</button>
    <button id="decr" onClick={handleDecrClick}>Dec</button>
  </div>
}

// Assignment: Move LoginForm to separate file LoginForm.jsx
function LoginForm() {
  const [email, setEmail] = useState('')
  const [passwd, setPasswd] = useState('')

  const handleEmailChange = (e) => {
    setEmail(e.target.value)
  }
  const handleSubmitClick = () => {
    const msg = `Email: ${email}, Passwd: ${passwd}`
    alert(msg)
  }

  return <div style={{border: '1px solid black', padding: '5px'}}>
    <h4>Login Form</h4>
    <div>
      Email: <input type="text" id="email" onChange={handleEmailChange}/>
    </div>
    <div>
      Password: <input type="password" id="passwd" onChange={(e) => setPasswd(e.target.value)}/>
    </div>
    <div>
      <button id="submitBtn" onClick={handleSubmitClick}>Sign In</button>
    </div>
  </div>
}

/*
function RegistrationForm() {
  const [userInfo, setUserInfo] = useState({
    firstName: '',
    lastName: '',
    email: '',
    passwd: '',
    confirmPasswd: '',
    mobile: '',
    address: '',
    birth: ''
  })
  const handleFirstNameChange = (e) => {
    //userInfo.firstName = e.target.value // never modify state object directly
    // rule: always change via setter function
    setUserInfo({
      firstName: e.target.value,
      lastName: userInfo.lastName,
      email: userInfo.email,
      passwd: userInfo.passwd,
      confirmPasswd: userInfo.confirmPasswd,
      mobile: userInfo.mobile,
      address: userInfo.address,
      birth: userInfo.birth
    })
    console.log("First Name Changed: " + e.target.value)
  }
  const handleLastNameChange = (e) => {
    setUserInfo({
      firstName: userInfo.firstName,
      lastName: e.target.value,
      email: userInfo.email,
      passwd: userInfo.passwd,
      confirmPasswd: userInfo.confirmPasswd,
      mobile: userInfo.mobile,
      address: userInfo.address,
      birth: userInfo.birth
    })
    console.log("Last Name Changed: " + e.target.value)
  }
  const handleEmailChange = (e) => {
    const newUserInfo = {
      ...userInfo,
      email: e.target.value
    }
    setUserInfo(newUserInfo)
    console.log(e.target.id + " Changed: " + e.target.value)
  }
  const handlePasswdChange = (e) => {
    const newUserInfo = {
      ...userInfo,
      passwd: e.target.value
    }
    setUserInfo(newUserInfo)
    console.log(e.target.id + " Changed: " + e.target.value)
  }
  const handleChange = (e) => {
    const newUserInfo = {
      ...userInfo,
      [e.target.id]: e.target.value
    }
    setUserInfo(newUserInfo)
    console.log(e.target.id + " Changed: " + e.target.value)
  }

  return <div>
    <h4>Registration Form</h4>
    <div>
      First Name: <input type="text" id="firstName" onChange={handleFirstNameChange}/>
    </div>
    <div>
      Last Name: <input type="text" id="lastName" onChange={handleLastNameChange}/>
    </div>
    <div>
      Email: <input type="text" id="email" onChange={handleEmailChange}/>
    </div>
    <div>
      Password: <input type="password" id="passwd" onChange={handlePasswdChange}/>
    </div>
    <div>
      Confirm Password: <input type="password" id="confirmPasswd" onChange={handleChange}/>
    </div>
    <div>
      Mobile: <input type="text" id="mobile" onChange={handleChange}/>
    </div>
    <div>
      Address: <input type="text" id="address" onChange={handleChange}/>
    </div>
    <div>
      Birth: <input type="date" id="birth" onChange={handleChange}/>
    </div>
   <div>
      <button id="submitBtn">Sign Up</button>
    </div>
  </div>
}
*/

// Assignment: Move this component to RegistrationForm.jsx
// On Submit click, 
//  1. if passwd and confirmPasswd is not matching, show validation error in alert().
//  2. if any field is empty, show validation error in alert()

function RegistrationForm() {
  const [userInfo, setUserInfo] = useState({
    firstName: '',
    lastName: '',
    email: '',
    passwd: '',
    confirmPasswd: '',
    mobile: '',
    address: '',
    birth: ''
  })

  /*
  const handleChange = (e) => {
    const newUserInfo = {
      ...userInfo,
      [e.target.id]: e.target.value
    }
    setUserInfo(newUserInfo)
  }
  */
  const handleChange = (e) => setUserInfo({...userInfo, [e.target.id]: e.target.value})

  const handleSubmitClick = () => {
    let message = ""
    if(!userInfo.firstName)
      message += "firstName cannot be empty.\n"
    if(!userInfo.lastName)
      message += "lastName cannot be empty.\n"
    if(!userInfo.email)
      message += "email cannot be empty.\n"
    if(!userInfo.passwd)
      message += "password cannot be empty.\n"
    if(userInfo.passwd.length < 8)
      message += "password must be at least 8 chars.\n"
    if(!userInfo.confirmPasswd)
      message += "confirm password cannot be empty.\n"
    if(!userInfo.mobile)
      message += "mobile cannot be empty.\n"
    if(!userInfo.address)
      message += "address cannot be empty.\n"
    if(!userInfo.birth)
      message += "birth date cannot be empty.\n"
    if(userInfo.passwd !== userInfo.confirmPasswd)
      message += "password and confirm passwords not matching.\n"
    if(message)
      alert(message)
    else {
      alert("Registration data is valid.")
      setUserInfo({
        firstName: '',
        lastName: '',
        email: '',
        passwd: '',
        confirmPasswd: '',
        mobile: '',
        address: '',
        birth: ''
      })
    }
  }

    return <div>
    <h4>Registration Form</h4>
    <div>
      First Name: <input type="text" id="firstName" value={userInfo.firstName} onChange={handleChange}/>
      {!userInfo.firstName && <div style={{display: 'inline', color: 'red'}}>*</div>}
    </div>
    <div>
      Last Name: <input type="text" id="lastName" value={userInfo.lastName} onChange={handleChange}/>
      {!userInfo.lastName && <div style={{display: 'inline', color: 'red'}}>*</div>}
    </div>
    <div>
      Email: <input type="text" id="email" value={userInfo.email} onChange={handleChange}/>
      {!userInfo.email && <div style={{display: 'inline', color: 'red'}}>*</div>}
    </div>
    <div>
      Password: <input type="password" id="passwd" value={userInfo.passwd} onChange={handleChange}/>
      {!userInfo.passwd && <div style={{display: 'inline', color: 'red'}}>*</div>}
      {userInfo.passwd.length < 8 && <div style={{display: 'inline', color: 'red'}}>must be at least 8 chars</div>}
    </div>
    <div>
      Confirm Password: <input type="password" id="confirmPasswd" value={userInfo.confirmPasswd} onChange={handleChange}/>
      {!userInfo.confirmPasswd && <div style={{display: 'inline', color: 'red'}}>*</div>}
      {userInfo.passwd !== userInfo.confirmPasswd && <div style={{display: 'inline', color: 'red'}}>not matching</div>}
    </div>
    <div>
      Mobile: <input type="text" id="mobile" value={userInfo.mobile} onChange={handleChange}/>
      {!userInfo.mobile && <div style={{display: 'inline', color: 'red'}}>*</div>}
    </div>
    <div>
      Address: <input type="text" id="address" value={userInfo.address} onChange={handleChange}/>
      {!userInfo.address && <div style={{display: 'inline', color: 'red'}}>*</div>}
    </div>
    <div>
      Birth: <input type="date" id="birth" value={userInfo.birth} onChange={handleChange}/>
      {!userInfo.birth && <div style={{display: 'inline', color: 'red'}}>*</div>}
    </div>
   <div>
      <button id="submitBtn" onClick={handleSubmitClick}>Sign Up</button>
    </div>
  </div>
}

function App() {
  return (
    <div>
      <h3>Component States</h3>
      {/* <Counter/>
      <Counter/>
      <hr/> */}
      {/* <LoginForm/>
      <hr/> */}
      <RegistrationForm/>
    </div>
  )
}

export default App
