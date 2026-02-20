public class Main {
public static void main(String[] args) {
B b = new B();
}
}
// コンストラクタはサブクラスに引き継がない
// public class B extends A {
//   public B() {
//     super(); // <-- コンパイラによって暗黙的に挿入される
//     System.out.println("B");
//   }
// }super()は、スーパークラス（

// この場合は A）の引数なしコンストラクタを呼び出す命令です。

// 実行ステップ main メソッドが new B();を実行します。

// B のコンストラクタ

// B() が呼び出されます。

// B() の先頭にある（暗黙的な）super() が実行され、A のコンストラクタ A() に処理が移ります。

// A() が実行され、System.out.println("A"); によって「A」が出力されます。

// A() の処理が完了し、B() の super() の次の行に処理が戻ります。

// B() の System.out.println("B"); が実行され、「B」が出力されます。

// このように、スーパークラスが先に初期化されてからサブクラスの初期化が行われるため、「A」が「B」より先に出力されます。