const express = require('express')
const multer = require('multer')
const fs = require('fs')

const pool = require('../utils/db')
const result = require('../utils/result')

const router = express.Router()
const upload = multer({ dest: 'images/' })

router.get('/', (req, res) => {
    const sql = `SELECT * FROM courses`
    pool.query(sql, (error, data) => {
        res.send(result.createResult(error, data))
    })
})

router.post('/', upload.single('courseImage'), (req, res) => {
    const sql = `INSERT INTO courses(name,description,fees,image) VALUES(?,?,?,?)`
    const { name, description, fees } = req.body
    fs.rename(req.file.path, req.file.destination + req.file.originalname, () => { })
    pool.query(sql, [name, description, fees, req.file.originalname], (error, data) => {
        res.send(result.createResult(error, data))
    })
})



module.exports = router