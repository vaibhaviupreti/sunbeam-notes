const p1 = {
    name: 'Anil',
    age: 35,
    city: 'mumbai',
    pincode: '111111'
}

// const p2 = p1
const p2 = { ...p1 }
p2.name = 'Mukesh'

console.log(p1)
console.log(p2)