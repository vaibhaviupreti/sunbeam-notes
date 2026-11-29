import { Route, Routes, useNavigate } from "react-router";
import AboutUs from "./pages/AboutUs";
import Register from "./pages/register";
import Login from "./pages/login";
import WelcomePage from "./pages/welcomePage";
import TasksList from "./pages/TasksList";
import AddTask from "./pages/AddTask";
import Outro from "./pages/Outro";

function App() {
  const navigate = useNavigate();
  return (
    <div>
      <nav className="navbar navbar-expand-lg navbar-dark bg-primary">
        <a className="navbar-brand p-2" href="#">
          Task Manager
        </a>
        <button onClick={()=>{navigate('/visit-again')}} className="btn btn-dark me-2">Logout</button>
      </nav>
      <Routes>
        <Route path="/" element={<Login />} />
        <Route path="/login" element={<Login />} />
        <Route path="/visit-again" element={<Outro />} />
        <Route path="/about" element={<AboutUs />} />
        <Route path="/sign-up" element={<Register />} />
        <Route path="/add-task" element={<AddTask />} />
        <Route path="/dashboard" element={<WelcomePage />} />
        <Route path="/user/tasks" element={<TasksList />} />
      </Routes>
    </div>
  );
}

export default App;
