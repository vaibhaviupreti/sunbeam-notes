const http = require('http')

const server = http.createServer((request, response) => {
    const url = request.url
    const method = request.method
    console.log('path - ' + url)
    console.log('method - ' + method)
    // response.setHeader('content-type', 'text/plain')
    // response.setHeader('content-type', 'text/html')
    // response.end('<h1>Hello</h1>')
    // response.setHeader('content-type', 'application/json')
    // response.end('{name:"Anil",age:35,mobile:"9876543210"}')

    // response.writeHead(200, "OK")
    response.writeHead(300, "Redirecting")
    response.end('Hello')
})

server.listen(4500, 'localhost', () => {
    console.log('server started at port 4500')
})