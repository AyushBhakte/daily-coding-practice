
import './App.css'
import React, { useState } from "react";

function Calculator() {

    const [num1, setNum1] = useState("");
    const [num2, setNum2] = useState("");
    const [result, setResult] = useState(null);

    const calculate = (operator) => {

        const a = Number(num1);
        const b = Number(num2);

        if (operator === "+") {
            setResult(a + b);
        }
        else if (operator === "-") {
            setResult(a - b);
        }
        else if (operator === "*") {
            setResult(a * b);
        }
        else if (operator === "/") {
            setResult(b === 0 ? "Cannot divide by zero" : a / b);
        }
    };

    return (
        <div>
            <h2>Simple Calculator</h2>

            <input
                type="number"
                placeholder="Enter first number"
                value={num1}
                onChange={(e) => setNum1(e.target.value)}
            />

            <br /><br />

            <input
                type="number"
                placeholder="Enter second number"
                value={num2}
                onChange={(e) => setNum2(e.target.value)}
            />

            <br /><br />

            <button onClick={() => calculate("+")}>+</button>
            <button onClick={() => calculate("-")}>-</button>
            <button onClick={() => calculate("*")}>*</button>
            <button onClick={() => calculate("/")}>/</button>

            <h3>Result: {result ?? ""}</h3>

        </div>
    );
}

export default Calculator;
