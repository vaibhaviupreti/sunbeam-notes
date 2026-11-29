const express = require('express')
const userRouter = require('./routes/user')
const courseRouter = require('./routes/courses')
const jwt = require('jsonwebtoken')
const result = require('./utils/result')
const config = require('./utils/config')

const app = express()

//Middlewares
app.use(express.json())
app.use((req, res, next) => {
    // This middleware will be executed for every incoming request
    // Write the authorization code for user inside this middle ware
    const url = req.url
    if (url == '/user/signin' || url == '/user/signup')
        next()
    else {
        const bearertoken = req.headers.authorization
        if (bearertoken) {
            const token = bearertoken.split(' ')[1]
            try {
                const payload = jwt.verify(token, config.secret)
                // maipulating the request headers to add the uid so that
                // it is available for the next routes directly from the request
                req.headers.uid = payload.uid
                next()
            } catch (ex) {
                res.send(result.createResult('Token is Invalid'))
            }

        }
        else
            res.send(result.createResult('Token in missing'))
    }
})
app.use('/user', userRouter)
app.use('/course', courseRouter)

app.listen(4000, 'localhost', () => {
    console.log('Server started at port 4000')
})