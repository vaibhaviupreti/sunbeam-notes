const cdaccourses = ['PG-DAC', 'PG-DMC', 'PG-DBDA', 'PG-DESD', 'PG-DITISS']

const modularcourses = ['Precat', 'Java', 'Python', 'DSA']

console.log(cdaccourses)
console.log(modularcourses)

// Spread operator
const sunbeamcourses = [...cdaccourses, ...modularcourses]
console.log(sunbeamcourses)