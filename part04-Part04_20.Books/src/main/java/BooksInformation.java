public class BooksInformation {
    private String title;
    private int numOfPages;
    private int pubYear;

    public BooksInformation(String title, int numOfPages, int pubYear) {
        this.numOfPages = numOfPages;
        this.title = title;
        this.pubYear = pubYear;
    }

    public int getNumofPages() {
        return numOfPages;
    }

    public String getTitle() {
        return title;
    }

    public int getPubYear() {
        return pubYear;
    }

    @Override
    public String toString() {
        return this.title + ", " + this.numOfPages + " pages, " + this.pubYear;
    }
}
