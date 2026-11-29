import ClassHello from "./components/ClassHello"
import FunctionalHello from "./components/FunctionalHello"
import Product from "./components/Product"
import Product2 from "./components/Product2"
import GenericButton, { DangerButton, PrimaryButton, SecondaryButton } from './components/Buttons';

function App() {
  return (
    <>
      {/* <FunctionalHello/>
      <ClassHello/>
      <hr/>
      <h3>Hello React!</h3>
      <Product name={"iPhone 17"} company={"Apple"} price={125000.0}/>
      <Product name={"Inspiron Laptop"} company={"Dell"} price={112000.0}/>
      <Product/>
      <hr/> */}
      {/* <Product2 name={"Galaxy Ultra"} company={"Samsung"} price={95000.0}>
        <div>CPU: 2.4 GHz</div>
        <div>RAM: 8 GB</div>
      </Product2> 
      <Product2 name={"Fogg New"} company={"Fogg"} price={250.0}>
        <div>Fragrance: Rose</div>
      </Product2> 
      <hr/> */}
      {/* <GenericButton text="Click Me!" color="violet"/>
      <PrimaryButton text="First"/>
      <SecondaryButton text="Second"/>
      <DangerButton text="Third"/>
      <hr/>
      */}
      <Product2 name={"iPhone 17"} company={"Apple"} price={125000.0}>
        <PrimaryButton text="Add To Cart"/>
        <SecondaryButton text="Add To Wishlist"/>
        <DangerButton text="Not Interested"/>
        <GenericButton text="Buy Now" color="Green"/>
      </Product2>
    </>
  )
}

export default App
