import { useContext, useState } from "react";
import { Link, useNavigate } from "react-router";
import { toast } from "react-toastify";
import { taskSave } from "../services/tasks";
import { UserContext } from "../App";

function AddTask() {
  const [formData, setFormData] = useState({
    task_id:"",
    title:"",
    description: "",
  });
  const {user} =useContext(UserContext);
  const navigate = useNavigate();

  const handleChange = (e) =>
    setFormData({ ...formData, [e.target.id]: e.target.value });

  const handleAddTask = () => {
    try {
      // validate 
      formData.userEmail=user.email;
      const task = taskSave(formData);
      toast.success("Added new task")
      navigate("/user/tasks");
    } catch (err) {
      toast.error("Please check all inputs.");
    }
  };
  return (
    <div className="col-8 m-3 p-3 box border border-2">
      <h3>Add task Details</h3>

      <div className="form-group mb-3">
        <label for="task_id">Enter Task id: </label>
        <input
          type="number"
          id="task_id" 
          className="form-control"
          onChange={handleChange}
        />
      </div>
      <div className="form-group mb-3">
        <label for="title">Enter Task Title: </label>
        <input
          type="text"
          id="title"
          className="form-control"
          onChange={handleChange}
        />
      </div>
      <div className="form-group mb-3">
        <label for="description">Enter Description: </label>
        <input
          type="text"
          id="description"
          className="form-control"
          onChange={handleChange}
        />
      </div>

{/* add task btn */}
      <div className="form-group mb-3">
        <button className="btn btn-primary mx-3" onClick={handleAddTask}>
          Add now
        </button>
        <button className="btn btn-secondary mx-3" onClick={handleAddTask}>
          View tasks
        </button>
      </div>
    </div>
  );
}

export default AddTask;
