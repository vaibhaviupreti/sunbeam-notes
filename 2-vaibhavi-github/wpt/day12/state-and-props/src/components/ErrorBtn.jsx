import React from 'react'
import GenericBtn from './GenericBtn'

const ErrorBtn = () => {
    const btnProps = {
        btnText:"Signin button",
        color:"#fff",
        bg:"red",
        text:"Error!"
    }
  return (
    <>
        <GenericBtn btnProps={btnProps}/>
    </>
  )
}

export default ErrorBtn