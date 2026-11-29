import React, { useEffect, useState } from "react";
import TaskCard from "../components/TaskCard";
import { Link } from "react-router";
// import { findAllTasks } from "../services/tasks";


const TasksList = () => {
   
  return (
   <div>
    <TaskCard/>
    <Link to="/user/add-task">Add task page</Link>
   </div>
  );
};

export default TasksList;
