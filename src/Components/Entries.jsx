import React from 'react';
import { Calendar, MoreVertical, Plus } from 'lucide-react'; // Install lucide-react;

import Mess from './Mess';
import { useNavigate } from 'react-router-dom';
import { UserContext } from '../context/UserContext';

// Note: I added an 'entries' prop here so it can receive data from Home.jsx
const Entries = ({ entries, onRefresh }) => {
    const navigate = useNavigate();


    return (
        <div className='w-full flex flex-col h-full'>

            {/* Header Section for the List */}
            <div className='flex justify-between items-center mb-6 px-1 '>
                <h2 className='text-xl md:text-2xl font-bold text-slate-900 tracking-tight'>Recent Entries</h2>
                <button
                    onClick={() => navigate("/entries")}
                    className='group flex items-center gap-1.5 bg-slate-950 text-white px-4 py-2 rounded-lg text-sm font-medium hover:bg-black hover:-translate-y-0.5 hover:shadow-md active:scale-95 transition-all duration-200 shadow-sm'
                >
                    <Plus size={16} className='transition-transform duration-300 group-hover:rotate-90' />
                    New
                </button>
            </div>

            {/* The List of Cards */}
            <div className='flex flex-col gap-4 pr-1 pb-4 overflow-y-auto '>
                {entries.map((entry) => (
                    <Mess
                        key={entry.id}
                        id={entry.id}
                        title={entry.title}
                        date={entry.date}
                        content={entry.content}
                        onRefresh={onRefresh}
                    />
                ))}
            </div>
        </div>
    );
};

export default Entries;