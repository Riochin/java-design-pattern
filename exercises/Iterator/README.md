# 第1章 Iterator 練習問題

## 問題1-1

> サンプルプログラムの BookShelf クラス（List 1-4）では、最初に指定した本棚の大きさを
> 超えて本を入れることはできません。無理に入れようとすると、
> java.lang.ArrayIndexOutOfBoundsException という例外が発生します。
> そこで、配列ではなく java.util.ArrayList を使い、本棚の大きさを超えても
> 本を追加できるようにしてください。

### 解答の方針

変更したのは `BookShelf` の内部だけ。

| 変更前（配列） | 変更後（ArrayList） |
| --- | --- |
| `private Book[] books;` | `private final List<Book> books;` |
| `private int last = 0;` | 不要（`books.size()` が持っている） |
| `new Book[maxsize]` | `new ArrayList<>(initialsize)` |
| `books[last] = book; last++;` | `books.add(book);` |
| `return books[index];` | `return books.get(index);` |
| `return last;` | `return books.size();` |

`ArrayList` にとって初期サイズは「あらかじめ確保しておく容量」にすぎず、
足りなくなれば内部で自動的に拡張される。そのため `new BookShelf(4)` のまま
8 冊を追加しても `ArrayIndexOutOfBoundsException` は起きない。

### このパターンのご利益

内部のデータ構造を配列から `ArrayList` へ総取り替えしたのに、
**`BookShelfIterator` と `Main` のループは 1 行も変わっていない**。
数え上げる側は `hasNext()` / `next()` しか使っておらず、
集合体の実装を知らないまま走査できている。これが Iterator パターンの狙いそのもの。

## 実行方法

```bash
javac -d out *.java && java -cp out Main
```

## 発展課題: 逆順にたどる Iterator

本棚を末尾から先頭へたどる `ReverseBookShelfIterator` を追加した。

```java
public ReverseBookShelfIterator(BookShelf bookShelf) {
    this.bookShelf = bookShelf;
    this.index = bookShelf.getLength() - 1;   // 末尾から始める
}

public boolean hasNext() { return index >= 0; }

public Book next() {
    if (!hasNext()) throw new NoSuchElementException();
    Book book = bookShelf.getBookAt(index);
    index--;                                   // 先頭へ向かって進む
    return book;
}
```

ここでも **`BookShelf` と `BookShelfIterator` には一切手を入れていない**。
走査の進み方を知っているのは Iterator だけなので、
新しいたどり方は Iterator を1クラス足すだけで増やせる。

### Iterable と Iterator の違いが効くところ

`Iterable` はメソッドが `iterator()` ひとつだけの関数型インタフェースなので、
ラムダ式で「逆順にたどれる Iterable」をその場で作れる。

```java
Iterable<Book> reversed = () -> new ReverseBookShelfIterator(bookShelf);
for (Book book : reversed) {
    System.out.println(book.getName());
}
```

- `Iterable` = 繰り返される側（本棚）。状態を持たず、何度でも回せる。
- `Iterator` = 繰り返す道具（しおり）。`index` という状態を持ち、使い捨て。

拡張for文が書けるのは `Iterable` だけで、`Iterator` そのものは書けない。
だから逆順を拡張for文で回したいときは、上のように `Iterable` に包んでやる必要がある。
