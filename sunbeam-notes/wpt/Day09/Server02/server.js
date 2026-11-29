const express = require('express')
const userRouter = require('./routes/user')
const productRouter = require('./routes/product')
const app = express()

// Middleware
app.use((req, res, next) => {
    console.log('inside Middleware')
    res.setHeader('Access-Control-Allow-Origin', '*')
    next()
})
app.use('/user', userRouter)
app.use('/product', productRouter)


app.listen(4000, 'localhost', () => {
    console.log('server started at port 4000')
})