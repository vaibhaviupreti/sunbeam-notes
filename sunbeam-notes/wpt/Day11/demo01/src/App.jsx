import { useState } from 'react'
import reactLogo from './assets/react.svg'
import viteLogo from '/vite.svg'
import ReactInfo from './components/ReactInfo';

// Component Reusability - ReactInfo
function App() { 
  return <div>
    <h1>Hello React!</h1> 
    <ReactInfo/>
    <ReactInfo/>
  </div>;
}

export default App
