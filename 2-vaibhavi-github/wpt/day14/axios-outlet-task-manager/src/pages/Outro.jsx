import React from 'react'
import { Link } from 'react-router'

const Outro = () => {
  return (
    <>
      <div>Visit again</div>
      <Link to={'/login'}>Login again</Link>
    </>
  )
}

export default Outro