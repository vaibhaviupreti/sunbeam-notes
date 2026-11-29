
// Handler Function Naming Convention
//  handleElementEvent() e.g. handleClickMe1BtnClick(), handleInputTextChange(), etc.

function App() {
  // basic JS function
  function handleClickMe1BtnClick() {
    alert("Click Me1 -- Clicked!!")
  }
  // JS arrow function
  const handleClickMe2BtnClick = () => {
    alert("Click Me2 -- Clicked!!")
  }

  // Text Input Event Handler
  const handleInputTextChange = (e) => {
    //console.log("Text changed...")
    const inputText = e.target // reprent the element who generated event is to be handled
    console.log("Text: " + inputText.value)
  }

  const handleChildClick = (e) => {
    // e.target -- child btn
    // e.currentTarget -- child btn
    console.log("Child Clicked!!")
    //e.stopPropagation() // prevent event bubbling up to its parent
  }
  const handleParentClick = (e) => {
    // e.target -- child btn
    // e.currentTarget -- div parent elem
    console.log("Parent Clicked!!")
  }

  return (
    <div>
      <h3>Event Handling</h3>
      <button onClick={handleClickMe1BtnClick}>Click Me-1</button>
      <button onClick={handleClickMe2BtnClick}>Click Me-2</button>
      {/* Inline arrow fn for oneline handler - Recommended */}
      <button onClick={() => alert("Click Me3 -- Clicked!!")}>Click Me-3</button>
      <hr/>
      <input type="text" id="input" onChange={handleInputTextChange}/>
      <hr/>
      <div id="parent" onClick={handleParentClick}>
        Event Bubbling Demo <br/>
        <button id="child" onClick={handleChildClick}>Child Btn</button>
      </div>
    </div>
  )
}

export default App
