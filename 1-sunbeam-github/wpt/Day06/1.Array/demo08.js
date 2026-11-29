function f1() {
    console.log(arguments)
    for (e of arguments)
        console.log(e)
}

f1()
f1(10)
f1(10, 20)
f1(10, 20, 30)

console.log('Function f2 using rest operator -> ')

// Rest Operator
function f2(...arr) {
    arr.forEach(e => console.log(e))
}

f2()
f2(40)
f2(40, 50)
f2(40, 50, 60)

