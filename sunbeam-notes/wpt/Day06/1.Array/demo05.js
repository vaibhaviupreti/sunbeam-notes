const arr1 = [11, 22, 33, 44, 55, 66]

// filter
const evenarr = arr1.filter(e => e % 2 == 0)
console.log(evenarr)

const oddarr = arr1.filter(e => e % 2 != 0)
console.log(oddarr)


// map
const squarearr = arr1.map(e => e * e)
console.log(squarearr)

// square of even numbers
const evensquare = arr1.filter(e => e % 2 == 0).map(e => e * e)
console.log(evensquare)
