import { useRef, useState } from "react";
function App() {
  // const myref = useRef(null);
  // const [count, setCount] = useState(0);
  const count = useRef(0);

  // function countChracters() {
  //   const msg = myref.current.value;
  //   myref.current.vaule = " ";
  //   setCount(msg.length);
  //   myref.current.focus();
  // }

  function handleClick(){
    count.current ++;
    console.log(count.current);
  }
  return(
    <div style={{padding:50}}>
      {/* <input type="text" ref={myref}/><br></br>
      <button onClick={countChracters}> Count</button>
      <h2> Count : {count}</h2> */}

        <h2>Button Click Counter</h2>
        <button onClick={handleClick}>
          Click Me
        </button>
        <h2>Count : {count.current}</h2>
    </div>
  );
}

export default App