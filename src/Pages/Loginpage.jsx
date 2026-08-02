import { useState } from 'react';
import { Mail, Lock, Eye, EyeOff } from 'lucide-react'; 
import { useNavigate } from "react-router-dom";
import axios from "axios";

// --- Reusable Input Component ---
const InputField = ({ icon: Icon, type, placeholder, ...props }) => {
  const [showPassword, setShowPassword] = useState(false);
  const isPassword = type === 'password';
  const inputType = isPassword && showPassword ? 'text' : type;

  return (
    // Mobile: mb-4 | Desktop: md:mb-5
    <div className="relative flex items-center w-full mb-4 md:mb-5">
      <div className="absolute left-4 text-slate-400">
        <Icon size={18} />
      </div>
      
      <input
        type={inputType}
        placeholder={placeholder}
        {...props}
        /* MOBILE FIRST: text-base (16px) is required to stop iOS from auto-zooming.
          DESKTOP OVERRIDE: md:text-sm makes it look sleeker on large screens.
        */
        className="w-full py-3.5 pl-11 pr-11 bg-slate-50 border border-slate-200 rounded-xl focus:outline-none focus:ring-2 focus:ring-slate-900 focus:border-slate-300 transition-all placeholder-slate-400 text-base md:text-sm"
      />

      {isPassword && (
        <button
          type="button"
          onClick={() => setShowPassword(!showPassword)}
          // Mobile: larger touch target (p-2) | Desktop: standard padding (md:p-1)
          className="absolute right-3 text-slate-400 hover:text-slate-600 transition-colors focus:outline-none p-2 md:p-1"
          aria-label={showPassword ? "Hide password" : "Show password"}
        >
          {showPassword ? <EyeOff size={18} /> : <Eye size={18} />}
        </button>
      )}
    </div>
  );
};

// --- Main Login Page Component ---
export default function LoginPage() {
  const [isSubmitting, setIsSubmitting] = useState(false);
 
  const [formData, setformData] = useState({
    username :"",
    email : "",
    password :"",
  });
  
  const navigate = useNavigate();

  const handlechanges = (e) => {
    setformData({
      ...formData,
      [e.target.name]: e.target.value
    });
  };
  const handleSignup = async (e) => {
    e.preventDefault();
    
    setIsSubmitting(true);
    try {
      const response = await axios.post(
          "http://localhost:8081/journal/public/signup",
          formData
      );

      console.log(response.data);

      alert("Account Created Successfully!");

      navigate("/signup");

    } catch (error) {
      
        console.log(error);

        alert("Unable to create account.");
    } finally {
      setTimeout(() => setIsSubmitting(false), 1500)
    }
  };

  return (
    /* MOBILE FIRST: min-h-[100dvh] handles mobile browser bars, p-4 gives edge spacing.
      DESKTOP: Layout remains centered, background fills the wide screen.
    */
    <div className="min-h-dvh w-full flex items-center justify-center bg-[#E5F0FF] bg-[url('https://media.istockphoto.com/id/1091251492/photo/flight-above-beautiful-clouds.jpg?s=612x612&w=0&k=20&c=Lc98gw83kpdIuKbJ5QT-xI4QVucrelOAB-2_l-rN91k=')] bg-cover bg-center relative p-4">
      
      <div className="absolute inset-0 bg-linear-to-b from-transparent to-white/40 z-0"></div>

      {/* Branding - Mobile: top-6 left-6 | Desktop: md:top-8 md:left-8 
      */}
      <div className="absolute top-3 left-3 md:top-8 md:left-8 flex items-center gap-2 font-bold text-lg md:text-xl  lg:text-slate-950 text-white tracking-wide z-10">
        <div className="w-7 h-7 md:w-8 md:h-8 bg-slate-950 rounded-lg flex items-center justify-center text-white text-sm md:text-base font-serif shadow-sm">
           E
        </div  >
        Echo
      </div>

   
      <div className="w-full  max-w-sm md:max-w-105 bg-white/95 backdrop-blur-xl p-6 md:p-10 rounded-4xl shadow-2xl border border-white/50 z-10">
        
        {/* Header */}
        <div className="text-center mb-6 md:mb-8">
          <h1 className="text-2xl md:text-[28px] font-bold text-slate-950 mb-2 tracking-tight">Welcome to Echo</h1>
          <p className="text-sm md:text-base text-slate-500 leading-relaxed">
            A quiet, secure place for your daily thoughts and reflections.
          </p>
        </div>

        <form onSubmit={handleSignup} className="flex flex-col">
          <InputField 
            icon={Mail} 
            type="text" 
            placeholder="Enter Username" 
            name="username" 
            value={formData.username}
            onChange={handlechanges}
            required 
          />
          <InputField 
            icon={Mail} 
            type="email" 
            placeholder="Email address" 
            name="email"
            value={formData.email}
            onChange={handlechanges} 
            required 
          />
          <InputField 
            icon={Lock} 
            type="password" 
            placeholder="Password" 
            name="password" 
            value={formData.password}
            onChange={handlechanges}
            required
          />

          

          <button 
            type="submit"
            disabled={isSubmitting}
            // Mobile: larger touch text (text-base) | Desktop: standard text (md:text-sm)
            className="w-full py-3.5 bg-slate-950 text-white rounded-xl font-medium shadow-md hover:bg-black transition-all focus:ring-4 focus:ring-slate-200 disabled:opacity-70 flex justify-center items-center gap-2 text-base md:text-sm"
          >
            {isSubmitting ? (
              <>
                <svg className="animate-spin h-4 w-4 text-white" xmlns="http://www.w3.org/2000/svg" fill="none" viewBox="0 0 24 24"><circle className="opacity-25" cx="12" cy="12" r="10" stroke="currentColor" strokeWidth="4"></circle><path className="opacity-75" fill="currentColor" d="M4 12a8 8 0 018-8V0C5.373 0 0 5.373 0 12h4zm2 5.291A7.962 7.962 0 014 12H0c0 3.042 1.135 5.824 3 7.938l3-2.647z"></path></svg>
                Creating...
              </>
            ) : (
              "Create account"
            )}
          </button>
        </form>

        <div className="relative flex items-center py-6 md:py-7">
          <div className="grow border-t border-slate-200 border-dashed"></div>
          <span className="shrink-0 mx-4 text-xs md:text-[11px] text-slate-400 uppercase tracking-wider font-semibold">OR CONTINUE WITH</span>
          <div className="grow border-t border-slate-200 border-dashed"></div>
        </div>

        <button className="w-full py-3.5 bg-white border border-slate-200 rounded-xl flex items-center justify-center gap-3 hover:bg-slate-50 transition-colors shadow-sm text-base md:text-sm font-medium text-slate-700">
          <svg className="w-5 h-5" viewBox="0 0 24 24">
            <path fill="#4285F4" d="M22.56 12.25c0-.78-.07-1.53-.2-2.25H12v4.26h5.92c-.26 1.37-1.04 2.53-2.21 3.31v2.77h3.57c2.08-1.92 3.28-4.74 3.28-8.09z" />
            <path fill="#34A853" d="M12 23c2.97 0 5.46-.98 7.28-2.66l-3.57-2.77c-.98.66-2.23 1.06-3.71 1.06-2.86 0-5.29-1.93-6.16-4.53H2.18v2.84C3.99 20.53 7.7 23 12 23z" />
            <path fill="#FBBC05" d="M5.84 14.09c-.22-.66-.35-1.36-.35-2.09s.13-1.43.35-2.09V7.07H2.18C1.43 8.55 1 10.22 1 12s.43 3.45 1.18 4.93l2.85-2.22.81-.62z" />
            <path fill="#EA4335" d="M12 5.38c1.62 0 3.06.56 4.21 1.64l3.15-3.15C17.45 2.09 14.97 1 12 1 7.7 1 3.99 3.47 2.18 7.07l3.66 2.84c.87-2.6 3.3-4.53 6.16-4.53z" />
          </svg>
          Google
        </button>

        <p className="text-center text-sm md:text-sm text-slate-500 mt-8">
          Don't have a journal yet? <a href="/signup" className="text-slate-950 font-semibold hover:underline py-1">Login</a>
        </p>

      </div>
    </div>
  );
}