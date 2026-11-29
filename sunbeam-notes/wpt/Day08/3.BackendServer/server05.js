const http = require('http')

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

const server = http.createServer((request, response) => {
    const url = request.url
    const method = request.method
    console.log('path - ' + url)
    console.log('method - ' + method)
    if (url == '/user') {
        if (method == 'GET') {
            response.setHeader('content-type', 'application/json')
            response.end(JSON.stringify(users))
        } else if (method == 'POST') {
            response.end('User inserted successfully')
        } else if (method == 'PUT') {
            response.end('User updated successfully')
        } else if (method == 'DELETE') {
            response.end('User deleted successfully')
        }
    }
    else if (url == '/product') {
        if (method == 'GET') {
            response.setHeader('content-type', 'application/json')
            response.end(JSON.stringify(products))
        } else if (method == 'POST') {
            response.end('product inserted successfully')
        } else if (method == 'PUT') {
            response.end('product updated successfully')
        } else if (method == 'DELETE') {
            response.end('product deleted successfully')
        }

    }
    else
        response.end('API does not exists')


})

server.listen(4000, 'localhost', () => {
    console.log('server started at port 4000')
})