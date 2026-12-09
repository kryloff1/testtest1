package org.example;

public class Main {
    public static void main(String[] args) {
//        int[] nums = {10, 20, 30};
//        int sum = 0;
//        for (int i = 0; i < nums.length; i++){
//            sum = sum + nums[i];
//
//        }
//        System.out.println("Сумма:" + sum);
        Book book = new Book("Мастер и Маргарита", "Булгаков М.", 1967);
        System.out.println(book.getInfo());
        book.setRating(4);


        Book book2 = new Book("1984", "Оруэл Дж.", 1949);
        book2.setRating(5);
        book2.borrow();
        System.out.println(book2.getInfo());

        Book book3 = new Book("Преступление и наказание", "Достоевский Ф.", 1866);
        book3.setRating(3);
        book3.borrow();
        System.out.println(book3.getInfo());
        book2.returnBook();

        Book book4 = new Book("Война и мир", "Толстой Л.Н.", 1869);
        book4.setRating(2);
        book4.borrow();

        Book book5 = new Book("Ярмарка тщеславия", "Теккерей У.М.", 1847);
        book5.setRating(1);


        Library library = new Library("Читай город", 5);
        library.addBook(book);
        library.addBook(book2);
        library.addBook(book3);
        library.addBook(book4);
        library.addBook(book5);
        Book bestBook =library.getBestBook();
        System.out.println("Лучшая книга: " + bestBook.getInfo());
        System.out.println(library.getStats());
        library.printAvailable();
        library.findByAuthor("Достоевский Ф.");
        System.out.println("Hello");

    }

}









