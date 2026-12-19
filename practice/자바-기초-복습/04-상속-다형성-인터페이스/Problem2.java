import java.util.Objects;

/**
 * 04. 상속·다형성·인터페이스 - 추가 연습 (복습용)
 * 실행: java "-Dstdout.encoding=UTF-8" Problem2.java
 * Problem.java(도형)와 같은 구조를 "직원 월급" 문제로 연습한다.
 *
 *   Problem.java          Problem2.java
 *   Shape (추상)    <->   Employee (추상)
 *   area()          <->   monthlyPay()
 *   Resizable       <->   Bonus
 */
public class Problem2 {

    // 문제 3. 모든 직원의 월급 합 (직원 종류별 if문 금지!)
    static int totalPay(Employee[] staff) {
        // TODO
        return 0;
    }

    // 문제 4. 보너스를 받을 수 있는(Bonus를 구현한) 직원 수 (instanceof)
    static int countBonusEligible(Employee[] staff) {
        // TODO
        return 0;
    }

    // 문제 5. 보너스를 받을 수 있는 직원들의 보너스 합 (instanceof 패턴 매칭)
    static int totalBonus(Employee[] staff) {
        // TODO
        return 0;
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

        // 🏆 도전: 아래에 Intern 클래스를 틀 없이 직접 만들고 다음 세 줄의 주석을 푸세요.
        //   규칙: 월급은 누구나 1000000원 고정, 보너스 없음
        // Employee intern = new Intern("박인턴");
        // check("인턴 월급", 1000000, intern.monthlyPay());
        // check("인턴 describe", "박인턴 월급: 1000000원", intern.describe());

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

// ===== 주어진 코드 (수정하지 마세요) =====
abstract class Employee {
    private final String name;

    Employee(String name) {
        this.name = name;
    }

    String getName() {
        return name;
    }

    // 자식이 반드시 구현해야 하는 메서드
    abstract int monthlyPay();

    // 부모가 구현해 둔 메서드: 안에서 부르는 monthlyPay()는 "실제 객체"의 것이 실행된다
    String describe() {
        return name + " 월급: " + monthlyPay() + "원";
    }
}

interface Bonus {
    int bonus(); // 자동으로 public abstract
}

// ===== 여기부터 작성 =====

// 문제 1. 정규직: 월급 = salary, 보너스 = 월급의 10%
class FullTime extends Employee implements Bonus {
    // TODO: 월급 필드

    FullTime(String name, int salary) {
        super(name);
        // TODO
    }

    @Override
    int monthlyPay() {
        // TODO
        return 0;
    }

    @Override
    public int bonus() {
        // TODO: 월급의 10% (정수)
        return 0;
    }
}

// 문제 2. 아르바이트: 월급 = 시급 x 일한 시간, 보너스 없음
class PartTime extends Employee {
    // TODO: 시급, 시간 필드

    PartTime(String name, int hourlyWage, int hours) {
        super(name);
        // TODO
    }

    @Override
    int monthlyPay() {
        // TODO
        return 0;
    }
}

// 🏆 도전: Intern 클래스를 여기에 직접 작성
