import { Route, Routes } from "react-router";
import AboutUs from "./pages/AboutUs";
import Register from "./pages/register";
import Login from "./pages/login";
import WelcomePage from "./pages/welcomePage";
import TasksList from "./pages/TasksList";
import AddTask from "./pages/AddTask";
import Outro from "./pages/Outro";
import { createContext, useState } from "react";
import Layout from "./Layout";
export const UserContext = createContext();
function App() {
  const [user,setUser] = useState(null)
  
  return (
    <div>
      <UserContext.Provider value={{user,setUser}} >
      <Routes>
        <Route path="/user" element={<Layout />}>
          <Route path="add-task" element={<AddTask />} />
          <Route path="dashboard" element={<WelcomePage />} />
          <Route path="tasks" element={<TasksList />} />
        </Route>
        <Route path="/" element={<Login />} />
        <Route path="/login" element={<Login />} />
        <Route path="/visit-again" element={<Outro />} />
        <Route path="/about" element={<AboutUs />} />
        <Route path="/sign-up" element={<Register />} />
      </Routes>
      </UserContext.Provider>
    </div>
  );
}

export default App;
