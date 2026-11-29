const express = require('express')
const app = express()

app.get('/users',(req,res)=>{
    // console.log("hello dd")
    if(req){
        res.status(200).json({"message":"success"})
    }else{
        console.log("error")
    }
})

app.listen(3000,()=>{
    console.log("listening..!")
})
