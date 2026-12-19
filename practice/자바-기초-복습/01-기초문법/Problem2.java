import java.util.Objects;

/**
 * 01. 기초 문법 - 추가 연습 (복습용)
 * 실행: java "-Dstdout.encoding=UTF-8" Problem2.java
 * Problem.java와 같은 문법(for, if, while, switch, %)을 다른 문제로 연습한다.
 */
public class Problem2 {

    // 문제 1. 1부터 n까지 중 k의 배수만 더한 값을 반환하세요.
    //   예) sumOfMultiples(10, 3) -> 3 + 6 + 9 = 18
    //   도전: Problem.java 리뷰 때 배운 "덜 일하는 방법"으로 써 보기
    static int sumOfMultiples(int n, int k) {
        int sum=0;
        for(int i=k; i<=n; i+=k)
            sum+=i;
        return sum;
    }

    // 문제 2. 나이에 따른 입장료를 반환하세요.
    //   0~7세: 0원, 8~19세: 1000원, 20~64세: 2000원, 65세 이상: 0원
    //   나이가 음수면 -1
    static int ticketPrice(int age) {
        if(age>=65){ return 0;}
        else if (age>=20) {return 2000;}
        else if (age>=8) { return 1000;}
        else if (age>0) { return 0;}
        else { return -1;}
    }

    // 문제 3. 월(1~12)에 맞는 계절을 반환하세요. 새 switch 문법 사용!
    //   3,4,5 -> "봄" / 6,7,8 -> "여름" / 9,10,11 -> "가을" / 12,1,2 -> "겨울" / 그 외 -> "잘못된 월"
    //   힌트: case 하나에 값 여러 개를 쓸 수 있다 -> case 3, 4, 5 -> "봄";
    static String season(int month) {
        switch (month){
            case 3,4,5 -> {return "봄";}
            case 6,7,8 -> {return "여름";}
            case 9,10,11 -> {return "가을";}
            case 12,1,2 -> {return "겨울";}
            default -> {return "잘못된 월";}
        }
    }

    // 문제 4. 0 이상의 정수 n의 각 자릿수를 모두 더한 값을 반환하세요. (while문, 문자열 변환 금지)
    //   예) digitSum(1234) -> 1 + 2 + 3 + 4 = 10
    static int digitSum(int n) {
        int sum=0;
        while(n>0){
            sum+=n%10;
            n/=10;
        }
        return sum;
    }

    // 문제 5. 0 이상의 정수 n을 거꾸로 뒤집은 숫자를 반환하세요. (while문, 문자열 변환 금지)
    //   예) reverseNumber(12345) -> 54321, reverseNumber(120) -> 21
    static int reverseNumber(int n) {
        int result=0;
        while(n>0){
            result=result*10+n%10;
            n/=10;
        }
        return result;
    }

    // 문제 6. n이 소수(1과 자기 자신으로만 나누어떨어지는 2 이상의 수)면 true
    //   예) 2 -> true, 9 -> false, 13 -> true, 1 -> false
    static boolean isPrime(int n) {
        if(n<2) {
            return false;
        }
            for(int i = 2; i*i<=n; i++){
                if(n%i==0){
                    return false;
                }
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
        if (fail == 0) System.out.println("모두 통과! answer 폴더의 Answer2.java와 비교해 보세요.");
    }
}
