import React, { useContext, useEffect, useState } from "react";
import { Link, useNavigate } from "react-router";
import { toast } from "react-toastify";
import { deleteTaskById, findAllTasks } from "../services/tasks";
import { UserContext } from "../App";
// import taskImage from "../assets/images/task.jpeg";

const TaskCard = () => {
  const[tasks,setTasks] = useState([])
  const[refresh,setRefresh]=useState(false);

  const{user} = useContext(UserContext);
  const navigate =useNavigate();

  useEffect(()=>{
      if(user){
        console.log("user we got: ",user)
        const task_data = findAllTasks()
        const userSpecificTasks = task_data.filter((t)=>t.userEmail===user.email)
        setTasks(userSpecificTasks);
        console.log("all tasks we have",task_data);
      }else{navigate('/login')}
  },[refresh])


  function handleDeleteTask(id) {
    const status = deleteTaskById(id);
    console.log("id..task-id 13///..",id)
    if (status) {
      toast.warning("Deleted");
      setRefresh(!refresh);
    }
  }
  return (
    <>
      <h3 style={{ color: "blue" }}>All tasks</h3>
      {/* style="width: 18rem" */}
      {tasks?.map((tasks, index) => (
        <div key={index} className="card m-2">
          <div className="p-2 d-flex flex-row border justify-content-between">
            <div className="d-flex">
              <img
                className="card-img-top"
                src={"assets/task.jpg"}
                alt="Task"
              />
            </div>
            <div
              style={{ color: "red", cursor: "pointer" }}
              onClick={() => {
                handleDeleteTask(tasks?.id);
              }}
            >
              <u>
                <b>Delete this task</b>
              </u>
            </div>
          </div>
          <div className="card-body">
            <h5 className="card-title">{tasks?.title}</h5>
            <p className="card-text">{tasks?.description}</p>
            <Link to="/user/add-task" className="btn btn-primary">
              Add Task
            </Link>
          </div>
        </div>
      ))}
    </>
  );
};

export default TaskCard;
