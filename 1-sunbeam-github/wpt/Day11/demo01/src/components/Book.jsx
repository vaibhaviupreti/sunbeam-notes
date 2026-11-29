
/*
function Book(props) {
    return <div style={{
        border: "1px solid black",
        padding: "4px",
        margin: "5px",
        display: "inline-block",
        backgroundColor: "beige"
    }}>
        <div>Title: {props.title}</div>
        <div>Author: {props.author}</div>
        <div>Category: {props.category}</div>
        <div>Price: Rs. {props.price}/-</div>
    </div>
}
*/

/*
function Book(props) {
    // JS object destructuring
    const {srno, title, author, category, price} = props
    return <div style={{
        border: "1px solid black",
        padding: "4px",
        margin: "5px",
        display: "inline-block",
        backgroundColor: "beige"
    }}>
        <div>Title: {title}</div>
        <div>Author: {author}</div>
        <div>Category: {category}</div>
        <div>Price: Rs. {price}/-</div>
    </div>
}
*/

function Book({srno, title, author, category, price}) {
    return <div style={{
        border: "1px solid black",
        padding: "4px",
        margin: "5px",
        display: "inline-block",
        backgroundColor: "beige",
        boxShadow: '2px 2px 5px gray'
    }}>
        <div>Title: {title}</div>
        <div>Author: {author}</div>
        <div>Category: {category}</div>
        <div>Price: Rs. {price}/-</div>
    </div>
}

export default Book
