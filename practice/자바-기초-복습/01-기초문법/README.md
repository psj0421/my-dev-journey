# 01. 기초 문법 (⏱ 10분)

> 변수·자료형·형변환·연산자·조건문·반복문
> 이미 아는 내용이니 **함정만** 짚고 넘어간다.

## 1. 핵심 개념 (2분)

| 개념 | 한 줄 정리 |
|---|---|
| 기본형 8개 | `byte short int long` / `float double` / `char` / `boolean` |
| 정수 ÷ 정수 | 결과도 **정수** (소수점 버림). `7 / 2 == 3` |
| 자동 형변환 | 작은 그릇 → 큰 그릇은 자동 (`int` → `double`) |
| 강제 형변환 | 큰 그릇 → 작은 그릇은 `(int) 3.99` → `3` (반올림 아님, **버림**) |
| `x++` vs `++x` | 후위: 쓰고 나서 증가 / 전위: 증가하고 나서 씀 |
| `&&`, `\|\|` 단락 평가 | 앞에서 결과가 정해지면 뒤는 **실행조차 안 함** |
| 문자열 `+` | 왼쪽부터 계산. 문자열을 만나는 순간부터 이어 붙이기 |
| 새 switch | `case 1 -> "월";` 화살표 문법은 `break` 불필요 (Java 14+) |

> 🍶 비유: 형변환은 **물 옮겨 담기**. 작은 컵 → 큰 컵은 그냥 부으면 되지만(자동), 큰 컵 → 작은 컵은 넘치는 걸 각오하고 억지로 부어야 한다(강제, 손실 발생).

## 2. 출력 예측 (3분) — 실행 전에 답부터 적기!

**Q1**
```java
int x = 5;
int y = x++ + ++x;
System.out.println(x + " " + y);
```
<details><summary>정답</summary>

`7 12` — `x++`는 5를 쓰고 x=6, `++x`는 x=7로 만든 뒤 7을 씀 → 5 + 7 = 12
</details>

**Q2**
```java
double d = 10 / 4;
System.out.println(d);
```
<details><summary>정답</summary>

`2.0` — `10 / 4`가 **정수끼리** 먼저 계산돼 2가 되고, 그 뒤에 double로 바뀜. `10 / 4.0`이어야 2.5
</details>

**Q3**
```java
System.out.println(1 + 2 + "3" + 4 + 5);
```
<details><summary>정답</summary>

`3345` — 왼쪽부터: 1+2=3 → 3+"3"="33" → "334" → "3345"
</details>

**Q4** 다음 중 **컴파일 에러**가 나는 줄은?
```java
char c = 'A';
c += 2;        // (가)
c = c + 2;     // (나)
System.out.println('A' + 2);  // (다) 출력은?
```
<details><summary>정답</summary>

(나)가 에러. `c + 2`는 int가 되는데 char에 넣으려면 강제 형변환 필요. `+=`는 형변환을 **자동으로** 해 줘서 (가)는 OK.
(다)는 `67` — char와 int를 더하면 int ('A'의 코드값 65 + 2)
</details>

**Q5**
```java
int i = 0;
if (i != 0 && 10 / i > 1) {
    System.out.println("크다");
} else {
    System.out.println("안전");
}
```
<details><summary>정답</summary>

`안전` — `i != 0`이 false라서 `&&` 뒤의 `10 / i`는 **실행되지 않음**(단락 평가). 그래서 0으로 나누기 예외가 안 남. `&`였다면 예외 발생!
</details>

**Q6**
```java
System.out.println((int) 3.99 + " " + (int) -3.99 + " " + Math.round(3.5));
```
<details><summary>정답</summary>

`3 -3 4` — 강제 형변환은 0 쪽으로 **버림**. 반올림하고 싶으면 `Math.round`.
</details>

## 3. 직접 작성 (5분) — `Problem.java`

```powershell
java Problem.java
```

| 문제 | 연습할 문법 |
|---|---|
| 1. `sumOfEvens(n)` 1~n 짝수 합 | for문 |
| 2. `grade(score)` 학점 | if-else, 경계값 |
| 3. `fizzBuzz(n)` | `%`, 조건 순서 |
| 4. `countDigits(n)` 자릿수 | while문 |
| 5. `dayName(day)` 요일 | 새 switch 문법 |

<details><summary>💡 힌트</summary>

- 2번: 잘못된 점수 검사를 **맨 먼저** 해야 101점이 "A"가 되지 않는다.
- 3번: 15의 배수 검사를 3·5보다 **먼저** 해야 한다. 왜일까?
- 4번: 10으로 계속 나누면 한 자리씩 줄어든다. 0은 특별 취급.
- 5번: `return switch (day) { case 1 -> "월"; ... default -> "?"; };`
</details>

## 4. 내 말로 정리
- `10 / 4`와 `10 / 4.0`이 다른 이유:
- 단락 평가가 쓸모 있는 상황:

## 5. 추가 연습 (복습용) — `Problem2.java`

같은 문법을 다른 문제로 한 번 더. 정답은 `answer/Answer2.java`.

```powershell
java "-Dstdout.encoding=UTF-8" Problem2.java
```

| 문제 | 연습할 문법 |
|---|---|
| 1. `sumOfMultiples(n, k)` k의 배수 합 | for문 (덜 일하는 방법 도전) |
| 2. `ticketPrice(age)` 나이별 입장료 | if-else, 경계값 |
| 3. `season(month)` 계절 | switch `case 3, 4, 5 ->` |
| 4. `digitSum(n)` 자릿수 합 | while, `% 10`, `/ 10` |
| 5. `reverseNumber(n)` 숫자 뒤집기 | while |
| 6. `isPrime(n)` 소수 판별 | for + 중간에 return |

<details><summary>💡 힌트</summary>

- 4번: `n % 10`은 마지막 자리, `n / 10`은 마지막 자리 지우기. `countDigits`와 달리 0을 따로 처리할 필요가 있을까?
- 5번: 결과에 10을 곱해서 한 칸 밀고, 그 자리에 원본의 마지막 자리를 붙인다.
- 6번: 2부터 나눠 보다가 나누어떨어지면 바로 `false`. 어디까지 나눠 보면 충분할까? (√n)
</details>
