import React from 'react'
import GenericBtn from './GenericBtn'

export const SuccessBtn = () => {
    const btnProps = {
        btnText:"Signin button",
        color:"#fff",
        bg:"green",
        text:"Success!"
    }
  return (
    <>
        <GenericBtn btnProps={btnProps}/>
    </>
  )
}
