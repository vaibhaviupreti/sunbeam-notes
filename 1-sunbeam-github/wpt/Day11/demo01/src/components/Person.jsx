
const person = {
    name: "Nilesh Ghule",
    age: 42,
    address: "Katraj, Pune"
}

function Person() {
    // JSX fragment <> </>
    // to group multiple tags without explicit HTML tag like <div/>
    return <>
        <h3>Person Info</h3>
        <div>Name: {person.name}</div>
        <div>Age: {person.age}</div>
        <div>Address: {person.address}</div>
    </>
}

export default Person
