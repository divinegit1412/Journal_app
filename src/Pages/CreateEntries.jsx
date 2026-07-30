import React, { useState ,useContext} from "react";
import { ArrowLeft, CalendarDays, ChevronRight } from "lucide-react";
import { useNavigate } from "react-router-dom";
import axios from "axios";
import { UserContext } from "../context/UserContext";

const moods = ["😊", "😁", "😇", "🥰", "😜", "🤩"];



const CreateEntries = () => {


  const [selectedMood, setSelectedMood] = useState(null);

  const [Journal, setJournal] = useState({
    title: "",
    content: "",

  });

  const navigate = useNavigate();

  const handleData = (e) => {
    setJournal({
      ...Journal,
      [e.target.name]: e.target.value
    });

  }

  const setvalues = async () => {
    try {

      const token = localStorage.getItem("token");

      const response = await axios.post(
        "http://localhost:8081/journal/journal",
        Journal,
        {
          headers: {
            Authorization: `Bearer ${token}`
          }
        }

      )

      alert("Jouranl Entry Created Succesfully!!")




      navigate("/main")

    } catch (error) {
      console.log(error);

      if (error.response) {
        alert(error.response.data);
      } else {
        alert("Something went wrong!");
      }
    }
  }

   
    const { username } = useContext(UserContext) ;

  return (
    <div className="h-screen w-screen bg-cover bg-center bg-[url('https://media.istockphoto.com/id/1091251492/photo/flight-above-beautiful-clouds.jpg?s=612x612&w=0&k=20&c=Lc98gw83kpdIuKbJ5QT-xI4QVucrelOAB-2_l-rN91k=')] ">

      <div className="absolute bg-linear-to-b from-transparent to-white/50 z-0 pointer-events-none"></div>
      <div>


        <nav className="relative z-10 w-full p-4 sm:p-6 flex justify-between items-center">
          {/* Logo */}
          <div className="flex items-center gap-2 font-bold text-lg md:text-xl text-slate-950 tracking-wide">
            <div className="w-7 h-7 md:w-8 md:h-8 bg-slate-950 rounded-lg flex items-center justify-center text-white text-sm md:text-base font-serif shadow-sm">
              E
            </div>
            Echo
          </div>

          {/* Profile Button */}
          <button className="bg-white/70 backdrop-blur-md text-slate-950 border border-slate-200 rounded-xl px-4 py-2 text-sm font-semibold hover:bg-white transition-colors shadow-sm">
            {username ? username.charAt(0).toUpperCase() + username.slice(1) : "Profile"}
          </button>
        </nav>
      </div >


      {/* header section */}
      <div className=' w-ful h-[90%] lg:h-[85%] lg:pl-10 lg:w-[95%] flex justify-center items-center'>
        <div className=' bg-white h-[95%] w-[95%] rounded-2xl'>
          <div className="flex items-center justify-between px-4 py-4 border-b">
            <button
              onClick={() => navigate("/main")}
            >
              <ArrowLeft size={22} />
            </button>

            <h1 className="font-semibold text-lg">
              New Entry
            </h1>

            <button
              onClick={setvalues}
              className="font-semibold text-slate-800 px-4 py-2 rounded-lg hover:bg-slate-100 hover:text-slate-950 active:scale-95 transition-all duration-200"
            >
              Create
            </button>
          </div>
          {/* Date Card */}
          <div >
            <div className="bg-slate-100 rounded-xl px-4 py-3 flex items-center justify-between">
              <div className="flex items-center gap-2">
                <CalendarDays size={18} />
                <span className="font-medium">
                  Monday, 26 May, 2025
                </span>
              </div>

              <ChevronRight size={18} />
            </div>
          </div>

          {/* Mood Section */}
          <div className="px-4">
            <p className="text-sm text-slate-500 mb-4">
              How do you feel?
            </p>

            <div className="flex justify-between">
              {moods.map((mood, index) => (
                <button
                  key={index}
                  onClick={() => setSelectedMood(index)}
                  className={`text-3xl transition-all duration-200 ${selectedMood === index
                    ? "scale-125"
                    : "hover:scale-110"
                    }`}
                >
                  {mood}
                </button>
              ))}
            </div>
          </div>

          {/* Title */}
          <div className="px-4 mt-6">
            <input
              type="text"
              placeholder="Title"
              className="w-full border-b border-slate-200 outline-none py-2 text-lg"
              name="title"
              value={Journal.title}
              onChange={handleData}
            />
          </div>

          {/* Journal Content */}
          <div className="px-4 mt-4">
            <textarea
              placeholder="Start writing..."
              className="w-full min-h-[220px] resize-none outline-none text-slate-700"
              name="content"
              value={Journal.content}
              onChange={handleData}
            />
          </div>

        </div>

      </div>
    </div>
  )
}

export default CreateEntries