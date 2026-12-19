import java.util.Objects;

/**
 * 04. 상속·다형성·인터페이스 - 추가 연습 정답
 * 실행: java "-Dstdout.encoding=UTF-8" Answer2.java
 */
public class Answer2 {

    // 문제 3. 다형성: e가 정규직인지 알바인지 몰라도 e.monthlyPay()만 부르면 된다
    //   Intern이 새로 생겨도 이 메서드는 한 줄도 안 바뀐다 (Problem.java의 totalArea와 같은 원리)
    static int totalPay(Employee[] staff) {
        int sum = 0;
        for (Employee e : staff) {
            sum += e.monthlyPay();
        }
        return sum;
    }

    static int countBonusEligible(Employee[] staff) {
        int count = 0;
        for (Employee e : staff) {
            if (e instanceof Bonus) count++;
        }
        return count;
    }

    // 문제 5. Employee 리모컨에는 bonus() 버튼이 없다 → Bonus 리모컨으로 바꿔 쥐어야 누를 수 있다
    static int totalBonus(Employee[] staff) {
        int sum = 0;
        for (Employee e : staff) {
            if (e instanceof Bonus b) {
                sum += b.bonus();
            }
        }
        return sum;
    }

    public static void main(String[] args) {
        Employee full = new FullTime("김정규", 3000000);
        Employee part = new PartTime("이알바", 10000, 80);

        check("정규직 이름", "김정규", full.getName());
        check("정규직 월급", 3000000, full.monthlyPay());
        check("알바 월급 (시급 x 시간)", 800000, part.monthlyPay());
        check("describe (부모 메서드 + 자식 monthlyPay)", "이알바 월급: 800000원", part.describe());

        Employee[] staff = {
                new FullTime("김정규", 3000000),
                new PartTime("이알바", 10000, 80),
                new FullTime("최정규", 2000000)
        };
        check("월급 합", 5800000, totalPay(staff));
        check("보너스 대상 수", 2, countBonusEligible(staff));
        check("보너스 합 (월급의 10%)", 500000, totalBonus(staff));

        Employee intern = new Intern("박인턴");
        check("인턴 월급", 1000000, intern.monthlyPay());
        check("인턴 describe", "박인턴 월급: 1000000원", intern.describe());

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

abstract class Employee {
    private final String name;

    Employee(String name) {
        this.name = name;
    }

    String getName() {
        return name;
    }

    abstract int monthlyPay();

    String describe() {
        return name + " 월급: " + monthlyPay() + "원";
    }
}

interface Bonus {
    int bonus();
}

class FullTime extends Employee implements Bonus {
    private final int salary;

    FullTime(String name, int salary) {
        super(name); // 부모 생성자가 먼저! (첫 줄)
        this.salary = salary;
    }

    @Override
    int monthlyPay() {
        return salary;
    }

    // salary * 0.1 은 double이 나와서 int에 바로 못 담는다 → 정수 계산 salary / 10 이 깔끔
    @Override
    public int bonus() {
        return salary / 10;
    }
}

class PartTime extends Employee {
    private final int hourlyWage;
    private final int hours;

    PartTime(String name, int hourlyWage, int hours) {
        super(name);
        this.hourlyWage = hourlyWage;
        this.hours = hours;
    }

    @Override
    int monthlyPay() {
        return hourlyWage * hours;
    }
}

// 도전: 월급이 고정이라 필드가 필요 없다. 이름만 부모에게 넘기면 끝
class Intern extends Employee {
    private static final int FIXED_PAY = 1000000; // 의미 있는 숫자는 상수로 이름 붙이기

    Intern(String name) {
        super(name);
    }

    @Override
    int monthlyPay() {
        return FIXED_PAY;
    }
}
