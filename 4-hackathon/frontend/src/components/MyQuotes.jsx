import React, { useEffect, useState } from "react";
import QuoteCard from "./QuoteCard";
import { toast } from "react-toastify";
import { getAllQuotes } from "../services/quotes";

const MyQuotes = () => {
  const [quotes, setQuotes] = useState();

  useEffect(() => {
    async function fetchQuotesData() {
      try {
        const data = await getAllQuotes();
        setQuotes(data);
      } catch (err) {
        toast.error(err.message);
      }
    }
    fetchQuotesData();
  }, []);

  const userInfo = JSON.parse(sessionStorage.getItem("user"));
  console.log("userInfo id....", userInfo.id);
  console.log("userInfo quotes id....", quotes);

  const myQuotes = quotes?.filter(
    (quote) => String(quote?.userId) === String(userInfo?.id)
  );
  console.log("my quotes...", myQuotes);

  return (
    <div>
      {myQuotes?.map((data) => (
        <div key={data.id}>
          <QuoteCard quote={data} />
          <div>id: {data.id}</div>
        </div>
      ))}

      {myQuotes?.length === 0 && <p>You have no quotes yet.</p>}
    </div>
  );
};

export default MyQuotes;
