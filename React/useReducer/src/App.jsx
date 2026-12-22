import { useReducer } from "react";
function operate(state, action) {
  if(action === "Increment")
    return state + 1;
  else if(action === "Decrement")
    return state - 1;
  else
    return 0;
}
function App() {
  const[count, abc] = useReducer(operate, 0);
  
  return (
    <>
    <div>
    Count: {count}
    <button onClick={() => abc("Increment")}>+</button>
    <button onClick={() => abc("Decrement")}>-</button>
    <button onClick={() => abc("Reset")}>Reset</button>
    </div>
    </>
  );
}
export default App;