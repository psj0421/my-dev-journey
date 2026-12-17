import java.util.Arrays;
import java.util.Objects;

/**
 * 02. 배열·문자열·메서드 - 직접 작성 문제
 * 실행: java Problem.java
 */
public class Problem {

    // 문제 1. 배열에서 가장 큰 값을 반환하세요. (배열은 비어 있지 않다고 가정)
    //   예) max({3, 9, 2}) -> 9, max({-5, -2, -8}) -> -2
    static int max(int[] arr) {
        int max=arr[0];
        for(int n : arr) {
            if (n > max) {
                max = n;
            }
        }
        return max ;
    }

    // 문제 2. 순서를 뒤집은 "새 배열"을 반환하세요. 원본 배열은 바뀌면 안 됩니다!
    //   예) reverse({1, 2, 3}) -> {3, 2, 1}
    static int[] reverse(int[] arr) {
            int[] result=new int[arr.length];
            for (int i =0; i< arr.length; i++){
                result[arr.length-1-i]=arr[i];
            }
        return result;
    }

    // 문제 3. 문자열 s 안에 문자 c가 몇 번 나오는지 반환하세요.
    //   예) countChar("banana", 'a') -> 3
    static int countChar(String s, char c) {
        int count=0;
        for(int i=0; i<s.length(); i++){
            if(s.charAt(i)==c){
                count++;
            }
        }
        return count;
    }

    // 문제 4. 앞으로 읽어도 뒤로 읽어도 같은 문자열(회문)이면 true
    //   예) "level" -> true, "java" -> false, "토마토" -> true
    static boolean isPalindrome(String s) {
        for (int i=0; i<s.length()/2; i++){
            if(s.charAt(i)!=s.charAt(s.length()-1-i)) {
                return false;
            }
        }
        return true;
    }

    // 문제 5. 2차원 배열의 각 행(가로줄)의 합을 담은 배열을 반환하세요.
    //   예) {{1, 2, 3}, {4, 5, 6}} -> {6, 15}
    static int[] rowSums(int[][] m) {
        int sum[]=new int[m.length];
        for(int i = 0; i<m.length; i++){
            for(int j=0; j<m[i].length; j++){
                sum[i]+=m[i][j];
            }
        }
        return sum;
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
