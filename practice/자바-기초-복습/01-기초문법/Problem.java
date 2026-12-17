import java.util.Objects;

/**
 * 01. 기초 문법 - 직접 작성 문제
 * 실행: java Problem.java
 * 목표: 모든 줄이 [통과]가 되도록 TODO 부분을 채우기
 */
public class Problem {

    // 문제 1. 1부터 n까지 짝수만 더한 값을 반환하세요. (for문 사용)
    //   예) sumOfEvens(10) -> 2 + 4 + 6 + 8 + 10 = 30
    static int sumOfEvens(int n) {
        int sum=0;
        for (int i=1; i<=n; i++){
            if(i%2==0){
                sum+=i;
            }
        }
        return sum;
    }

    // 문제 2. 점수에 맞는 학점을 반환하세요.
    //   90 이상 "A", 80 이상 "B", 70 이상 "C", 그 외 "F"
    //   단, 0 미만이거나 100 초과면 "잘못된 점수"
    static String grade(int score) {
        if(score<0 || score>100){
            return "잘못된 점수";
        }
        if(score>=90){
            return "A";
        } else if (score>=80) {
            return "B";
        } else if (score>=70) {
            return "C";
        } else{
           return "F";
        }

    }

    // 문제 3. FizzBuzz
    //   3의 배수면 "Fizz", 5의 배수면 "Buzz", 둘 다의 배수면 "FizzBuzz",
    //   아니면 숫자를 문자열로 반환 (힌트: String.valueOf(n))
    static String fizzBuzz(int n) {
        if(n%3==0 && n%5==0){
            return "FizzBuzz";
        }else if(n%3==0){
            return "Fizz";
        }else if (n%5==0){
            return "Buzz";
        }else {
            return String.valueOf(n);
        }
    }

    // 문제 4. 0 이상의 정수 n의 자릿수를 반환하세요.
    //   while문 사용, 문자열로 바꾸는 방법은 금지!
    //   예) countDigits(12345) -> 5, countDigits(0) -> 1
    static int countDigits(int n) {
        if(n==0){
            return 1;
        }
        int i=0;
        while(n>0){
            n=n/10;
            i++;
        }

        return i;
    }

    // 문제 5. 새 switch(화살표) 문법으로 요일 번호를 이름으로 바꾸세요.
    //   1 -> "월", 2 -> "화", ... 7 -> "일", 그 외 -> "?"
    static String dayName(int day) {
       return switch(day){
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

    // ===== 채점 도구 (수정하지 마세요) =====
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
        if (fail == 0) System.out.println("모두 통과! answer 폴더의 정답과 비교해 보세요.");
    }
}
