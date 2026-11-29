const express = require('express')
const app = express()

const productsRouter = require('./routes/product') //import

app.use(express.json())
app.use('/product',productsRouter) 

app.listen(4500,'localhost',()=>console.log("listening at port 4500"))
