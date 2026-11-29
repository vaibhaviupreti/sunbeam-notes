// How to use any built in module
const fs = require('fs')

function writeInFile() {
    console.log('File Write started...')
    const data = 'JavaScript is single-threaded, but it has the unique ability to handle asynchronous tasks in a non-blocking manner.'
    fs.writeFileSync('file1.txt', data)
    console.log('File Write Finished...')
}

function readFromFileSync() {
    console.log('File reading started ...')
    const data = fs.readFileSync('file1.txt')
    console.log('File reading completed ...')
    console.log('data - ' + data)
}

function readFromFile() {
    console.log('File reading started ...')
    fs.readFile('file1.txt', (error, data) => {
        console.log('File reading completed ...')
        console.log('data - ' + data)
    })
}

// function getEmployees(fn) {
//     fn(data, null)
// }

// getEmployees((data, error) => {

// })

function doExtremeCalculation() {
    console.log('Calculation Started...')
    console.log('Result - ' + (123833443 * 6468346785))
    console.log('Calculation Finished...')
}

//writeInFile()
//readFromFileSync()
readFromFile()
doExtremeCalculation()

