import java.util.Iterator;
import java.util.NoSuchElementException;

/**
 * BookShelf を先頭から順にたどる Iterator。
 *
 * 「今どこを指しているか」を表す index を BookShelf ではなく
 * Iterator 側が持つのがポイント。こうしておくと、ひとつの本棚に対して
 * 複数の Iterator を同時に走らせても互いに干渉しない。
 */
public class BookShelfIterator implements Iterator<Book> {
    private final BookShelf bookShelf;
    private int index;

    public BookShelfIterator(BookShelf bookShelf) {
        this.bookShelf = bookShelf;
        this.index = 0;
    }

    @Override
    public boolean hasNext() {
        return index < bookShelf.getLength();
    }

    @Override
    public Book next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        Book book = bookShelf.getBookAt(index);
        index++;
        return book;
    }
}
