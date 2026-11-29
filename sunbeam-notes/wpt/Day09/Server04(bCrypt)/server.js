const express = require('express')
const userRouter = require('./routes/user')
const app = express()

// will convert the request data into the json object
app.use(express.json())
app.use('/user', userRouter)

app.listen(4000, 'localhost', () => {
    console.log('server started at port 4000')
})