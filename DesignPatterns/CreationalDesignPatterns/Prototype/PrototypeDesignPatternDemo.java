// Demonstration of Prototype Design Pattern using a real-world example: Cloning a Article

// Prototype interface
interface Prototype<T> {
    T clone();
}

// Concrete Prototype
class Article implements Prototype<Article> {
    private String title;
    private String author;

    public Article(String title, String author) {
        this.title = title;
        this.author = author;
    }

    // Copy constructor for cloning
    public Article(Article article) {
        this.title = article.title;
        this.author = article.author;
    }

    @Override
    public Article clone() {
        return new Article(this);
    }

    @Override
    public String toString() {
        return "Article [title=" + title + ", author=" + author + "]";
    }
}

public class PrototypeDesignPatternDemo {
    public static void main(String[] args) {
        Article original = new Article("Design Patterns", "GoF");
        Article copy = original.clone();

        System.out.println("Original: " + original);
        System.out.println("Copy: " + copy);
    }
}