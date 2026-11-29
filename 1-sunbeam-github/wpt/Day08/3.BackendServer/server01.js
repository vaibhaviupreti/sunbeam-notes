const http = require('http')

// Creating a new backend server
const server = http.createServer((request, response) => {
    console.log('method : ' + request.method)
    console.log('path : ' + request.url)
    if (request.url == '/user' && request.method == "GET") {
        response.end('All users fetched successfully')
    }
    else {
        response.end('The requested url does not exists')
    }
})

// start the server on a port
server.listen(4000, 'localhost', () => {
    console.log('server started at port 4000')
})