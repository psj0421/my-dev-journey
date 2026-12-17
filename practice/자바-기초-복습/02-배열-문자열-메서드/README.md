# 02. 배열·문자열·메서드 (⏱ 15분)

> 핵심 키워드: **참조(주소)**. 배열과 String은 "값"이 아니라 "주소"로 움직인다.

## 1. 핵심 개념 (3분)

### 배열
| 개념 | 한 줄 정리 |
|---|---|
| 생성 | `int[] a = new int[3];` / `int[] b = {1, 2, 3};` |
| 기본값 | `int` → 0, `double` → 0.0, `boolean` → false, **객체(String 등) → null** |
| 길이 | 배열은 `arr.length` (괄호 X), 문자열은 `str.length()` (괄호 O) |
| 출력 | `System.out.println(arr)` → `[I@1b6d3586` 같은 주소. 내용은 `Arrays.toString(arr)` |
| 대입 | `int[] b = a;` 는 **복사가 아니라 같은 배열을 함께 가리키기** |
| 2차원 | `int[][] m = new int[2][3];` → 2행 3열. `m.length`는 행 수, `m[0].length`는 열 수 |

> 🏠 비유: 배열 변수는 **집 주소가 적힌 쪽지**다. `b = a`는 쪽지를 복사한 것이지 집을 새로 지은 게 아니다. 그래서 b로 들어가서 가구를 바꾸면 a의 집도 바뀐다.

### String
| 개념 | 한 줄 정리 |
|---|---|
| 불변(immutable) | `s.toUpperCase()`는 **새 문자열을 반환**할 뿐 s는 그대로 |
| 비교 | 내용 비교는 항상 `equals`. `==`는 주소 비교 |
| 자주 쓰는 메서드 | `charAt(i)`, `substring(시작, 끝)` (끝은 미포함), `indexOf`, `split`, `trim`, `contains`, `replace` |
| StringBuilder | 문자열을 반복해서 이어 붙일 땐 `StringBuilder`의 `append` (매번 새 String을 안 만듦) |

### 메서드
| 개념 | 한 줄 정리 |
|---|---|
| 오버로딩 | 이름은 같고 **매개변수(개수·타입)가 다른** 메서드 여러 개 |
| 값 전달 | 자바는 항상 **값을 복사해서** 넘긴다. 단, 배열·객체는 "주소값"이 복사된다 |
| `static` 메서드 | 객체 없이 `클래스명.메서드()`로 호출. main에서 바로 부르는 메서드는 static |

## 2. 출력 예측 (4분)

**Q1**
```java
int[] a = {1, 2, 3};
int[] b = a;
b[0] = 99;
System.out.println(a[0]);
```
<details><summary>정답</summary>

`99` — a와 b가 같은 배열을 가리킴. 진짜 복사본이 필요하면 `a.clone()` 또는 `Arrays.copyOf(a, a.length)`
</details>

**Q2**
```java
String s = "java";
s.toUpperCase();
System.out.println(s);
```
<details><summary>정답</summary>

`java` — String은 불변. `s = s.toUpperCase();`처럼 결과를 **다시 담아야** 바뀐다.
</details>

**Q3**
```java
System.out.println("hello".substring(1, 3));
System.out.println("a,b,,c".split(",").length);
```
<details><summary>정답</summary>

`el` / `4` — substring은 1번부터 3번 **직전**까지. split은 빈 칸("")도 하나로 센다: `["a", "b", "", "c"]`
</details>

**Q4**
```java
int[] nums = new int[3];
String[] names = new String[2];
System.out.println(Arrays.toString(nums) + " " + Arrays.toString(names));
```
<details><summary>정답</summary>

`[0, 0, 0] [null, null]`
</details>

**Q5**
```java
static void change(int x, int[] arr) {
    x = 100;
    arr[0] = 100;
}
// main에서
int x = 1;
int[] arr = {1};
change(x, arr);
System.out.println(x + " " + arr[0]);
```
<details><summary>정답</summary>

`1 100` — x는 값(1)이 복사돼서 원본은 그대로. arr은 **주소**가 복사돼서 같은 배열을 고침.
</details>

## 3. 직접 작성 (8분) — `Problem.java`

| 문제 | 연습할 문법 |
|---|---|
| 1. `max(arr)` 최댓값 | 배열 순회 |
| 2. `reverse(arr)` 뒤집은 **새** 배열 | 새 배열 만들기, 인덱스 계산 |
| 3. `countChar(s, c)` 문자 개수 | `charAt`, `length()` |
| 4. `isPalindrome(s)` 회문 검사 | 양 끝에서 비교 또는 StringBuilder |
| 5. `rowSums(m)` 행별 합 | 2차원 배열, 이중 for |

<details><summary>💡 힌트</summary>

- 1번: 최댓값의 시작값을 0으로 하면 `{-5, -2}`에서 틀린다. `arr[0]`으로 시작하자.
- 2번: 원본의 `i`번째는 새 배열의 `length - 1 - i`번째로 간다.
- 4번: `new StringBuilder(s).reverse().toString()` 으로 뒤집을 수 있다. 직접 비교하는 방법도 해 보자.
- 5번: 결과 배열 길이는 `m.length` (행 수)
</details>

## 4. 내 말로 정리
- `int[] b = a;`가 복사가 아닌 이유:
- `s.toUpperCase();`만 쓰면 안 바뀌는 이유:
