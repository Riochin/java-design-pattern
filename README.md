# java-design-pattern

結城浩『Java言語で学ぶデザインパターン入門 第3版』（SBクリエイティブ）を読み進めながら、
サンプルを動かしたり練習問題を解いたりする学習用リポジトリです。

## ディレクトリ構成

| ディレクトリ | 中身 |
| --- | --- |
| `src/` | 書籍の公式サンプルプログラム（著者配布物をそのまま収録） |
| `exercises/` | 練習問題を自分で解いたコード |

`src/` 以下は結城浩氏が MIT License で配布しているサンプルプログラムです。
ライセンス全文と著作権表示は [src/readme.txt](src/readme.txt) にあります。

- 配布元: https://www.hyuki.com/dp/
- Copyright (c) 2001, 2004, 2021 結城浩 / Hiroshi Yuki

## 動かし方

```bash
cd exercises/Iterator
javac -d out *.java && java -cp out Main
```
