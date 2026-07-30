import React, { createContext, useState, useEffect } from 'react';
import axios from 'axios';

export const UserContext = createContext();


export const UserProvider = ({ children }) => {
    const [username, setUsername] = useState("");

    // Fetch the username globally as soon as the app loads
    useEffect(() => {
        const fetchUser = async () => {
            const token = localStorage.getItem("token");
            if (!token) return; // Don't fetch if not logged in

            try {
                const response = await axios.get("http://localhost:8081/journal/user/username", {
                    headers: { Authorization: `Bearer ${token}` }
                });
                setUsername(response.data);
            } catch (error) {
                console.log(error);
            }
        };

        fetchUser();
    }, []);

    // Provide the username to the rest of the app
    return (
        <UserContext.Provider value={{ username, setUsername }}>
            {children}
        </UserContext.Provider>
    );
};