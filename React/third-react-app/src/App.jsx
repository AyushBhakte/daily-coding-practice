import { useEffect, useState } from 'react'
import heroImg from './assets/hero.png'
import reactLogo from './assets/react.svg'
import viteLogo from './assets/vite.svg'
import './App.css'


function App() {

    const [r, setRed] = useState(0);
    const [g, setGreen] = useState(0);
    const [b, setBlue] = useState(0);

// useEffect(() => {
//   document.title = "Count : " + count;
// }, [count]);

useEffect(() => {
    const box = document.getElementById("box");

    console.log("useEffect is running");
    console.log("Red:", r, "Green:", g, "Blue:", b);

    const color = `rgb(${r}, ${g}, ${b})`;

    console.log("Color:", color);

    box.style.backgroundColor = color;

}, [r, g, b]);
    return (
        <>
            <div
            id="box"
            style={{
                backgroundColor: `white`,
                height: 300,
                width: 300
            }}>

            </div>

            <h3>Red: {r}</h3>

            <button onClick={() => setRed(r + 5)}>
                Red
            </button>

            <h3>Green: {g}</h3>

            <button onClick={() => setGreen(g + 5)}>
                Green
            </button>

            <h3>Blue: {b}</h3>

            <button onClick={() => setBlue(b + 5)}>
                Blue
            </button>

        </>
    );
}

export default App;

