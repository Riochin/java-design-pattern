import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/**
 * 問題1-1の解答。
 *
 * 配列（Book[]）ではなく java.util.ArrayList で本を保持することで、
 * コンストラクタに渡した大きさを超えて本を追加できるようにしている。
 * ArrayList にとって初期サイズは「とりあえず確保しておく容量」でしかなく、
 * 足りなくなれば内部で自動的に拡張されるため
 * ArrayIndexOutOfBoundsException は発生しない。
 *
 * 集合体（Aggregate）の役。Iterable を実装することで
 * 「自分をたどる Iterator を作れる」ことを表明し、拡張for文の対象になる。
 */
public class BookShelf implements Iterable<Book> {
    private final List<Book> books;

    public BookShelf(int initialsize) {
        this.books = new ArrayList<>(initialsize);
    }

    public Book getBookAt(int index) {
        return books.get(index);
    }

    public void appendBook(Book book) {
        books.add(book);
    }

    public int getLength() {
        return books.size();
    }

    @Override
    public Iterator<Book> iterator() {
        return new BookShelfIterator(this);
    }
}
