const arr1 = [10, 20, 30, 40, 50]

console.log('using for-loop')
for (let i = 0; i < arr1.length; i++)
    console.log(arr1[i])

console.log('using for-of')
for (e of arr1)
    console.log(e)

console.log('using for-in')
for (i in arr1)
    console.log(arr1[i])

arr1.forEach((value, index, arr) => {
    console.log(value)
    console.log(index)
    console.log(arr)
})

arr1.forEach(e => console.log(e))
