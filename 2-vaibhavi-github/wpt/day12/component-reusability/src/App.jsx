import "./App.css";
import Products from "./components/Products";

function App() {
  return (
    <div style={{ textAlign: "left", fontSize: 18 }}>
      <h5>{`Composition : App component ---- Products component`}</h5>
      <div>
        {/* example of component */}
        <Products height="20px"/>
      </div>
      <h5>{`Containment : Products component ---- props.children to render <div> passed from App.jsx`}</h5>
      <div>
        {/* example of conatinment */}
        <Products>
          <div>Product Category: <b>Soap</b></div>
        </Products>
        <Products>
          <div>Product Category: <b>Stationery</b></div>
        </Products>
      </div>
      <h5>{`Specialization : GenericButton ---- PrimaryButton, SecondaryButton, ...`}</h5>
      <div>
        <i><u>I have included this in another app, state-and-props</u></i>
      </div>
    </div>
  );
}

export default App;
