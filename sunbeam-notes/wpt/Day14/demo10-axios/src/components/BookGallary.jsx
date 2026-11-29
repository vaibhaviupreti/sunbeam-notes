import { useState } from "react";
import Book from "./Book";
import { useEffect } from "react";
import axios from 'axios';

const BookGallary = () => {
    const [books, setBooks] = useState([])
    // when component loaded for first time, get data from backend and store in state
    useEffect(() => {
        async function fetchData() {
            const url = "https://nilesh-g.github.io/learn-web/data/novels.json"
            const response = await axios.get(url)
            console.log(response)
            // set the response body (books array) in component state.
            if(response.status === 200)
                setBooks(response.data)
        }
        fetchData()
    }, [])
    return <>
        {
            books.map(b => <Book key={b.srno}
                srno={b.srno}
                title={b.title}
                author={b.author}
                category={b.category}
                price={b.price}
            />)
        }
    </>
}

export default BookGallary
