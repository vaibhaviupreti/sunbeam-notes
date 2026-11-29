const express = require("express")
const app = express();

const userRoutes = require('./routes/user')
// const productRoutes = require('./routes/product')
app.use('/user',userRoutes)

app.use(express.json());
// app.use('/products',productRoutes)

const portno = 4001
app.listen(portno, "localhost", () => {
  console.log("Listening at port "+portno);
});
