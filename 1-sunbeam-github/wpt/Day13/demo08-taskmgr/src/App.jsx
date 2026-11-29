import { useState } from 'react'
import Login from './components/Login'
import Register from './components/Register'
import TaskList from './components/TaskList'
import { Route, Routes } from 'react-router'

function App() {
  return (
    <div>
      <h1>Task Manager</h1>
      <Routes>
        <Route index element=<Login/> />
        <Route path="/login" element=<Login/> />
        <Route path="/register" element=<Register/> />
        <Route path="/user/tasks" element=<TaskList/> />
      </Routes>
    </div>
  )
}

export default App
