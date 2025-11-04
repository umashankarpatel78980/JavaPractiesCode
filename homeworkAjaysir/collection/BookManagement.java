package homeworkAjaysir.collection;

import java.util.*;

public class BookManagement {
    String title;
    String author;
    String ISBN;
    double price;

    public BookManagement(String title,String author,String ISBN,double price){
        this.title=title;
        this.author=author;
        this.ISBN=ISBN;
        this.price=price;
    }

    public void setTitle(String title){
        this.title=title;
    }
    public void setAuthor(String author){
        this.author=author;
    }
    public void setISBN(String ISBN){
        this.ISBN=ISBN;
    }
    public void setPrice(double price){
        this.price=price;
    }
    public String getTitle(){
        return title;
    }
    public String getAuthor(){
        return author;
    }
    public String getISBN(){
        return ISBN;
    }
    public double getPrice(){
        return price;
    }

    public String toString(){
        return title+" "+author+" "+ISBN+" "+price;
    }

    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        List<BookManagement> l=new ArrayList<>();
        System.out.println("enter the size of the Arraylist:");
        int size =sc.nextInt();
        sc.nextLine();
        for(int i=0;i<size;i++){
            System.out.println("enter the detail of the book "+(i+1)+" : ");
            System.out.println("enter the title of book: ");
            String title=sc.nextLine();
            System.out.println("enter the authore of the book:");
            String author=sc.nextLine();
            System.out.println("enter the ISBN of the book: ");
            String ISBN=sc.nextLine();
            System.out.println("enter the price of the book: ");
            double price =sc.nextDouble();
            sc.nextLine();
            BookManagement b=new BookManagement(title, author, ISBN, price);
            l.add(b);
        }
        for(BookManagement b:l){
            System.out.println(b);
        }
        System.out.println("Search for a book by title:");
        String title=sc.nextLine();
        Iterator <BookManagement>itr=l.iterator();
        while (itr.hasNext()) {
            BookManagement s=(BookManagement)itr.next();
            if(s.getTitle()==title){
                System.out.println(s);
            }
        }
        System.out.println("Remove a book by ISBN:");
        String ISBN=sc.nextLine();
        Iterator <BookManagement>itr1=l.iterator();
        while (itr1.hasNext()) {
            BookManagement s=(BookManagement)itr1.next();
            if(s.getISBN()==ISBN){
                System.out.println(l.remove(s));
            }
        }
        int max=0;
        Iterator <BookManagement>itr2=l.iterator();
        while (itr2.hasNext()) {
            BookManagement s=(BookManagement)itr2.next();
            if(s.getPrice()>max){
                max=(int)s.getPrice();
            }
        }
        System.out.println(max);
        System.out.println(l);

    }
}
