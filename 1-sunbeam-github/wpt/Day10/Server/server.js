const express = require('express')
const cors = require('cors')
const authUser = require('./utils/auth')
const userRouter = require('./routes/user')
const courseRouter = require('./routes/courses')

const app = express()

//Middlewares
app.use(cors())
app.use('/image', express.static('images'))
app.use(express.json())
app.use(authUser)
app.use('/user', userRouter)
app.use('/course', courseRouter)

app.listen(4000, 'localhost', () => {
    console.log('Server started at port 4000')
})