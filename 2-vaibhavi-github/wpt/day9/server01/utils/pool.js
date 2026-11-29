const mysql = require('mysql2')

const pool = mysql.createPool({
    database: 'dummy_amazon',
    user: 'root',
    password: '1234',
    port: 3306,
    max: 100,
})

module.exports=pool