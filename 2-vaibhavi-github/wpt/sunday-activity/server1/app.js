const express = require ('express')
const app = express()

app.use(express.json())

const userRouter = require('./routes/user')

app.use('/users',userRouter);

app.get('/',(req,res)=>{
    res.send("hello from server");
})

app.listen(4000,'localhost',()=>{console.log("listening at 4000")})