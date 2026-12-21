import { useCallback, useId, useState } from 'react'

function App() {
  const nameId = useId();
  const passwordId = useId();
  const[showPassword, setshowPassword] = useState(false);
  const handleClick = useCallback(()=>{
    alert("Hello!");
  });
  return(
    <div style={{padding:100}}>
      <label htmlFor= {nameId}>Enter Name : </label>
      <input type="text" id={nameId}></input>
        <br></br>
      <label htmlFor={passwordId}>Enter Password</label>
      <input type={showPassword?"text":"password"} id={passwordId}></input>
      <button onClick={()=>setshowPassword(!showPassword)}>
        {showPassword ?"Hide":"Show"}
      </button>
     <br></br>
      <button onClick={handleClick}> Okay </button>

    </div>
  )
}
export default App
