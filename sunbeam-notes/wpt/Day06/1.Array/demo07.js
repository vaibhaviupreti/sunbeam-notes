function add() {
    console.log('Addition')
}

function sub() {
    console.log('Substraction')
}

const arithmeticarr = [add, sub, () => console.log('Multiplication')]
arithmeticarr.push(() => console.log('division'))
console.log(arithmeticarr)

for (f of arithmeticarr) {
    console.log(f)
    f()
}

arithmeticarr[0]()