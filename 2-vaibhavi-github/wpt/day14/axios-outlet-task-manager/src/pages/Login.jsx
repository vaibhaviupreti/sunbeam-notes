import { useContext, useState } from "react";
import { Link, useNavigate } from "react-router";
import { findUserByCredentials } from "../services/users";
import { toast } from "react-toastify";
import { UserContext } from "../App";

function Login() {
  const [formData, setFormData] = useState({
    email: "",
    passwd: "",
  });
  const navigate = useNavigate();
  const {setUser} = useContext(UserContext);

  const handleChange = (e) =>
    setFormData({ ...formData, [e.target.id]: e.target.value });

  const handleSubmitClick = () => {
    try {
      // validate login
      const userData = findUserByCredentials(formData);
      // if success, go to task list
      if(userData){
        setUser(userData);   
        navigate("/user/tasks");
      }else{
        navigate('/login')
      }
    } catch (err) {
      // otherwise toast error
      toast.error("Invalid email or password.");
    }
  };
  return (
    <div className="col-8 m-3 p-3 box border border-2">
      <h3>Login</h3>

      <div className="mb-3">
        <label for="basic-url" class="form-label">
          Fill the details below to login
        </label>
      </div>

      <div className="form-group mb-3">
        <label for="email">Email: </label>
        <input
          type="text"
          id="email"
          className="form-control"
          onChange={handleChange}
        />
      </div>
      <div className="form-group mb-3">
        <label for="passwd">Password: </label>
        <input
          type="password"
          id="passwd"
          className="form-control"
          onChange={handleChange}
        />
      </div>
      <div className="form-group mb-3">
        <button className="btn btn-primary mx-3" onClick={handleSubmitClick}>
          Sign In
        </button>
        <Link className="btn btn-secondary mx-3" to="/sign-up">
          Sign Up
        </Link>
      </div>
    </div>
  );
}

export default Login;
