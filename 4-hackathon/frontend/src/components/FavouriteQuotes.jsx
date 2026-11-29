import QuoteCard from "./QuoteCard";

const FavouriteQuotes = ({ quotes }) => {
  const favouriteQuotes = quotes?.filter((quote) => quote.isLiked === true);
  return (
    <div>
      {favouriteQuotes?.map((data) => (
        <QuoteCard key={data.id} quote={data} />
      ))}

      {favouriteQuotes?.length === 0 && <p>You have no favorite quotes yet.</p>}
    </div>
  );
};

export default FavouriteQuotes;
