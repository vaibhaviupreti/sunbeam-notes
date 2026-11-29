console.log("Program started")

function f1() {
    console.log('f1 started')
    Promise.resolve().then(() => {
        console.log('f1 in progress') // task
    })
    console.log('f1 finished')
}

function f2() {
    console.log('f2 started')
    setTimeout(() => {
        console.log('f2 in progress')
    }, 0)
    console.log('f2 finished')
}

function f3() {
    console.log('f3 started')
    Promise.resolve().then(() => {
        console.log('f3 in progress')
    })
    console.log('f3 finished')
}

f2()
f1()
f3()
console.log("Program finished")

