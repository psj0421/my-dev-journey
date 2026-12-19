import java.util.Objects;

/**
 * 01. 기초 문법 - 추가 연습 정답
 * 실행: java "-Dstdout.encoding=UTF-8" Answer2.java
 */
public class Answer2 {

    // 문제 1. k부터 시작해서 k씩 건너뛰면 배수만 밟는다 (if문 불필요)
    //   if (i % k == 0) 으로 1부터 전부 검사해도 정답
    static int sumOfMultiples(int n, int k) {
        int sum = 0;
        for (int i = k; i <= n; i += k) {
            sum += i;
        }
        return sum;
    }

    // 문제 2. 가드 절로 잘못된 값부터 걸러 내고, 작은 나이부터 차례로 검사
    static int ticketPrice(int age) {
        if (age < 0) return -1;
        if (age <= 7) return 0;
        if (age <= 19) return 1000;
        if (age <= 64) return 2000;
        return 0;
    }

    // 문제 3. case 하나에 값을 여러 개 쓰면 옛날 switch의 "fall-through" 없이 깔끔하다
    static String season(int month) {
        return switch (month) {
            case 3, 4, 5 -> "봄";
            case 6, 7, 8 -> "여름";
            case 9, 10, 11 -> "가을";
            case 12, 1, 2 -> "겨울";
            default -> "잘못된 월";
        };
    }

    // 문제 4. % 10 은 "마지막 자리", / 10 은 "마지막 자리 지우기"
    //   0은 while을 한 번도 안 돌고 sum = 0 이 그대로 반환된다 (Problem.java의 countDigits와 다른 점!)
    static int digitSum(int n) {
        int sum = 0;
        while (n > 0) {
            sum += n % 10;
            n /= 10;
        }
        return sum;
    }

    // 문제 5. 결과에 10을 곱해서 한 칸 밀고, 원본의 마지막 자리를 붙인다
    //   120 -> 0 -> 2 -> 21 : 앞에 붙은 0은 숫자에서 자연스럽게 사라진다
    static int reverseNumber(int n) {
        int result = 0;
        while (n > 0) {
            result = result * 10 + n % 10;
            n /= 10;
        }
        return result;
    }

    // 문제 6. i * i <= n 까지만 검사해도 충분하다
    //   (n = a × b 라면 a, b 중 하나는 반드시 √n 이하이기 때문)
    //   i < n 까지 전부 검사해도 정답이지만, 97이면 95번 vs 8번으로 일하는 양이 크게 다르다
    static boolean isPrime(int n) {
        if (n < 2) return false;
        for (int i = 2; i * i <= n; i++) {
            if (n % i == 0) return false;
        }
        return true;
    }

    public static void main(String[] args) {
        check("3의 배수 합 n=10", 18, sumOfMultiples(10, 3));
        check("5의 배수 합 n=20", 50, sumOfMultiples(20, 5));
        check("7의 배수 합 n=6 (없음)", 0, sumOfMultiples(6, 7));

        check("입장료 5세", 0, ticketPrice(5));
        check("입장료 7세 (경계값)", 0, ticketPrice(7));
        check("입장료 8세 (경계값)", 1000, ticketPrice(8));
        check("입장료 19세", 1000, ticketPrice(19));
        check("입장료 20세", 2000, ticketPrice(20));
        check("입장료 64세", 2000, ticketPrice(64));
        check("입장료 65세", 0, ticketPrice(65));
        check("입장료 -3세", -1, ticketPrice(-3));

        check("계절 3월", "봄", season(3));
        check("계절 8월", "여름", season(8));
        check("계절 11월", "가을", season(11));
        check("계절 1월", "겨울", season(1));
        check("계절 12월", "겨울", season(12));
        check("계절 13월", "잘못된 월", season(13));

        check("자릿수 합 1234", 10, digitSum(1234));
        check("자릿수 합 9", 9, digitSum(9));
        check("자릿수 합 1000", 1, digitSum(1000));
        check("자릿수 합 0", 0, digitSum(0));

        check("뒤집기 12345", 54321, reverseNumber(12345));
        check("뒤집기 120", 21, reverseNumber(120));
        check("뒤집기 7", 7, reverseNumber(7));
        check("뒤집기 0", 0, reverseNumber(0));

        check("소수 2", true, isPrime(2));
        check("소수 13", true, isPrime(13));
        check("소수 97", true, isPrime(97));
        check("소수 아님 1", false, isPrime(1));
        check("소수 아님 9", false, isPrime(9));
        check("소수 아님 0", false, isPrime(0));

        report();
    }

    // ===== 채점 도구 =====
    static int pass = 0, fail = 0;

    static void check(String name, Object expected, Object actual) {
        if (Objects.equals(expected, actual)) {
            pass++;
            System.out.println("[통과] " + name);
        } else {
            fail++;
            System.out.println("[실패] " + name + " -> 기대: " + expected + ", 실제: " + actual);
        }
    }

    static void report() {
        System.out.println("----------------------------");
        System.out.println("통과 " + pass + " / 실패 " + fail);
    }
}
