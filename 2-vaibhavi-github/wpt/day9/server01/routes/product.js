const express = require ('express')
const router = express.Router()
const pool = require('../utils/pool')
const result = require('../utils/result')

// get all products
router.get('/',(req,res)=>{
    const sql = `SELECT * FROM products`
    pool.query(sql,(error,data)=>{
        res.send(result.createResult(error,data))
    })
})

//insert products
router.post('/',(req,res)=>{
    const sql = `INSERT INTO products(pname,description,price) VALUES(?,?,?)`
    console.log("add product: ",req.body)
    const {pname,description,price} = req.body
    pool.query(sql,[pname,description,price],(error,data)=>{
        res.send(result.createResult(error,data))
    })
})

router.delete('/:pid',(req,res)=>{
    const sql = `delete from products where pid = ? `
    const {pid}= req.params
    pool.query(sql,[pid],(error,data)=>{
        res.send(result.createResult(error,data))
    })
})

router.put('/', (req, res) => {
    const sql = `UPDATE products SET pname = ?, description = ?, price = ? WHERE pid = ?`;
    const { pname, description, price, pid } = req.body;

    if (!pid) {
        return res.status(400).send(result.createResult('Product ID is required', null));
    }

    pool.query(sql, [pname, description, price, pid], (error, data) => {
        res.send(result.createResult(error, data));
    });
});

module.exports = router