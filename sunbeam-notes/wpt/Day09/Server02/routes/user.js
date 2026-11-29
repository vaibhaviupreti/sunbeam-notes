const express = require('express')
const pool = require('../utils/db')
const router = express.Router()

// Routes
router.get('/', (req, res) => {
    const sql = `SELECT * FROM users;`
    pool.query(sql, (error, data) => {
        res.send(data)
    })
})
router.post('/', (req, res) => {
    res.send('add users ')
})
router.put('/', (req, res) => {
    res.send('update users ')
})
router.delete('/', (req, res) => {
    res.send('delete users ')
})

module.exports = router