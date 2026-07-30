import React from 'react';
import { Calendar, Trash2, Undo2Icon,  } from "lucide-react";
import axios from 'axios';

// PRO TIP: Accept props so the card can display different data every time it's used
const Mess = ({ id , title, date, content ,onRefresh}) => {

    const deleteMsg = async (id) =>{
        try {

      const token = localStorage.getItem("token");

      const response = await axios.delete(
        `http://localhost:8081/journal/journal/id/${id}`,
    
        {
          headers: {
            Authorization: `Bearer ${token}`
          }
        }

      )

      alert("Jouranl Entry Deleted Succesfully!!")
      onRefresh();

    } catch (error) {
      console.log(error);

      if (error.response) {
        alert(error.response.data);
      } else {
        alert("Something went wrong!");
      }
    }
    }
  return (
    <div className='group bg-white/70 backdrop-blur-sm border  border-slate-200 rounded-2xl p-5 md:p-6 hover:shadow-md transition-all cursor-pointer hover:bg-white'>
        
        <div className='flex justify-between items-start mb-2.5'>
            <span className='text-xs font-semibold text-slate-400 uppercase tracking-wider flex items-center gap-1.5'>
                <Calendar size={14} /> {date}
            </span>
            <button
            onClick={() => deleteMsg(id)} 
            className='text-slate-400 hover:text-slate-900 transition-colors p-1'>
                <Trash2 size={18} />
            </button>
        </div>

        <h3 className='text-lg font-bold text-slate-900 mb-1.5'>
        {title}    
         </h3>
        
        <p className='text-slate-600 text-sm leading-relaxed line-clamp-2'>
           {content}
        </p>

    </div>
  )
}

// Consider renaming this file from 'Mess.jsx' to 'EntryCard.jsx' for better clarity!
export default Mess;