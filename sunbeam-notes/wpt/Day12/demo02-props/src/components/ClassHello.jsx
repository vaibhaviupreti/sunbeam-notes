import React from 'react'

// to write class component create a new JS class
// inherited from built-in React.Component class
class ClassHello extends React.Component {
    // override render() method of React.Component class
    // to display (render) the component output
    render() {
        // return the ui to render
        return <h2>Hello Class Component!</h2>
    }
}

export default ClassHello
