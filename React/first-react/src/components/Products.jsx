import React from 'react'
export default function products(props) {
  return (
    <div>
      <p>Name : {props.prod.name}</p>
      <p>Price : {props.prod.price}</p>
      <p>Color : {props.prod.color}</p>
      <p>Storage : {props.prod.storage}</p>
      <p>Proccessor : {props.prod.proccessor}</p>
    </div>
  )
}