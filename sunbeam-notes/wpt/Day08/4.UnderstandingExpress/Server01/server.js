const express = require('express')

// create the object of the express server
const app = express()

// Route
app.get('/', (request, response) => {
    console.log(request)
    response.send('Hello from expess server')
})

// start the server on the port
app.listen(4000, 'localhost', () => {
    console.log('server started at port 4000')
})