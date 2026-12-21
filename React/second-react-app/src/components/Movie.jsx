import React, { useState } from 'react'

export default function Movie()  {

    const[movies,setMovies]=useState
    ([
        {id:1,name:"Sholay",ticket:100},
        {id:2,name:"krish",ticket:300},
        {id:3,name:"Dhuradhar",ticket:500}
    ])


function addMovie() {

    const movieId = movies.length + 1;

    const movieName = prompt("Enter Movie Name");

    const movieTicket = Number(prompt("Enter Movie Ticket"));

    const newMovie = {
        id: movieId,
        name: movieName,
        ticket: movieTicket
    };

    setMovies([...movies, newMovie]);
}

function updateMovie(movieId) {
    const updatedMovies = movies.map(m=>{
        if (m.id===movieId) {
            return{
                ...m,
                ticket:1000
            }
        }
        return m;
    })
    setMovies(updatedMovies);
}

function deleteMovie(movieId) {
    const movieIndex = movies.findIndex(m=> m.id===movieId);
    const updatedMovies = [...movies];
    updatedMovies.splice(movieIndex,1);
    setMovies(updatedMovies)

}
    return(
    <div>
        <h2>Movie Details</h2>
        <table border={2}>
            <thead>
                <tr>
                    <th>ID</th>
                    <th>Name</th>
                    <th>Ticket</th>                
                </tr>
            </thead>
            <tbody>
                {
                    movies.map(m=>(
                        <tr key={m.id}>
                            <td>{m.id}</td>
                            <td>{m.name}</td>
                            <td>{m.ticket}</td>
                            <td>
                                <button onClick={() => updateMovie(m.id)}>
                                Update Ticket
                                </button>
                            </td>
                            <td>
                                <button onClick={() => deleteMovie(m.id)}>
                                Delete
                                </button>
                            </td>                       
                        </tr>
                    ))
                }
            </tbody>
        </table>
        <button onClick={addMovie}>Add Movie</button>
    </div>
  )
}
