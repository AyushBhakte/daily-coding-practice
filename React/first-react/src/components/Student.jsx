import React from "react";
export default function Student({name="Guest",address="NA"})  {
  return(
    <div>
        <h2>Student Info</h2>
        <p>Name : {name}</p>
        <p>Address : {address}</p>
    </div>
  )
}
