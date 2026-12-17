import java.util.Objects;

/**
 * 01. 기초 문법 - 정답
 * 실행: java Answer.java
 */
public class Answer {

    // 문제 1. i를 2부터 시작해서 2씩 늘리면 짝수만 돈다. (if (i % 2 == 0) 방식도 정답)
    static int sumOfEvens(int n) {
        int sum = 0;
        for (int i = 2; i <= n; i += 2) {
            sum += i;
        }
        return sum;
    }

    // 문제 2. 잘못된 값부터 걸러 내는 것이 핵심 (가드 절)
    static String grade(int score) {
        if (score < 0 || score > 100) return "잘못된 점수";
        if (score >= 90) return "A";
        if (score >= 80) return "B";
        if (score >= 70) return "C";
        return "F";
    }

    // 문제 3. 15의 배수를 먼저 검사해야 한다. 3을 먼저 검사하면 15가 "Fizz"로 끝나 버림
    static String fizzBuzz(int n) {
        if (n % 15 == 0) return "FizzBuzz";
        if (n % 3 == 0) return "Fizz";
        if (n % 5 == 0) return "Buzz";
        return String.valueOf(n);
    }

    // 문제 4. 10으로 나눌 때마다 한 자리씩 사라진다. 0은 while을 한 번도 안 돌아서 따로 처리
    static int countDigits(int n) {
        if (n == 0) return 1;
        int count = 0;
        while (n > 0) {
            n /= 10;
            count++;
        }
        return count;
    }

    // 문제 5. switch "식(expression)" - 값을 바로 return 할 수 있고 break가 필요 없다
    static String dayName(int day) {
        return switch (day) {
            case 1 -> "월";
            case 2 -> "화";
            case 3 -> "수";
            case 4 -> "목";
            case 5 -> "금";
            case 6 -> "토";
            case 7 -> "일";
            default -> "?";
        };
    }

    public static void main(String[] args) {
        check("짝수 합 n=10", 30, sumOfEvens(10));
        check("짝수 합 n=7", 12, sumOfEvens(7));
        check("짝수 합 n=100", 2550, sumOfEvens(100));

        check("학점 95", "A", grade(95));
        check("학점 90 (경계값)", "A", grade(90));
        check("학점 89", "B", grade(89));
        check("학점 70", "C", grade(70));
        check("학점 69", "F", grade(69));
        check("학점 0", "F", grade(0));
        check("학점 101", "잘못된 점수", grade(101));
        check("학점 -1", "잘못된 점수", grade(-1));

        check("FizzBuzz 3", "Fizz", fizzBuzz(3));
        check("FizzBuzz 10", "Buzz", fizzBuzz(10));
        check("FizzBuzz 15", "FizzBuzz", fizzBuzz(15));
        check("FizzBuzz 7", "7", fizzBuzz(7));

        check("자릿수 12345", 5, countDigits(12345));
        check("자릿수 7", 1, countDigits(7));
        check("자릿수 100", 3, countDigits(100));
        check("자릿수 0", 1, countDigits(0));

        check("요일 1", "월", dayName(1));
        check("요일 7", "일", dayName(7));
        check("요일 8", "?", dayName(8));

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
