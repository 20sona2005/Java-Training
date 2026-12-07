class Movie
{
    int movieId;
    String movieName;
    String category;
    double ticketPrice;

    Movie(int movieId, String movieName, String category, double ticketPrice)
    {
        this.movieId = movieId;
        this.movieName = movieName;
        this.category = category;
        this.ticketPrice = ticketPrice;
    }

    @Override
    public String toString()
    {
        return "Movie ID: " + movieId +
               "\nMovie Name: " + movieName +
               "\nCategory: " + category +
               "\nTicket Price: " + ticketPrice;
    }

    @Override
    public boolean equals(Object obj)
    {
        if(this == obj)
            return true;

        if(!(obj instanceof Movie))
            return false;

        Movie m = (Movie) obj;

        return this.movieId == m.movieId &&
               this.movieName.equals(m.movieName) &&
               this.category.equals(m.category) &&
               this.ticketPrice == m.ticketPrice;
    }

    @Override
    public int hashCode()
    {
        return java.util.Objects.hash(movieId, movieName, category, ticketPrice);
    }
}