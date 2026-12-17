import java.util.Arrays;
import java.util.Objects;

/**
 * 02. 배열·문자열·메서드 - 정답
 * 실행: java Answer.java
 */
public class Answer {

    // 문제 1. 시작값을 0이 아니라 arr[0]으로 해야 음수만 있는 배열도 맞는다
    static int max(int[] arr) {
        int max = arr[0];
        for (int n : arr) {
            if (n > max) max = n;
        }
        return max;
    }

    // 문제 2. new로 새 배열을 만들어야 원본이 안 바뀐다
    static int[] reverse(int[] arr) {
        int[] result = new int[arr.length];
        for (int i = 0; i < arr.length; i++) {
            result[arr.length - 1 - i] = arr[i];
        }
        return result;
    }

    // 문제 3. 문자열도 배열처럼 charAt(i)로 한 글자씩 꺼낼 수 있다
    static int countChar(String s, char c) {
        int count = 0;
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == c) count++; // char는 기본형이라 == 비교 OK
        }
        return count;
    }

    // 문제 4. 양 끝에서 가운데로 오면서 비교 (반만 돌면 된다)
    //   다른 방법: return new StringBuilder(s).reverse().toString().equals(s);
    static boolean isPalindrome(String s) {
        for (int i = 0; i < s.length() / 2; i++) {
            if (s.charAt(i) != s.charAt(s.length() - 1 - i)) return false;
        }
        return true;
    }

    // 문제 5. 행마다 길이가 다를 수 있으니 m[i].length를 써야 안전하다
    static int[] rowSums(int[][] m) {
        int[] sums = new int[m.length];
        for (int i = 0; i < m.length; i++) {
            for (int j = 0; j < m[i].length; j++) {
                sums[i] += m[i][j];
            }
        }
        return sums;
    }

    public static void main(String[] args) {
        check("최댓값", 9, max(new int[]{3, 9, 2}));
        check("최댓값 (음수만)", -2, max(new int[]{-5, -2, -8}));
        check("최댓값 (원소 1개)", 7, max(new int[]{7}));

        int[] original = {1, 2, 3};
        check("뒤집기", "[3, 2, 1]", Arrays.toString(reverse(original)));
        check("뒤집기 후 원본 유지", "[1, 2, 3]", Arrays.toString(original));
        check("뒤집기 (짝수 길이)", "[4, 3, 2, 1]", Arrays.toString(reverse(new int[]{1, 2, 3, 4})));

        check("문자 개수 banana/a", 3, countChar("banana", 'a'));
        check("문자 개수 hello/l", 2, countChar("hello", 'l'));
        check("문자 개수 없음", 0, countChar("java", 'z'));

        check("회문 level", true, isPalindrome("level"));
        check("회문 토마토", true, isPalindrome("토마토"));
        check("회문 java", false, isPalindrome("java"));
        check("회문 abba", true, isPalindrome("abba"));

        check("행별 합", "[6, 15]", Arrays.toString(rowSums(new int[][]{{1, 2, 3}, {4, 5, 6}})));
        check("행별 합 (길이 다른 행)", "[1, 5, 0]", Arrays.toString(rowSums(new int[][]{{1}, {2, 3}, {}})));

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
