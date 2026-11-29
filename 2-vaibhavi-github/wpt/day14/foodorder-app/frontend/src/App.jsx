import { useState } from 'react'
import { Routes, Route } from 'react-router';
import Home from './components/Home';
import Login from './components/Login';
import { createContext } from 'react';
import ChangePassword from './components/ChangePassword';
import FoodGallery from './components/FoodGallery';
import UpdateProfile from './components/UpdateProfile';

export const AuthContext = createContext({
  name: "Guest"
})

function App() {
  const [user, setUser] = useState({name: 'Guest'})
  return <div>
    <AuthContext.Provider value={{user, setUser}}>
      <Routes>
        {/* <Route index element={<Home/>}/> */}
        <Route index element={<Login/>}/>
        <Route path='/login' element={<Login/>}/>
        <Route path='/user/foods' element={<FoodGallery/>}/>
        <Route path='/user/changepasswd' element={<ChangePassword/>}/>
        <Route path='/user/update' element={<UpdateProfile/>}/>
      </Routes>
    </AuthContext.Provider>
  </div>
}

export default App
