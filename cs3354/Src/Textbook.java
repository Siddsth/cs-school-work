package Src;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class Textbook {
    private String title;
    private String author;
    private String edition;
    private String isbn;

    // Shared bookmark list
    private static List<Textbook> bookmarkedBooks = new ArrayList<>();

    // Constructor
    public Textbook(String title, String author, String edition, String isbn) {
        this.title = title;
        this.author = author;
        this.edition = edition;
        this.isbn = isbn;
    }

    // Getters and Setters
    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public String getEdition() {
        return edition;
    }

    public void setEdition(String edition) {
        this.edition = edition;
    }

    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    /**
     * Method 1: getBookDetails()
     * Returns a formatted summary of textbook information
     * REQUIREMENT: Must include title, author, edition, and ISBN
     */
    public String getBookDetails() {
        return "Title: " + title + ", Author: " + author + ", Edition: " + edition + ", ISBN: " + isbn;
    }

    /**
     * Validates that all required fields are present and non-empty
     * @return true if all fields are valid, false otherwise
     */
    public boolean isValidBook() {
        return title != null && !title.isEmpty() &&
               author != null && !author.isEmpty() &&
               edition != null && !edition.isEmpty() &&
               isbn != null && !isbn.isEmpty();
    }

    /**
     * Method 2: addBookmark()
     * Allows users to save a textbook for future reference
     */
    public void addBookmark() {
        if (this.isValidBook()) {
            bookmarkedBooks.add(this);
            System.out.println("Bookmarked: " + title);
        } else {
            System.out.println("Error: Cannot bookmark. Book information is incomplete.");
        }
    }

    public static List<Textbook> getBookmarkedBooks() {
        return bookmarkedBooks;
    }

    public static void clearBookmarks() {
        bookmarkedBooks.clear();
    }

    /**
     * Method 3: comparePrices()
     * Sorts vendor listings by price from lowest to highest
     * Filters out invalid prices (negative) and unavailable listings
     * @param listings List of vendor listings to compare
     * @return Sorted list of valid, available listings
     */
    public static List<Listing> comparePrices(List<Listing> listings) {
        if (listings == null || listings.isEmpty()) {
            return new ArrayList<>();
        }
        
        return listings.stream()
                .filter(listing -> listing != null)
                .filter(listing -> listing.isAvailable())
                .filter(listing -> listing.getPrice() >= 0)
                .sorted(Comparator.comparingDouble(Listing::getPrice))
                .collect(Collectors.toList());
    }

    // Inner class for vendor listings
    public static class Listing {
        private String vendorName;
        private double price;
        private boolean available;

        public Listing(String vendorName, double price, boolean available) {
            this.vendorName = vendorName;
            this.price = price;
            this.available = available;
        }

        public String getVendorName() {
            return vendorName;
        }

        public void setVendorName(String vendorName) {
            this.vendorName = vendorName;
        }

        public double getPrice() {
            return price;
        }

        public void setPrice(double price) {
            this.price = price;
        }

        public boolean isAvailable() {
            return available;
        }

        public void setAvailable(boolean available) {
            this.available = available;
        }
    }
}