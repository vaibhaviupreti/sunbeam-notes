const express = require('express')
const router = express.Router()
const pool = require('../db/pool')
const response = require('../utils/handler')
const bcrypt = require('bcrypt')
const jwt = require('jsonwebtoken')
const saltRound = 10;
// router.use(express.json())

router.get('/',(req,res)=>{
    pool.query('select * from users',(error,data)=>{
       const result = response.createResult(error,data)
       res.send(result)
    })
})

router.post('/signup',(req,res)=>{
    console.log("req...",req.body)
    const {username,email,password,fname,lname} = req.body
    const sql="insert into users(username,email,password,fname,lname) values(?,?,?,?,?)";
    bcrypt.hash(password,saltRound)
    .then(hashPwd=>{
        pool.query(sql,[username,email,hashPwd,fname,lname],(error,data)=>{
            const result = response.createResult(error,data)
            res.send(result)
        })
    })
    .catch(e=>{console.log("error pwd",e)})
    
})

router.post('/signin',(req,res)=>{
    const {email,password} = req.body;
    console.log("req body",email," ",password)
    // const sql= `select * from users where email=${email}`
    const sql= `select * from users where email=?`
    pool.query(sql,[email],(error,data)=>{
        if(data?.length==0){
            res.send(response.createResult("Invalid email"))
        }else{
            console.log("data--",data);
            const userData_ = data[0];
            const hashedPwd = userData_.password
            bcrypt.compare(password,hashedPwd)
            .then(hashedPwd=>{
                if(hashedPwd){
                    const payload = {uid:uid}
                    const userInfo=[
                        {status:"success"},
                        {data:{
                            // uid: 10,
                            username: 'titan',
                            email: 'titan@gmail.com',
                            fname: 'titan',
                            lname: 'Singh'
                        }}
                    ]
                    res.send(response.createResult(null,userInfo))
                    // console.log("data is: ",data)
                }else{
                    console.log("passwd did not match")
                }
            })
            .catch(e=>res.send(response.createResult(error)))
        }
    })
})

router.put('/',(req,res)=>{
    console.log("req...",req.body);
    const {username,email,password,fname,lname,uid} = req.body;
    const sql="update users set username=?,email=?,password=?,fname=?,lname=? where uid=?";
    pool.query(sql,[username,email,password,fname,lname,uid],(error,data)=>{
        const result = response.createResult(error,data)
        res.send(result)
    })
})

// router.delete('/:uid',(req,res)=>{
//     console.log("req...",req.params.uid);
//     const uid= req.params.uid;
//     const sql="delete from users where uid=?";
//     pool.query(sql,[uid],(error,data)=>{
//         const result = response.createResult(error,data)
//         res.send(result)
//     })
// })

router.delete('/:uid', (req, res) => {
    const { uid } = req.params;
    console.log("Deleting user with uid:", uid);

    const sql = "DELETE FROM users WHERE uid=?";

    pool.query(sql, [uid], (error, data) => {
        const result = response.createResult(error, data, "User deleted successfully");
        res.send(result);
    });
});

// router.delete('/',(req,res)=>{
//     console.log("req...",req.body);
//     const {uid} = req.body;
//     const sql="delete from users where uid=?";
//     pool.query(sql,[uid],(error,data)=>{
//         const result = response.createResult(error,data)
//         res.send(result)
//     })
// })

module.exports = router