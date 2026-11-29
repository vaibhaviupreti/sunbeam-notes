// node server
const http = require('http');

const users = [{
    uid:1,
    username: 'anil',
    designation:'developer'
}]

const server = http.createServer((req,res)=>{
    res.setHeader('content-type','application/json')
    // res.writeHead('300','redirecting')
    res.end(JSON.stringify(users))
})

const host = "localhost"

server.listen(3001,host,()=>{
    console.log("listening on port 3001")
})