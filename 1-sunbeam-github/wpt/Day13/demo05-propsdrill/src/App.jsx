import { useState } from 'react'

// Assignment: Write in separate JSX files.

/*
// Props Drilling Problem
function GrandChild({count, setCount}) {
  return <div style={{border: '2px solid red', padding: '5px', display: 'inline-block'}}>
    <h3>Grand Child</h3>
    <button onClick={() => setCount(count + 1)}>Increment</button>
  </div>
}

function Child({count, setCount}) {
  return <div style={{border: '2px solid purple', padding: '5px', display: 'inline-block'}}>
    <h3>Child</h3>
    <GrandChild count={count} setCount={setCount}/>
  </div>
}

function Parent() {
  const [count, setCount] = useState(0)
  return <div style={{border: '2px solid blue', padding: '5px', display: 'inline-block'}}>
    <h3>Parent: {count}</h3>
    <Child count={count} setCount={setCount}/>
  </div>
}
*/

// Props Drilling Solution - Containment
function GrandChild({count, setCount}) {
  return <div style={{border: '2px solid red', padding: '5px', display: 'inline-block'}}>
    <h3>Grand Child</h3>
    <button onClick={() => setCount(count + 1)}>Increment</button>
  </div>
}

function Child(props) {
  return <div style={{border: '2px solid purple', padding: '5px', display: 'inline-block'}}>
    <h3>Child</h3>
    {props.children}
  </div>
}

function Parent() {
  const [count, setCount] = useState(0)
  return <div style={{border: '2px solid blue', padding: '5px', display: 'inline-block'}}>
    <h3>Parent: {count}</h3>
    <Child>
      <GrandChild count={count} setCount={setCount}/>
    </Child>
  </div>
}

function App() {
  return (
    <div>
      <Parent/>
    </div>
  )
}

export default App
