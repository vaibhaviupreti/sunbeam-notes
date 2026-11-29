import React, { useContext } from "react";
import { UserContext } from "../App";
import { useNavigate } from "react-router";

const NavBar = () => {
    const navigate = useNavigate();
    const {user}= useContext(UserContext);
    console.log("user..info",user?.name)
  return (
      <nav className="navbar navbar-expand-lg navbar-dark bg-primary">
        <a className="navbar-brand p-2" href="#">
          Hello {user?.name}
        </a>
        <button
          onClick={() => {
            navigate("/visit-again");
          }}
          className="btn btn-dark me-2"
        >
          Logout
        </button>
      </nav>
  );
};

export default NavBar;
