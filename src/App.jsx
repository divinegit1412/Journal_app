import React from 'react'

import LoginPage from './Pages/Loginpage'
import Signin from './Pages/Signin'
import Admin from './Pages/Admin'
import Home from './Pages/Home'
import { Route, Routes } from 'react-router-dom'
import CreateEntries from './Pages/CreateEntries'

  //  <LoginPage/>
  //  <Signin/>
  // <Admin/>
  // <Home/>

const App = () => {
  return (
   <div>
    <Routes>
    <Route path='/main' element={<Home/>}/>
    <Route path='/' element={<LoginPage/>}/>
    <Route path='/signup' element={<Signin/>}/>
    <Route path='/admin' element={<Admin/>}/>
    <Route path='/entries' element={<CreateEntries/>}/>
    </Routes>
   </div>
  )
}

export default App