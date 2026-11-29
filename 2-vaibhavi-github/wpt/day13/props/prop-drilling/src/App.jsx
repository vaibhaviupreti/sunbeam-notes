import { useState } from "react";
import "./App.css";
import Counter1 from "./Counter1";
import Counter2 from "./Counter2";
import Counter3 from "./Counter3";
// import 'bootstrap/dist/js/bootstrap.min.js';
 
function App() {
  const [count,setCount] = useState(0);
  return (
   <div>
    {/* <Counter1/> */}
    {/* <Counter2/> */}
    <Counter3/>
   </div>
  );
}

export default App;
