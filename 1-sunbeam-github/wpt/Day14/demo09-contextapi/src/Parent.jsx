import { createContext, useState } from "react"
import Child from "./Child"

// step 1: create the context.
export const CounterContext = createContext(0)

function Parent() {
    const [count, setCount] = useState(0)
    return <div>
        <h3>Parent: {count}</h3>
        {/*step 2: provide the context to components below*/}
        <CounterContext.Provider value={{count, setCount}}>
            <Child/>
        </CounterContext.Provider>
    </div>
}

export default Parent