import React from 'react'
import '../assets/Styles.css'

const GenericBtn = ({...props}) => {
    console.log(props);
    const {text,bg,color,btnProps} = props
  return (
    <div>
        {/* <button className="main" style={{backgroundColor:bg,color:color}}>{text}</button> */}
        <button className="main" style={{backgroundColor:btnProps.bg,color:btnProps.color}}>{btnProps.text}</button>
        {/* <button style={{backgroundColor:bg,color:color}}>{text}</button> */}
    </div>
  )
}

export default GenericBtn