import { useState } from "react";
 
function Counter1() {
  const [count,setCount] = useState(0);
  return (
    <div style={{display:'flex',justifyContent:'center',alignItems:'center'}}>
      <div
        style={{ display:'flex',justifyContent:'center',alignItems:'center', width: "500px", border: "2px solid gray", height: "400px",flexDirection:'column' }}
      >
        <div>Parent</div>
        <div>Count: {count}</div>
        <div
          style={{ display:'flex',justifyContent:'center',alignItems:'center', width: "400px", border: "2px solid pink", height: "250px",flexDirection:'column' }}
        >
          <div>Child</div>
          <div
          style={{ display:'flex',justifyContent:'center',alignItems:'center', width: "250px", border: "2px solid orange", height: "150px",flexDirection:'column' }}
        >
          <div>Grand Child</div>
          <div style={{marginTop:10}}><button onClick={()=>setCount(count+1)}>Click</button></div>
        </div>
        </div>
      </div>
    </div>
  );
}

export default Counter1;
