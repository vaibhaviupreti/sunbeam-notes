import React, { useState } from 'react'
import '../assets/style.css'
import CustomBtn from '../components/CustomBtn'

const initUserDetails = {
  firstName: '',
  lastName: '',
  emailAddress: '',
  password: '',
  password2: '',
  mobile: '',
  city: '',
  state: '',
  pin: '',
  dob: ''
}

const SignUp = () => {
  const [userInfo, setUserInfo] = useState(initUserDetails)

  const {
    firstName,
    lastName,
    emailAddress,
    password,
    password2,
    mobile,
    city,
    state,
    pin,
    dob
  } = userInfo

  const handleChange = (e) => {
    setUserInfo({ ...userInfo, [e.target.id]: e.target.value })
  }
  const handleClear = () => {
    setUserInfo(initUserDetails);
  }

  const handleClick = () => {
    let message = ''
    if (!firstName) message += 'First Name cannot be empty.\n'
    if (!lastName) message += 'Last Name cannot be empty.\n'
    if (!emailAddress) message += 'Email Address cannot be empty.\n'
    if (!password) message += 'Password cannot be empty.\n'
    if (password.length < 8) message += 'Password must be at least 8 characters.\n'
    if (!password2) message += 'Confirm Password cannot be empty.\n'
    if (password !== password2) message += 'Passwords do not match.\n'
    if (!mobile) message += 'Mobile cannot be empty.\n'
    if (!city) message += 'City cannot be empty.\n'
    if (!state) message += 'State cannot be empty.\n'
    if (!pin) message += 'Pincode cannot be empty.\n'
    if (!dob) message += 'Date of Birth cannot be empty.\n'

    if (message) {
      alert(message)
    } else {
      alert('Registration data is valid!')
      setUserInfo(initUserDetails)
    }
  }

  const btnProps = {
    btnText: 'Signin button',
    color: '#fff',
    bg: '#BC47CF',
    text: 'Check pwd & show Details'
  }

  const btnProps2 = {
    btnText: 'Clear',
    color: '#fff',
    bg: '#666',
    text: 'Clear'
  }

  return (
    <div className='signUpPage'>
      <div className='box'>
        <h3 style={{ textAlign: 'center' }}>Register Yourself</h3>

        <div className='m-5'>
          First name:{' '}
          <input type='text' id='firstName' value={firstName} onChange={handleChange} />
          {!firstName && <div style={{ display: 'inline', color: 'red' }}>*</div>}
        </div>

        <div className='m-5'>
          Last name:{' '}
          <input type='text' id='lastName' value={lastName} onChange={handleChange} />
          {!lastName && <div style={{ display: 'inline', color: 'red' }}>*</div>}
        </div>

        <div className='m-5'>
          Email Address:{' '}
          <input type='email' id='emailAddress' value={emailAddress} onChange={handleChange} />
          {!emailAddress && <div style={{ display: 'inline', color: 'red' }}>*</div>}
        </div>

        <div className='m-5'>
          Password:{' '}
          <input type='password' id='password' value={password} onChange={handleChange} />
          {!password && <div style={{ display: 'inline', color: 'red' }}>*</div>}
          {password && password.length < 8 && (
            <div style={{ display: 'inline', color: 'red' }}> must be at least 8 chars</div>
          )}
        </div>

        <div className='m-5'>
          Confirm Password:{' '}
          <input type='password' id='password2' value={password2} onChange={handleChange} />
          {!password2 && <div style={{ display: 'inline', color: 'red' }}>*</div>}
          {password && password2 && password !== password2 && (
            <div style={{ display: 'inline', color: 'red' }}> not matching</div>
          )}
        </div>

        <div className='m-5'>
          Mobile:{' '}
          <input type='number' id='mobile' value={mobile} onChange={handleChange} />
          {!mobile && <div style={{ display: 'inline', color: 'red' }}>*</div>}
        </div>

        <div className='m-5'>
          City:{' '}
          <input type='text' id='city' value={city} onChange={handleChange} />
          {!city && <div style={{ display: 'inline', color: 'red' }}>*</div>}
        </div>

        <div className='m-5'>
          State:{' '}
          <input type='text' id='state' value={state} onChange={handleChange} />
          {!state && <div style={{ display: 'inline', color: 'red' }}>*</div>}
        </div>

        <div className='m-5'>
          Pincode:{' '}
          <input type='text' id='pin' value={pin} onChange={handleChange} />
          {!pin && <div style={{ display: 'inline', color: 'red' }}>*</div>}
        </div>

        <div className='m-5'>
          Date of birth:{' '}
          <input type='date' id='dob' value={dob} onChange={handleChange} />
          {!dob && <div style={{ display: 'inline', color: 'red' }}>*</div>}
        </div>

       <>
       <div onClick={handleClick} className='flex m-5'>
          <CustomBtn btnProps={btnProps} />
        </div>
        <div onClick={handleClear} className='flex m-5'>
          <CustomBtn btnProps={btnProps2} />
        </div>
        </>
      </div>
    </div>
  )
}

export default SignUp
