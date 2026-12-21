import React from 'react'
import { useState } from 'react'

export default function Car(props) {

    // const [carName, setCarName] = useState(props.name);
    // const [color, setColor] = useState(props.color);
    // const[price,setPrice] = useState(props.price);

    const[car,setCar]= useState({
        carName: "",
        color: "",
        price: 0
    });

    const[showDetails,setshowDetails]=useState(true);

    function handleToggleDetails() {
        setshowDetails(!showDetails);
    }

    function handleChangeCarDetails(event) {
        const { name, value } = event.target;
        setCar({ ...car, [name]: value });
    }

  return (
    <div>
          <h2>Car details</h2>
        <input type="text"  placeholder='Enter car name' name='carName' value={car.carName} onChange={handleChangeCarDetails}/>
        <input type="text"  placeholder='Enter color' name='color' value={car.color} onChange={handleChangeCarDetails}/>
        <input type="number"  placeholder='Enter price' name='price' value={car.price} onChange={handleChangeCarDetails}/> 
    
    <button onClick={() => handleToggleDetails()}>
      {showDetails ? "Hide details" : "Show details"}
    </button>

    {showDetails && (
      <>
        <p>Car Name: {car.carName}</p>
        <p>Color: {car.color}</p>
        <p>Price: ${Number(car.price).toFixed(2)}</p>
      </>
    )}

        {/* <button onClick={() => setCarName("Audi")}>Change Name</button>
        <button onClick={() => setColor("blue")}>Change Color</button>
        <button onClick={() => setPrice(20000)}>Change Price</button> */}
        
    </div>
  )
}

//task 
//change the car name to "Audi" and color 
// to "blue" and price to 20000

//task2
//create button to show and hide details of the car