// Default Argument Functions
function f1(n1 = 0, n2 = 0) {
    console.log(`n1 - ${n1}, n2 - ${n2}`)
}

f1(10, 20)
f1(10)
f1()