import { useState } from "react";
import { Link, useNavigate } from "react-router";
import { userSave } from "../services/users";
import { toast } from "react-toastify";

function Register() {
  const [formData, setFormData] = useState({
    name:"",
    mobile:"",
    email: "",
    passwd: "",
    passwd2: "",
  });
  const navigate = useNavigate();

  const handleChange = (e) =>
    setFormData({ ...formData, [e.target.id]: e.target.value });

  const handleRegisterUser = () => {
    try {
      // validate login
      const user = userSave(formData);
      // if success, go to login
      navigate("/login");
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
          Please sign up
        </label>
      </div>
{/* name */}
      <div className="form-group mb-3">
        <label for="name">Enter your Full Name: </label>
        <input
          type="text"
          id="name"
          className="form-control"
          onChange={handleChange}
        />
      </div>
{/* mobile */}
      <div className="form-group mb-3">
        <label for="mobile">Enter your mobile: </label>
        <input
          type="text"
          id="mobile"
          className="form-control"
          onChange={handleChange}
        />
      </div>
{/* email */}
      <div className="form-group mb-3">
        <label for="email">Enter your Email: </label>
        <input
          type="text"
          id="email"
          className="form-control"
          onChange={handleChange}
        />
      </div>
{/* passwd */}
      <div className="form-group mb-3">
        <label for="passwd">Enter your Password: </label>
        <input
          type="password"
          id="passwd"
          className="form-control"
          onChange={handleChange}
        />
      </div>
{/* passwd2 */}
      <div className="form-group mb-3">
        <label for="passwd2">Enter your Password again: </label>
        <input
          type="password"
          id="passwd2"
          className="form-control"
          onChange={handleChange}
        />
      </div>
{/* register and login btn */}
      <div className="form-group mb-3">
        <button className="btn btn-primary mx-3" onClick={handleRegisterUser}>
          Register
        </button>
        <Link className="btn mx-3" style={{color:'#0B5ED7'}} to="/sign-up">
          Already signed up ?
        </Link>
      </div>
    </div>
  );
}

export default Register;
