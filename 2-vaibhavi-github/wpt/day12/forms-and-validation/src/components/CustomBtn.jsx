import React from 'react'
import '../assets/style.css'

const CustomBtn = ({...props}) => {
    const {btnProps} = props
  return (
    <div>
        <button className="btn" style={{backgroundColor:btnProps.bg,color:btnProps.color}}>{btnProps.text}</button>
    </div>
  )
}

export default CustomBtn