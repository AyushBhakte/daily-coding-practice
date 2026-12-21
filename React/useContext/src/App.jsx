import { createContext } from 'react';
import Fruit from './components/Fruit';

export const UserContext = createContext();

function App() {
    const str = "CyberSuccess";

    return (
        <>
            <UserContext.Provider value={str}>
                <h1>This is App.jsx, the main component!</h1>
                <Fruit />
            </UserContext.Provider>
        </>
    );
}

export default App;