import { useState } from 'react'
import heroImg from './assets/hero.png'
import reactLogo from './assets/react.svg'
import viteLogo from './assets/vite.svg'
import './App.css'
import Header from './components/Header'
import Food from './components/Food'
import Products from './components/Products'
import Flowers from './components/Flowers'
import Student from './components/Student'
import Message from './components/Message'
function App() 
{
    let products ={
      name:"MacBook",
      price:260000,
      color:"Grey",
      storage:"256GB",
      proccessor:"m4"
    }

    let flowers = [
      "Rose",
      "Sunflower",
      "Lilly",
      "Jasmine",
      "Mogra",
      "Lotus",
      "Hibiscus"
    ]

    let menu = [
      {
      name:"chai",
      price:30,
      add:"Khedshivpur"
      },
      {
      name:"pohe",
      price:60,
      add:"Nal Stop"
      },
      {
      name:"dosa",
      price:120,
      add:"FC Road"
      },
      {
      name:"chai",
      price:30,
      add:"Khedshivpur"
      },
      {
      name:"bun maska",
      price:90,
      add:"Kolhapur"
      },
      {
      name:"Masala Doodh",
      price:50,
      add:"satara"
      }


    ]

    function greet() {
      alert("Congratulations On Completing Props Concepts In React")
    }
  return (
    <>
        <Header></Header>
        {/* <Food name="Chai" price={30} add="Pune"></Food>
        <Food name="Bun Maska" price={90} add="Kolhapur"></Food>
        <Food name="Masala Doodh" price={50} add="Satara"></Food> */}

        <Food items={menu}></Food>

       <hr />
        <Products prod={products}></Products>
      <hr />
        <Flowers flowers={flowers}></Flowers>
        <hr />
        <hr />
        <Student name="Giresh" address="pune"></Student>
        <hr />
        <hr />
        <Message message={greet}></Message>
     </>
  )
}
export default App