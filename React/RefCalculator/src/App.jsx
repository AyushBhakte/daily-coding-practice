
import { useState, useEffect, useRef } from 'react'
import './App.css'

function App() {

  const [num1, setNum1] = useState('')
  const [num2, setNum2] = useState('')
  const [result, setResult] = useState('')

  const inputRef = useRef(null)

  useEffect(() => {
    inputRef.current.focus()
  }, [])

  function addition() {
    setResult(Number(num1) + Number(num2))
  }

  function subtraction() {
    setResult(Number(num1) - Number(num2))
  }

  function multiplication() {
    setResult(Number(num1) * Number(num2))
  }

  function division() {
    if (Number(num2) === 0) {
      setResult('Cannot divide by zero')
    } else {
      setResult(Number(num1) / Number(num2))
    }
  }

  return (
    <div className="calculator">

      <div className="input-section">

        <input
          ref={inputRef}
          type="number"
          placeholder="Enter first number"
          value={num1}
          onChange={(e) => setNum1(e.target.value)}
        />

        <input
          type="number"
          placeholder="Enter second number"
          value={num2}
          onChange={(e) => setNum2(e.target.value)}
        />

        <button onClick={addition}>+</button>

        <button onClick={subtraction}>-</button>

        <button onClick={multiplication}>x</button>

        <button onClick={division}>/</button>

      </div>

      <h1>Result: {result}</h1>

    </div>
  )
}

export default App
