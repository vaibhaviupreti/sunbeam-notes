import { useState } from "react";
 
function Parent(){
  const [count,setCount] = useState(0);
  return(
    <div style={{backgroundColor:'gray',padding:'10px 40px',borderRadius:'5px',margin:'10px',}}>
      <div>Parent</div>
      <div>Count:{count}</div>
      <Child count={count} setCount={setCount} />
    </div>
  )
}

function Child({count,setCount}){
  return(
    <div style={{backgroundColor:'pink',padding:'10px 40px',borderRadius:'5px',margin:'10px',}}>
      <div>Child</div>
      <GChild count={count} setCount={setCount}/>
    </div>
  )
}

function GChild({count,setCount}){
  return(
    <div style={{backgroundColor:'brown',padding:'10px 40px',borderRadius:'5px',margin:'10px',}}>
      <div>Parent</div>
      <div><button onClick={()=>setCount(count+1)}>Count++</button></div>
    </div>
  )
}


function Counter2() {
  
  return (
   <div>
    <Parent></Parent>
   </div>
  );
}

export default Counter2;
