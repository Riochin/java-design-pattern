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
