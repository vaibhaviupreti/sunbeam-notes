const express = require('express') 
const router = express.Router()
const pool = require('../utils/pool')
const result = require('../utils/result')

// get user
router.get('/',(req,res)=>{
    const sql="select * from users"
    pool.query(sql,(error,data)=>{
        const response = result.createResult(error,data)
        res.send(response)
    })
})

// post user
router.post('/',(req,res)=>{
    const sql="INSERT INTO users (username, email, password, fname, lname) VALUES (?, ?, ?, ?, ?)"
    console.log(req)
    // const {  
    // username,
    // email,
    // password,
    // fname,
    // lname} = req.body
    // const  uid=2
    // const username="neeta_singh"
    // const email="neeta@gmail.com"
    // const password="12000"
    // const fname="neeta"
    // const lname="singh"
    // pool.query(sql,[username, email, password, fname, lname], (error,data)=>{
    //     const response = result.createResult(error,data)
    //     res.send(response)
    // })
})

module.exports = router
