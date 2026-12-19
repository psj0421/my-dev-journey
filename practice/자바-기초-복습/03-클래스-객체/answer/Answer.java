import java.util.Objects;

/**
 * 03. 클래스·객체 - 정답
 * 실행: java Answer.java
 */
public class Answer {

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

class BankAccount {
    // private: 밖에서 a.balance = -999999; 같은 짓을 못 하게 막는다 (캡슐화)
    private final String owner;   // 예금주는 바뀌지 않으니 final
    private int balance;
    private static int accountCount = 0; // 모든 계좌가 공유하는 "칠판"

    BankAccount(String owner, int balance) {
        this.owner = owner;
        this.balance = Math.max(balance, 0); // 음수면 0 (if문으로 써도 정답)
        accountCount++;
    }

    String getOwner() {
        return owner;
    }

    int getBalance() {
        return balance;
    }

    static int getAccountCount() {
        return accountCount;
    }

    boolean deposit(int amount) {
        if (amount <= 0) return false;
        balance += amount;
        return true;
    }

    boolean withdraw(int amount) {
        if (amount <= 0 || amount > balance) return false;
        balance -= amount;
        return true;
    }

    @Override
    public String toString() {
        return owner + ": " + balance + "원";
    }
}
