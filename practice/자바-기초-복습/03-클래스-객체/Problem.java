import java.util.Objects;

/**
 * 03. 클래스·객체 - 직접 작성 문제
 * 실행: java Problem.java
 * 아래쪽 BankAccount 클래스의 TODO를 채우세요. (main은 고치지 않기)
 */
public class Problem {

    public static void main(String[] args) {
        int before = BankAccount.getAccountCount();

        BankAccount a = new BankAccount("홍길동", 10000);
        check("예금주", "홍길동", a.getOwner());
        check("초기 잔액", 10000, a.getBalance());

        check("입금 5000 성공", true, a.deposit(5000));
        check("입금 후 잔액", 15000, a.getBalance());
        check("입금 0원 거절", false, a.deposit(0));
        check("입금 음수 거절", false, a.deposit(-100));
        check("거절 후 잔액 그대로", 15000, a.getBalance());

        check("출금 3000 성공", true, a.withdraw(3000));
        check("출금 후 잔액", 12000, a.getBalance());
        check("잔액 초과 출금 거절", false, a.withdraw(99999));
        check("음수 출금 거절", false, a.withdraw(-1));
        check("거절 후 잔액 그대로", 12000, a.getBalance());

        BankAccount b = new BankAccount("김철수", -500);
        check("음수 초기 잔액은 0으로", 0, b.getBalance());

        check("만들어진 계좌 수 (static)", before + 2, BankAccount.getAccountCount());
        check("toString", "홍길동: 12000원", a.toString());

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

class BankAccount {
     private String owner;
     private int balance;
     private static int AccountCount;

    BankAccount(String owner, int balance) {
        this.owner=owner;
        this.balance=balance;
        if(balance<0){
            this.balance=0;
        }
        AccountCount++;
        // TODO: 필드 저장 (초기 잔액이 음수면 0), 계좌 수 +1
    }

    String getOwner() {
        return owner;
    }

    int getBalance() {
        this.balance=balance;
        return balance;
    }

    static int getAccountCount() {
        return AccountCount;
    }

    // 0 이하 금액이면 false, 아니면 입금하고 true
    boolean deposit(int amount) {
        if(amount<=0){
            return false;
        }
        balance+=amount;
        return true;
    }

    // 0 이하 금액이거나 잔액보다 크면 false, 아니면 출금하고 true
    boolean withdraw(int amount) {
        if(amount <=0 || balance<amount){
            return false;
        }
        balance-=amount;
        return true;
    }

    // TODO: toString() 오버라이딩 -> "홍길동: 12000원"
    @Override
    public String toString(){
     return owner+": "+balance+"원";
    }
}
