import { useState } from "react";
 
function Parent(){
  const [count,setCount] = useState(0);
  return(
    <div style={{backgroundColor:'gray',border:'1px solid white',padding:'10px 40px',borderRadius:'5px',margin:'10px',}}>
      <div>Parent</div>
      <div>Count:{count}</div>
      <Child>
        <Child3>
          <Child2>
            <GChild count={count} setCount={setCount} />
          </Child2>
        </Child3>
      </Child>
    </div>
  )
}

function Child({children}){
  return(
    <div style={{backgroundColor:'brown',border:'1px solid white',padding:'10px 40px',borderRadius:'5px',margin:'10px',}}>
      <div>Child</div>
      <div>{children}</div>
      <Child3/>
    </div>
  )
}

function Child3({children}){
  return(
    <div style={{backgroundColor:'brown',border:'1px solid white',padding:'10px 40px',borderRadius:'5px',margin:'10px',}}>
      <div>Child</div>
      <div>{children}</div>
      <Child2/>
    </div>
  )
}

function Child2({children}){
  return(
    <div style={{backgroundColor:'brown',border:'1px solid white',padding:'10px 40px',borderRadius:'5px',margin:'10px',}}>
      <div>Child</div>
      <div>{children}</div>
      <GChild count={"children.count"} setCount={"children.setCount"} />
    </div>
  )
}

function GChild({count,setCount}){
  return(
    <div style={{backgroundColor:'gray',border:'1px solid white',padding:'10px 40px',borderRadius:'5px',margin:'10px',}}>
      <div>Grand Child</div>
      <div><button onClick={()=>setCount(count+1)}>Count++</button></div>
    </div>
  )
}


function Counter3() {
  
  return (
   <div>
    <Parent/>
   </div>
  );
}

export default Counter3;
