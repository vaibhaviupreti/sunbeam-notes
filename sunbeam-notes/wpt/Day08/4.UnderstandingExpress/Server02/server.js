const express = require('express')


const users = [
    {
        uid: 1,
        name: "user-1",
        age: 20
    }, {
        uid: 2,
        name: "user-2",
        age: 30
    }, {
        uid: 3,
        name: "user-3",
        age: 40
    }, {
        uid: 4,
        name: "user-4",
        age: 50
    }, {
        uid: 5,
        name: "user-5",
        age: 60
    }
]

const products = [
    {
        pid: 1,
        name: "product-1",
        age: 200
    }, {
        pid: 2,
        name: "product-2",
        age: 300
    }, {
        pid: 3,
        name: "product-3",
        age: 400
    }, {
        pid: 4,
        name: "product-4",
        age: 500
    }, {
        pid: 5,
        name: "product-5",
        age: 600
    }
]


const app = express()

app.get('/user', (req, res) => {
    res.send(users)
})

app.post('/user', (req, res) => {
    res.send('User Added successfully')
})

app.put('/user', (req, res) => {
    res.send('User Updated successfully')
})

app.delete('/user', (req, res) => {
    res.send('User Deleted successfully')
})

app.get('/product', (req, res) => {
    res.send(products)
})

app.post('/product', (req, res) => {
    res.send('Product Added successfully')
})

app.put('/product', (req, res) => {
    res.send('Product Updated successfully')
})

app.delete('/product', (req, res) => {
    res.send('Product Deleted successfully')
})
app.listen(4000, 'localhost', () => {
    console.log('server started on port 4000')
})