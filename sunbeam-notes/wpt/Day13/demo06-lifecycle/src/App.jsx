import { useEffect } from 'react'
import { useState, Component } from 'react'

// Assignment -- Move components to separate JSX files.

// JS (ES) class
class ClassCounter extends Component {
  // fields
  state = {count: 0}
  constructor() {
    super()
    console.log("ClassCounter.constructor() called.")
  }
  // methods
  componentDidMount() {
    console.log("ClassCounter.componentDidMount() called.")
  }
  componentWillUnmount() {
    console.log("ClassCounter.componentWillUnmount() called.")
  }
  componentDidUpdate() {
    console.log("ClassCounter.componentDidUpdate() called.")
  }
  render() {
    console.log("ClassCounter.render() called.")
    return <div>
      <h3>Class Counter</h3>
      <h4>Count = {this.state.count}</h4>
      <button onClick={() => this.setState({count: this.state.count + 1})}>Incr</button>
    </div>
  }
}

function FunctionCounter() {
  const [count, setCount] = useState(0);
  // useEffect() with two args
  // 1st arg: callback fn called after comp mount
  // 2nd arg: dependency array - empty (no dep)
  useEffect(() => {
    console.log("like componentDidMount().")
    // return callback function
    // will be called when component to be unmounted
    return () => {
      console.log("like componentWillUnmount().")
    }
  }, [])

  // useEffect() with two args
  // 1st arg: callback fn called after comp state change
  // 2nd arg: dependency array - state/prop on whose change - the callback to be called.
  useEffect(() => {
    console.log("like componentDidUpdate().")
  }, [count])

  // useEffect() with 1st arg only - callback fn
  // callback fn called after each render
  useEffect(() => {
    console.log("post render().")
  })

  return <div>
    <h3>Function Counter</h3>
      <h4>Count = {count}</h4>
      <button onClick={() => setCount(count+1)}>Incr</button>
  </div>
}

function AdvancedCounter() {
  const [count, setCount] = useState(0);
  const [color, setColor] = useState('lightgreen');
  // one time execution
  useEffect(() => {
    console.log("like componentDidMount().")
  }, [])
  // when "count" state is modified
  useEffect(() => {
    console.log("like componentDidUpdate() for 'count'.")
    if(count % 2 == 0)
      setColor('lightgreen')
    else
      setColor('lightblue')
  }, [count])
  // when "color" state is modified
  useEffect(() => {
    console.log("like componentDidUpdate() for 'color'.")
  }, [color])
  return <div style={{backgroundColor: color, padding: '5px', display: 'inline-block'}}>
    <h3>Advanced Counter</h3>
      <h4>Count = {count}</h4>
      <button onClick={() => setCount(count+1)}>Incr</button>
  </div>
}

function DangerousCounter() {
  const [count, setCount] = useState(0);
  useEffect(() => {
    console.log("like componentDidMount().")
  }, [])

  useEffect(() => {
    console.log("like componentDidUpdate().")
    setCount(count+1)
  }, [count])

  return <div>
    <h3>Dangerous Counter</h3>
      <h4>Count = {count}</h4>
      <button onClick={() => setCount(count+1)}>Incr</button>
  </div>
}

function App() {
  const [visible, setVisible] = useState(true)
  return (
    <div>
      <button onClick={() => setVisible(!visible)}>Toggle</button>
      <br/><br/>
      {/* {visible ? <ClassCounter/> : <div/>*/}
      {/* {visible && <ClassCounter/>} */}
      {/* {visible && <FunctionCounter/>} */}
      {visible && <AdvancedCounter/>}
      {/*visible && <DangerousCounter/>} */}
    </div>
  )
}

export default App
