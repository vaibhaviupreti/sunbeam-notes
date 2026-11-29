import React from 'react'
import Child from './Child'
import { SuccessBtn } from './SuccessBtn'
import ErrorBtn from './ErrorBtn'

const Parent = () => {
  return (
    <div>
        <Child/>
        <SuccessBtn/>
        <ErrorBtn/>
    </div>
  )
}

export default Parent