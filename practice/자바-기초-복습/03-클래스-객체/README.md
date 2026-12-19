# 03. 클래스·객체 (⏱ 15분)

> 이미 "클래스 설계까지 직접 쓸 수 있다"고 했으니 **확인 + 함정** 위주로 빠르게.

## 1. 핵심 개념 (3분)

> 🐟 비유: **클래스 = 붕어빵 틀**, **객체 = 붕어빵**. 틀 하나로 붕어빵을 여러 개 찍어 내고, 붕어빵마다 속(필드 값)이 다를 수 있다.

| 개념 | 한 줄 정리 |
|---|---|
| 필드 | 객체가 가진 데이터 (붕어빵의 속) |
| 생성자 | 객체를 만들 때 딱 한 번 실행. 클래스 이름과 같고 반환 타입 없음 |
| 기본 생성자 | 생성자를 **하나도 안 만들었을 때만** 컴파일러가 자동으로 만들어 줌 |
| `this` | "나 자신(이 객체)". 매개변수와 필드 이름이 같을 때 구분용 |
| `this(...)` | 같은 클래스의 다른 생성자 호출 (생성자 첫 줄에서만) |
| 접근 제어자 | `private`(클래스 안) < default(같은 패키지) < `protected`(+자식) < `public`(어디서나) |
| 캡슐화 | 필드는 `private`, 바꾸는 건 메서드로만 → **잘못된 값이 못 들어오게 검사** 가능 |
| `static` | 객체마다 따로가 아니라 **클래스 전체가 하나를 공유** |
| `toString()` | `println(객체)` 할 때 자동 호출. 안 만들면 `클래스명@해시값` 출력 |

> 🏫 비유: 인스턴스 필드는 **학생 개인 공책**, static 필드는 **교실 칠판**. 공책은 학생마다 다르지만, 칠판은 누가 고치든 모두가 같은 걸 본다.

## 2. 출력 예측 (4분)

**Q1**
```java
class Counter {
    static int total = 0;
    int mine = 0;
    Counter() { total++; mine++; }
}
// main에서
new Counter();
new Counter();
Counter c = new Counter();
System.out.println(Counter.total + " " + c.mine);
```
<details><summary>정답</summary>

`3 1` — total은 모든 객체가 공유(칠판)라서 3, mine은 객체마다 따로(공책)라서 1
</details>

**Q2** 다음 코드는 컴파일될까?
```java
class Point {
    int x;
    Point(int x) { this.x = x; }
}
// main에서
Point p = new Point();
```
<details><summary>정답</summary>

**컴파일 에러.** 생성자를 하나라도 직접 만들면 기본 생성자 `Point()`는 자동으로 안 생긴다. 필요하면 직접 추가해야 함.
</details>

**Q3**
```java
class Person {
    private String name;
    Person(String name) { name = name; }
    String getName() { return name; }
}
// main에서
System.out.println(new Person("영희").getName());
```
<details><summary>정답</summary>

`null` — `name = name;`은 매개변수에 매개변수를 넣은 것(자기 자신에게 대입). 필드에 넣으려면 `this.name = name;`
</details>

**Q4** `static` 메서드 안에서 할 수 **없는** 것은?
```java
class Student {
    String name;
    static int count;
    static void print() {
        System.out.println(count);  // (가)
        System.out.println(name);   // (나)
    }
}
```
<details><summary>정답</summary>

(나). static 메서드는 객체 없이도 호출되니까 "어느 학생의 name?"인지 알 수 없다. static은 static끼리만 바로 쓸 수 있다.
</details>

## 3. 직접 작성 (8분) — `Problem.java`

`BankAccount`(은행 계좌) 클래스를 완성한다. 메서드 틀은 있고, **필드 선언부터 직접** 쓴다.

| 요구사항 | 확인할 것 |
|---|---|
| 필드 `owner`, `balance`는 `private` | 캡슐화 |
| 생성자: 초기 잔액이 음수면 0으로 | 생성자에서 검사 |
| `deposit(amount)`: 0 이하면 `false`, 아니면 입금 후 `true` | 메서드에서 검사 |
| `withdraw(amount)`: 0 이하이거나 잔액 부족이면 `false` | |
| `static` 계좌 개수: 계좌가 만들어질 때마다 +1 | static |
| `toString()`: `"홍길동: 10000원"` | 오버라이딩 |

<details><summary>💡 힌트</summary>

- `private static int accountCount = 0;` 을 만들고 생성자에서 `accountCount++`
- toString은 `@Override public String toString() { ... }` — **public**이 꼭 필요하다(부모 Object의 toString이 public이라서).
</details>

## 4. 내 말로 정리
- balance를 public으로 두면 생기는 문제:
- static 필드를 써야 하는 상황 예시 하나:

## 5. 추가 연습 (복습용) — `Problem2.java`

은행 계좌와 같은 문법을 **상품 재고** 주제로 한 번 더. 정답은 `answer/Answer2.java`.

```powershell
java "-Dstdout.encoding=UTF-8" Problem2.java
```

| 은행 계좌 (Problem.java) | 상품 재고 (Problem2.java) |
|---|---|
| `owner`, `balance` | `name`, `price`, `stock` |
| `deposit` / `withdraw` | `addStock` / `sell` |
| static `accountCount` | static `productCount` |
| `toString` → `홍길동: 12000원` | `toString` → `연필(600원, 재고 11개)` |
| — | 🆕 **생성자 오버로딩 + `this(...)`** (재고 없이 만드는 생성자) |
| — | 🆕 **검사가 있는 setter** `setPrice` |
| — | 🆕 계산 메서드 `totalValue`, `isSoldOut` |

<details><summary>💡 힌트</summary>

- 생성자 2: 본문은 딱 한 줄 `this(name, price, 0);`이면 된다. 여기서 `productCount++`를 또 쓰면 어떻게 될까?
- `this(...)`는 생성자의 **첫 줄**에만 쓸 수 있다.
- `setPrice(int price)` 안에서 필드는 `this.price`, 매개변수는 `price`. Q3의 `name = name;` 함정 조심!
- `isSoldOut`: `stock == 0` 자체가 true/false라서 if문 없이 바로 return할 수 있다.
</details>
