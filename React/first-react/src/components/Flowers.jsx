import React from 'react'
export default function Flowers(props)  {
  return(
    <div>
        <h2>List Of Flowers</h2>
        <ol>
            {props.flowers.map((f,index)=>(
                <li key={index}>{f}</li>
            ))}
        </ol>
    </div>
  )
}
