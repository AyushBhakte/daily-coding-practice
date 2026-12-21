import React from 'react'

export default function Food({items}) {
  return (
    <div>
      <table border={1}>
        <thead>
          <tr>
            <th>Name</th>
            <th>Price</th>
            <th>Address</th>
          </tr>
        </thead>

        <tbody>
          {items.map((m, index) => (
            <tr key={index}>
              <td>{m.name}</td>
              <td>{m.price}</td>
              <td>{m.add}</td>
            </tr>
          ))}
        </tbody>
      </table>
    </div>
  )
}