// senior developer

// dummay data later will be fetched from db
const emps = [
    { id: 1, name: "Anil", salary: 10000, deptno: 10 },
    { id: 2, name: "Mukesh", salary: 20000, deptno: 10 },
    { id: 3, name: "Ramesh", salary: 30000, deptno: 20 },
    { id: 4, name: "Suresh", salary: 40000, deptno: 30 },
]

const depts = [
    { deptno: 10, dname: 'Accounting', location: "Karad" },
    { deptno: 20, dname: 'Development', location: "Pune" },
    { deptno: 30, dname: 'Operations', location: "Mumbai" }
]

// higher order function
function getEmployees() {
    const promise = new Promise((resolve, reject) => {
        // XHR code to get all emps from db
        if (emps) {
            resolve(emps)
        }
        else {
            reject({ error: 'Something went wrong while getting the emps' })
        }
    })
    return promise
}

function getDepartments() {
    const promise = new Promise((resolve, reject) => {
        // XHR code to get all depts from db
        if (depts) {
            resolve(depts)
        }
        else {
            reject({ error: 'Something went wrong while getting the depts' })
        }
    })
    return promise

}