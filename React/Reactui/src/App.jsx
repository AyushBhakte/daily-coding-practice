
import { useState, useEffect } from 'react';
import './App.css';

function App() {

    const [size, setSize] = useState("");
    const [color, setColor] = useState("");
    const [text, setText] = useState("");

    const [heading, setHeading] = useState("React JS");

    const [style, setStyle] = useState({
        fontSize: "32px",
        color: "blue"
    });

    useEffect(() => {

        setStyle({
            fontSize: size ? size + "px" : "32px",
            color: color ? color : "blue"
        });

    }, [heading]);

    const handleChange = () => {

        setHeading(text || "React JS");

    };

    return (
        <div className="container">

            <h1 style={style}>{heading}</h1>

            <input
                type="number"
                placeholder="size"
                value={size}
                onChange={(e) => setSize(e.target.value)}
            />

            <input
                type="text"
                placeholder="color"
                value={color}
                onChange={(e) => setColor(e.target.value)}
            />

            <input
                type="text"
                placeholder="text"
                value={text}
                onChange={(e) => setText(e.target.value)}
            />

            <button onClick={handleChange}>
                Change
            </button>

        </div>
    );
}

export default App;
