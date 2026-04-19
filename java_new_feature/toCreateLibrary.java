package java_new_feature;

//You have to implement a library using Java Class "Library"
//Methods: addBook, issueBook, returnBook, showAvailableBooks
//Properties: Array to store the available books,
//Array to store the issued books

class Library{
     String[] books;
    int noOfBooks;

    Library(){
        books = new String[100];
        this.noOfBooks= 0;
    }

    void addBook(String book){
        this.books[noOfBooks] =book;
        noOfBooks++;
        System.out.println(book+ " has been added");
    }

    void showAvailableBooks(){
        System.out.println("Available Books are:");
        for(String book:this.books){
            if(book==null){
                continue;
            }
            System.out.println("* "+ book);
        }
    }

    void issueBook(String book){
        for(int i =0 ; i<=this.books.length;i++){
            if(this.books[i].equals(book)){
                System.out.println("this has been issued!");
                this.books[i]= null;
            }
        }
    }

    void ReturnBook(){

        addBook("java");
    }
}

public class toCreateLibrary {
    public static void main(String[] args) {
        Library centralLibrary= new Library();
         centralLibrary.addBook("java");
         centralLibrary.addBook("c++");
         centralLibrary.addBook("c");
         centralLibrary.addBook("python");
         centralLibrary.issueBook("java");
         centralLibrary.issueBook("python");
         centralLibrary.showAvailableBooks();
         centralLibrary.ReturnBook();

    }
}
