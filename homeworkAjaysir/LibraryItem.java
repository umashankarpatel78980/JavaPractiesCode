package homeworkAjaysir;

abstract public class LibraryItem {
    String title;
    String author;

    public LibraryItem(String title, String author) {
        this.title = title;
        this.author = author;
    }

    abstract public void checkout();

    abstract public void returnItem();

    public void displayInfo() {
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
    }

    public static void main(String[] args) {
        Book b = new Book(null, null, 0);
        b.checkout();
        b.returnItem();
        b.displayInfo();
        DVD d = new DVD(null, null, 0);
        d.checkout();
        d.returnItem();
        d.displayInfo();
    }
}

class Book extends LibraryItem {
    int pages;

    public Book(String title, String author, int pages) {
        super(title, author);
        this.pages = pages;
    }

    public void checkout() {
        System.out.println("Checking out book: " + title);
    };

    public void returnItem() {
        System.out.println("Returning book: " + title);
    };
}

class DVD extends LibraryItem {
    int duration;

    public DVD(String title, String author, int duration) {
        super(title, author);
        this.duration = duration;
    }

    public void checkout() {
        System.out.println("Checking out DVD: " + title);
    };

    public void returnItem() {
        System.out.println("Returning DVD: " + title);
    };
}
