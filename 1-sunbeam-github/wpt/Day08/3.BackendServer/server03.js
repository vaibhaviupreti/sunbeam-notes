const http = require('http')

const server = http.createServer((request, response) => {
    const url = request.url
    const method = request.method
    console.log('path - ' + url)
    console.log('method - ' + method)
    if (url == '/user' && method == 'GET') {
        response.end('all users data')
    } else if (url == '/user' && method == 'POST') {
        response.end('User inserted successfully')
    } else if (url == '/user' && method == 'PUT') {
        response.end('User updated successfully')
    } else if (url == '/user' && method == 'DELETE') {
        response.end('User deleted successfully')
    }
    else if (url == '/product' && method == 'GET') {
        response.end('all products data')
    } else if (url == '/product' && method == 'POST') {
        response.end('product inserted successfully')
    } else if (url == '/product' && method == 'PUT') {
        response.end('product updated successfully')
    } else if (url == '/product' && method == 'DELETE') {
        response.end('product deleted successfully')
    }
    else
        response.end('API does not exists')
})

server.listen(4000, 'localhost', () => {
    console.log('server started at port 4000')
})