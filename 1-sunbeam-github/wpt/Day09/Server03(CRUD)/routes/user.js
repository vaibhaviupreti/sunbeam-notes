const express = require('express')
const pool = require('../utils/db')
const result = require('../utils/result')

const router = express.Router()

router.get('/', (req, res) => {
    const sql = `SELECT * FROM users`
    pool.query(sql, (error, data) => {
        res.send(result.createResult(error, data))
    })
})

router.post('/', (req, res) => {
    const sql = `INSERT INTO users(name,email,password,mobile) VALUES(?,?,?,?)`
    //console.log(req.body)
    // const user = req.body
    // pool.query(sql, [user.name, user.email, user.password, user.mobile], (error, data) => { })

    // Object destructuring
    const { name, email, password, mobile } = req.body
    pool.query(sql, [name, email, password, mobile], (error, data) => {
        res.send(result.createResult(error, data))
    })
})

router.put('/', (req, res) => {
    const sql = `UPDATE users SET mobile = ? WHERE uid = ?`
    const { uid, mobile } = req.body
    pool.query(sql, [mobile, uid], (error, data) => {
        res.send(result.createResult(error, data))
    })
})

router.delete('/:id', (req, res) => {
    const sql = `DELETE FROM users WHERE uid = ?`
    const uid = req.params.id
    pool.query(sql, [uid], (error, data) => {
        res.send(result.createResult(error, data))
    })
})
module.exports = router