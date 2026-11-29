import React from 'react'
import GenericBtn from './GenericBtn'

const Child = () => {
    const btnProps = {
        btnText:"Signin button",
        color:"#000",
        bg:"#EF2C84",
        text:"Test Button"
    }
  return (
    <>
        <div>
            <GenericBtn btnProps={btnProps} text="Sign up" color="white" bg="#496FC2"/>
        </div>
        <div>
            <GenericBtn btnProps={btnProps} text="Sign in" color="white" bg="#47BF14"/>
        </div>
    </>
  )
}

export default Child