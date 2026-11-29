const express = require('express')
const cors = require('cors')

const userRouter = require('./routes/users')
const foodRouter = require('./routes/foods')
const orderRouter = require('./routes/orders')

const errorHandler = require('./utils/errhandler')

const app = express()

// Middlewares
app.use(cors())
app.use('/images', express.static('images'))
app.use(express.json())

// Testing
app.get('/', (req, res) => {
    res.send('Hello World!')
})

// Routes
app.use('/users', userRouter)
app.use('/foods', foodRouter)
app.use('/orders', orderRouter)

// Error handling middleware must be last
app.use(errorHandler)

app.listen(4000, 'localhost', () => {
  console.log('Server started at port 4000')
})
