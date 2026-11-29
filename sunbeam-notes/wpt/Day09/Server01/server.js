const express = require('express')
const mysql = require('mysql2')

const app = express()

const pool = mysql.createPool({
    host: 'localhost',
    user: 'root',
    password: 'root',
    database: 'kdac_db',
})
//Route -> path=/user, method=GET
app.get('/user', (req, res) => {
    const sql = `SELECT * FROM users`
    pool.query(sql, (error, data) => {
        res.setHeader('Access-Control-Allow-Origin', '*')
        if (data) {
            res.send({ status: 'success', data })
        }
        else {
            res.send({ status: 'error', error })
        }
        // console.log(data)
        // console.log(error)
    })
    //res.send('All Users')
})

app.post('/user', (req, res) => {
    res.send('User Added')
})

app.get('/product', (req, res) => {
    res.send('All Products')
    // To-Do
})

app.post('/product', (req, res) => {
    res.send('Product Added')

})


app.listen(4000, 'localhost', () => {
    console.log('server started at port 4000')
})