
import { useContext } from 'react';
import { UserContext } from '../App';

function Alphonso() {
    const str = useContext(UserContext);

    return (
        <>
            <h1>This is Alphonso.jsx, the last component!</h1>
            <h2>Using the value from App.jsx: {str}</h2>
            
        </>
    );
}

export default Alphonso;
