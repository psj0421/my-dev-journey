# 04. 상속·다형성·인터페이스 (⏱ 25분) ⭐

> 읽기는 되니까 오늘은 **직접 써 보는 것**이 목표. SOLID 실습(SRP)에서 썼던 `abstract class` + 오버라이딩을 다시 손에 익힌다.

## 1. 핵심 개념 (5분)

### 상속
| 개념 | 한 줄 정리 |
|---|---|
| `extends` | 부모의 필드·메서드를 물려받음. 자바는 **부모 하나만** 가능 |
| `super(...)` | 부모 생성자 호출. 자식 생성자 **첫 줄**. 안 쓰면 `super()`가 자동으로 들어감 |
| `super.메서드()` | 오버라이딩한 메서드 안에서 부모 버전 부르기 |
| 오버라이딩 | 부모 메서드를 자식이 **같은 모양으로 다시 정의**. `@Override` 붙이기 |
| 오버로딩 | 이름만 같고 매개변수가 다른 메서드 (상속과 무관) |
| `final` | 클래스에 붙이면 상속 금지, 메서드에 붙이면 오버라이딩 금지 |

### 다형성
| 개념 | 한 줄 정리 |
|---|---|
| 부모 타입 = 자식 객체 | `Animal a = new Dog();` (업캐스팅, 자동) |
| 무엇을 **부를 수 있나** | 변수 타입(`Animal`)이 결정 → Animal에 없는 메서드는 컴파일 에러 |
| 무엇이 **실행되나** | 실제 객체(`Dog`)가 결정 → Dog가 오버라이딩한 메서드 실행 |
| 다운캐스팅 | `Dog d = (Dog) a;` 실제로 Dog가 아니면 **실행 중** `ClassCastException` |
| `instanceof` | 안전 검사. `if (a instanceof Dog d) { d.fetch(); }` (패턴 매칭, Java 16+) |

> 📺 비유: 리모컨(변수 타입)에 있는 버튼만 누를 수 있다. 하지만 버튼을 누르면 **실제로 연결된 TV(객체)** 가 반응한다. 삼성 리모컨 모양이어도 LG TV에 연결돼 있으면 LG TV가 켜진다.

### 추상 클래스 vs 인터페이스
| | 추상 클래스 (`abstract class`) | 인터페이스 (`interface`) |
|---|---|---|
| 비유 | 반쯤 만든 붕어빵 틀 | 콘센트 규격 |
| 의미 | "~**이다**" (is-a) 공통 뼈대 | "~**할 수 있다**" (can-do) 약속 |
| 필드 | 일반 필드 가능 | 상수(`public static final`)만 |
| 구현된 메서드 | 가능 | `default` 메서드만 가능 |
| 상속 개수 | 하나만 `extends` | 여러 개 `implements` 가능 |
| 객체 생성 | `new` 불가 | `new` 불가 |

> 인터페이스의 메서드는 **자동으로 public**이다. 그래서 구현할 때 `public`을 빼면 컴파일 에러(접근 범위를 좁힐 수 없음).

## 2. 출력 예측 (5분)

**Q1**
```java
class Parent { Parent() { System.out.print("P "); } }
class Child extends Parent { Child() { System.out.print("C "); } }
// main에서
new Child();
```
<details><summary>정답</summary>

`P C ` — 자식 생성자 첫 줄에 `super()`가 숨어 있어서 부모 생성자가 먼저 실행된다. (집은 1층부터 짓는다)
</details>

**Q2**
```java
class A {
    String name = "A";
    String who() { return "A"; }
}
class B extends A {
    String name = "B";
    @Override String who() { return "B"; }
}
// main에서
A obj = new B();
System.out.println(obj.name + obj.who());
```
<details><summary>정답</summary>

`AB` — **메서드는** 실제 객체(B) 기준, **필드는** 변수 타입(A) 기준. 필드는 오버라이딩되지 않는다! (그래서 필드는 private으로 숨기고 메서드로 접근하는 게 안전)
</details>

**Q3** 컴파일될까? (`fetch()`는 Dog에만 있는 메서드)
```java
Animal a = new Dog();
a.fetch();
```
<details><summary>정답</summary>

**컴파일 에러.** 리모컨(Animal)에 fetch 버튼이 없다. `if (a instanceof Dog d) d.fetch();` 처럼 확인 후 꺼내 써야 함.
</details>

**Q4** 컴파일은 된다. 실행하면?
```java
Animal a = new Cat();
Dog d = (Dog) a;
```
<details><summary>정답</summary>

실행 중 `ClassCastException`. 컴파일러는 "Animal이 Dog일 수도 있지" 하고 통과시키지만, 실제로는 Cat이라 실패.
</details>

**Q5**
```java
class Base { String hello() { return "안녕"; } }
class Kind extends Base {
    @Override String hello() { return super.hello() + "하세요"; }
}
// main에서
Base b = new Kind();
System.out.println(b.hello());
```
<details><summary>정답</summary>

`안녕하세요` — 실제 객체는 Kind → Kind의 hello() → 안에서 `super.hello()`로 부모 버전 호출
</details>

## 3. 직접 작성 (15분) — `Problem.java`

주어진 것: `abstract class Shape`(이름, 추상 메서드 `area()`, `describe()`), `interface Resizable`

| 문제 | 할 일 |
|---|---|
| 1. `Circle` | 반지름 필드, 생성자(`super("원")`), `area()` = π × r × r |
| 2. `Rectangle` | 가로·세로 필드, `area()`, `resize(ratio)`로 가로·세로를 ratio배 |
| 3. `totalArea(shapes)` | 도형 배열 넓이 합 — **다형성** (도형 종류를 몰라도 됨) |
| 4. `countResizable(shapes)` | Resizable인 도형 개수 — `instanceof` |
| 5. `resizeAll(shapes, ratio)` | Resizable인 것만 크기 변경 — `instanceof` 패턴 매칭 |
| 🏆 도전 | `Triangle` 클래스를 **아무 틀 없이** 직접 만들고, main의 주석 풀기 |

<details><summary>💡 힌트</summary>

- 1번: `Math.PI * radius * radius`
- 3번: `for (Shape s : shapes) sum += s.area();` — if문으로 도형 종류를 나누면 다형성을 못 쓴 것!
- 5번: `if (s instanceof Resizable r) r.resize(ratio);`
- 도전: `class Triangle extends Shape { ... }` — 생성자에서 `super("삼각형")`, 넓이 = 밑변 × 높이 / 2
</details>

## 4. 내 말로 정리
- "변수 타입이 정하는 것"과 "실제 객체가 정하는 것":
- 추상 클래스 대신 인터페이스를 고를 때:
- 3번에서 if문 없이 넓이를 구할 수 있었던 이유:

## 5. 추가 연습 (복습용) — `Problem2.java`

도형 문제와 **구조는 같고 주제만 바꾼** 직원 월급 문제. 정답은 `answer/Answer2.java`.

```powershell
java "-Dstdout.encoding=UTF-8" Problem2.java
```

| 도형 (Problem.java) | 직원 (Problem2.java) |
|---|---|
| `abstract class Shape` | `abstract class Employee` |
| `area()` | `monthlyPay()` |
| `interface Resizable` | `interface Bonus` |
| `Circle`, `Rectangle` | `FullTime`(보너스 O), `PartTime`(보너스 X) |
| 🏆 `Triangle` | 🏆 `Intern` (월급 1000000원 고정) |

<details><summary>💡 힌트</summary>

- 정규직 보너스 10%: `salary * 0.1`은 double이라 int로 반환할 수 없다. 정수로 계산하는 방법은?
- 5번: `Employee` 타입 변수로는 `bonus()`를 부를 수 없다. `if (e instanceof Bonus b)`로 바꿔 쥐기.
- 도전: 월급이 고정이면 필드가 꼭 필요할까?
</details>
