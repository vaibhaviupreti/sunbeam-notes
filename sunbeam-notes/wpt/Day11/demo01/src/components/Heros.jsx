const heros = [
    {
        name: "James Bond",
        age: 65,
        address: "London",
        speciality: "Adventure Spy"
    },
    {
        name: "John Galt",
        age: 55,
        address: "USA",
        speciality: "Super Hero"
    }
]

/*
function Heros() {
    return <div>
        <div>Name: {heros[0].name}</div>
        <div>Age: {heros[0].age}</div>
        <div>Address: {heros[0].address}</div>
        <div>Speciality: {heros[0].speciality}</div>
        <hr/>
        <div>Name: {heros[1].name}</div>
        <div>Age: {heros[1].age}</div>
        <div>Address: {heros[1].address}</div>
        <div>Speciality: {heros[1].speciality}</div>
        <hr/>
    </div>
}
*/

function Heros() {
    return <div>
    {
        heros.map((h) => <div>
            <div>Name: {h.name}</div>
            <div>Age: {h.age}</div>
            <div>Address: {h.address}</div>
            <div>Speciality: {h.speciality}</div>
            <hr/>
        </div>)
    }
    </div>
}

export default Heros;