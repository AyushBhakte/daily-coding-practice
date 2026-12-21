import { useState } from 'react'
import heroImg from './assets/hero.png'
import reactLogo from './assets/react.svg'
import viteLogo from './assets/vite.svg'
//import { use } from 'react'
// import './App.css'
import Car from './components/Car.jsx';
import Movie from './components/Movie.jsx';
function App() {
 
  // let count = 0;

   return (
        <>
            <h1>Welcome to My App</h1>
            <Car />

            <hr></hr>
            

            <h1>Use State using Array</h1>
            <Movie/>
        </>
    );


  const [count, setCount] = useState(0)
  const [name, setName] = useState("")


  const[showpassword,setShowpassword] = useState(false);

  function togglePassword() {
  setShowpassword(!showpassword);
  }

  function increment() {
    let result = count+1;
    setCount(result);
    console.log(count);
    
  }
  // else{
  //   alert("Count cannot be less than 0")
  // }

    function decrement() {
    let result = count-1;
    setCount(result);
    console.log(count);
    
  }

    function changeName() {
    let newName = prompt("Enter New Name");
    setName(newName);
  }
  return (
    <>
          <h1>States in React</h1>
          <p>count : {count}</p>
          <button onClick={increment}>Increment</button>
          <button onClick={decrement}>Decrement</button>
  <hr /><hr />
    <p>Welcome : {name}</p>
    <button onClick={changeName}>Change Name</button>
  


    <hr /><hr/>
    <h1>Conditional Render Password</h1>
    <input type={showpassword ? "text" : "password"} placeholder='Enter Password' />
    <button onClick={togglePassword}>
      {showpassword ? "Hide Password" : "Show Password"}</button>



    </>
  )
}



//   function handleIncrement() {
//     setCount(count+1);
//   }

//   function handleDecrement() {
//     setCount(count-1);

// function handleChangeName() {
//     let newName = prompt("Enter your name: ");
//     changeName(newName);
//   }


//   return(
//   <>
//     <h1>States in react</h1>

//     <p>Count : {count}</p>
//     <button onClick={handleIncrement} >Increment : {count}</button>

//     <button onClick={handleDecrement}>Decrement</button>
{/* <p>Welcome, {name}!</p>
    <button onClick={handleChangeName}>Change Name</button> */}
//   </>
//   )
// }



export default App
