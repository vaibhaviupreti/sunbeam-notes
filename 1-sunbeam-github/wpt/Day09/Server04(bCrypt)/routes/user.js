const express = require('express')
const bcrypt = require('bcrypt')
const pool = require('../utils/db')
const result = require('../utils/result')

const router = express.Router()
const saltRound = 10

router.get('/', (req, res) => {
    const sql = `SELECT * FROM users`
    pool.query(sql, (error, data) => {
        res.send(result.createResult(error, data))
    })
})

router.post('/signup', (req, res) => {
    const sql = `INSERT INTO users(name,email,password,mobile) VALUES (?,?,?,?)`
    const { uid, name, email, password, mobile } = req.body
    bcrypt.hash(password, saltRound)
        .then(hashPassword => {
            pool.query(sql, [name, email, hashPassword, mobile], (error, data) => {
                res.send(result.createResult(error, data))
            })
        })
        .catch(error => res.send(result.createResult(error, null)))

})

router.post('/signin', (req, res) => {
    const { email, password } = req.body
    const sql = `SELECT * FROM users WHERE email = ? `
    pool.query(sql, [email], (error, data) => {
        if (data.length == 0)
            res.send(result.createResult('Invalid Email'))
        else {
            const hashPassword = data[0].password
            bcrypt.compare(password, hashPassword)
                .then(passwordMatched => {
                    if (passwordMatched) {
                        const user = {
                            uid: data[0].uid,
                            name: data[0].name,
                            mobile: data[0].mobile
                        }
                        res.send(result.createResult(null, user))
                    }
                    else
                        res.send(result.createResult('Password does not match'))
                })
                .catch(error => res.send(result.createResult(error)))
        }
    })

})


module.exports = router