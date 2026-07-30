import React, { useEffect, useState, useContext } from 'react'; // 1. Added useContext
import { UserContext } from '../context/UserContext';
import Entries from '../Components/Entries';
import AddEntriesmsg from '../Components/AddEntriesmsg';
import axios from 'axios';

const Home = () => {
    const [entries, setEntries] = useState([]); 
    
    // Make sure this matches the variable name in your UserProvider exactly
    const { username } = useContext(UserContext)
    
    const fetchData = async () => {
        try {
            const token = localStorage.getItem("token");

            // 3. Fixed the axios call to await the response and save it to a variable
            const entriesResponse = await axios.get("http://localhost:8081/journal/journal", {
                headers: { Authorization: `Bearer ${token}` },
            });

            setEntries(entriesResponse.data);

        } catch (error) {
            console.log(error);
            if (error.response?.status === 401) {
                localStorage.removeItem("token");
                window.location.href = "/login";
            }
        }
    };

    useEffect(() => {
        fetchData();
    }, []);

    return (
        <div className="min-h-[100dvh] w-full bg-[url('https://media.istockphoto.com/id/1091251492/photo/flight-above-beautiful-clouds.jpg?s=612x612&w=0&k=20&c=Lc98gw83kpdIuKbJ5QT-xI4QVucrelOAB-2_l-rN91k=')] bg-cover bg-center  flex flex-col overflow-y-auto">
            
            <div className="absolute bg-gradient-to-b from-transparent to-white/50 z-0 pointer-events-none"></div>

            <nav className="relative z-10 w-full p-4 sm:p-6 flex justify-between items-center">
                <div className="flex items-center gap-2 font-bold text-lg md:text-xl text-slate-950 tracking-wide">
                    <div className="w-7 h-7 md:w-8 md:h-8 bg-slate-950 rounded-lg flex items-center justify-center text-white text-sm md:text-base font-serif shadow-sm">
                        E
                    </div>
                    Echo
                </div>

                {/* 4. Changed Username to lowercase 'username' to match the context variable */}
                <button className="bg-white/70 backdrop-blur-md text-slate-950 border border-slate-200 rounded-xl px-4 py-2 text-sm font-semibold hover:bg-white transition-colors shadow-sm">
                    {username ? username.charAt(0).toUpperCase() + username.slice(1) : "Profile"}
                </button>
            </nav>

            <main className="relative z-10 flex flex-col items-center px-4 pt-2 sm:pt-8 w-full max-w-4xl mx-auto pb-10">
                <p className="text-sm md:text-base text-slate-700 bg-white/60 backdrop-blur-md px-6 py-3.5 rounded-2xl mb-6 text-center shadow-sm border border-white/50 w-full max-w-2xl font-medium">
                    A safe and private space to reflect, express your feelings, and track your emotional patterns over time.
                </p>

                <div className="w-full bg-white/85 backdrop-blur-xl border border-white/50 shadow-[0_8px_30px_rgb(0,0,0,0.08)] rounded-[2rem] p-6 md:p-10 lg:h-[60vh] h-[67vh] flex flex-col transition-all">
                    
                    {entries.length === 0 ? (
                        <AddEntriesmsg /> 
                    ) : (
                        <Entries entries={entries} onRefresh={fetchData} />
                    )}
                </div>
            </main>
        </div>
    );
};

export default Home;