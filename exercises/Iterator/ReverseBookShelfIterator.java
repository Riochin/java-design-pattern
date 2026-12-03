import java.util.Iterator;
import java.util.NoSuchElementException;

/**
 * 発展課題: BookShelf を末尾から先頭へ向かってたどる Iterator。
 *
 * 新しい走査の仕方を増やすのに、BookShelf にも BookShelfIterator にも
 * 手を入れていない。走査の進み方は Iterator 側だけが知っていればよく、
 * 集合体は「getBookAt と getLength で中身を見せる」だけで済むため。
 */
public class ReverseBookShelfIterator implements Iterator<Book> {
    private final BookShelf bookShelf;
    private int index;

    public ReverseBookShelfIterator(BookShelf bookShelf) {
        this.bookShelf = bookShelf;
        this.index = bookShelf.getLength() - 1;
    }

    @Override
    public boolean hasNext() {
        return index >= 0;
    }

    @Override
    public Book next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        Book book = bookShelf.getBookAt(index);
        index--;
        return book;
    }
}
