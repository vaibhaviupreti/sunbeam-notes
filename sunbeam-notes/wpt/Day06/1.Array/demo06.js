const arr = [
    {
        pid: 1,
        name: 'Pen',
        price: 20
    },
    {
        pid: 2,
        name: 'Pencil',
        price: 5
    },
    {
        pid: 3,
        name: 'Book',
        price: 50
    }
]

arr.push({
    pid: 4,
    name: 'Eraser',
    price: 10
})

for (p of arr)
    console.log(p)

const expensiveProducts = arr.filter(p => p.price >= 20)
console.log(expensiveProducts)