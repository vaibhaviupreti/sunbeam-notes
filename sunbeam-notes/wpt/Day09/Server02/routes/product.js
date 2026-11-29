const express = require('express')
const pool = require('../utils/db')
const router = express.Router()


router.get('/', (req, res) => {
    res.send('All products')
})
router.post('/', (req, res) => {
    res.send('add product ')
})
router.put('/', (req, res) => {
    res.send('update product ')
})
router.delete('/', (req, res) => {
    res.send('delete product ')
})


module.exports = router