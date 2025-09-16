public class Novell {
    // Properti
    private String ISBN;
    private String author;
    private String title;
    private String genre;
    private double price;

    // Constructor
    public Novell(String ISBN, String author, String title, String genre, double price) {
        this.ISBN = ISBN;
        this.author = author;
        this.title = title;
        this.genre = genre;
        this.price = price;
    }

    // Getter dan Setter
    public String getISBN() {
        return ISBN;
    }

    public void setISBN(String ISBN) {
        this.ISBN = ISBN;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getGenre() {
        return genre;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    // Method untuk menampilkan informasi novel
    public void displayInfo() {
        System.out.println("ISBN: " + ISBN);
        System.out.println("Judul: " + title);
        System.out.println("Penulis: " + author);
        System.out.println("Genre: " + genre);
        System.out.println("Harga: Rp" + price);
        System.out.println("------------------------");
    }
}
