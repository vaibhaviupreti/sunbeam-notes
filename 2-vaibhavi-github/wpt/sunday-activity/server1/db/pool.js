const mysql = require('mysql2')
const pool = mysql.createPool({
    user:'root',
    database:'dummy_amazon',
    password:'1234',
    host:'localhost',
    port:3306
})

module.exports = pool