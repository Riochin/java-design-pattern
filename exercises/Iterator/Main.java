import java.util.Iterator;

public class Main {
    public static void main(String[] args) {
        // 容量 4 で作るが、ArrayList 版なので 8 冊入れても例外にならない。
        BookShelf bookShelf = new BookShelf(4);
        bookShelf.appendBook(new Book("Around the World in 80 Days"));
        bookShelf.appendBook(new Book("Bible"));
        bookShelf.appendBook(new Book("Cinderella"));
        bookShelf.appendBook(new Book("Daddy-Long-Legs"));
        bookShelf.appendBook(new Book("East of Eden"));
        bookShelf.appendBook(new Book("Frankenstein"));
        bookShelf.appendBook(new Book("Gulliver's Travels"));
        bookShelf.appendBook(new Book("Hamlet"));

        System.out.println("== 明示的に Iterator を使う ==");
        Iterator<Book> it = bookShelf.iterator();
        while (it.hasNext()) {
            Book book = it.next();
            System.out.println(book.getName());
        }
        System.out.println();

        System.out.println("== 拡張for文を使う（BookShelf が Iterable だから書ける） ==");
        for (Book book : bookShelf) {
            System.out.println(book.getName());
        }
        System.out.println();

        System.out.println("== Iterator はそれぞれ独立した位置を持つ ==");
        Iterator<Book> it1 = bookShelf.iterator();
        Iterator<Book> it2 = bookShelf.iterator();
        it1.next();
        it1.next();
        System.out.println("it1.next() = " + it1.next().getName());
        System.out.println("it2.next() = " + it2.next().getName());
        System.out.println();

        System.out.println("== 発展: 逆順 Iterator（BookShelf は変更していない） ==");
        Iterator<Book> reverse = new ReverseBookShelfIterator(bookShelf);
        while (reverse.hasNext()) {
            System.out.println(reverse.next().getName());
        }
        System.out.println();

        // Iterable は iterator() ひとつだけの関数型インタフェースなので、
        // ラムダ式で「逆順にたどれる Iterable」をその場で作れる。
        System.out.println("== 発展: 逆順を Iterable にして拡張for文で回す ==");
        Iterable<Book> reversed = () -> new ReverseBookShelfIterator(bookShelf);
        for (Book book : reversed) {
            System.out.println(book.getName());
        }
    }
}
