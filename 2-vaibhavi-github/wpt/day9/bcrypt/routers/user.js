const express = require('express')
const route =  express.Router()
const response = require('../utils/response')
const pool = require('../utils/pool')

route.get('/',(req,res)=>{
    sql = `select * from users`
    pool.query(sql,(error,data)=>{
        res.send(response.createResponse(error,data))
    })
})

route.get('/',(req,res)=>{
    sql = `select * from users`
    pool.query(sql,(error,data)=>{
        res.send(response.createResponse(error,data))
    })
})


module.exports= route