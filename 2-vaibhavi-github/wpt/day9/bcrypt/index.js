const express = require('express')
const app = express()

const userRoutes = require('./routers/user')
app.use('/user',userRoutes)

app.listen(4000,"localhost",(req,res)=>{
    console.log("listening at port 4000")
})