import java.util.Objects;

/**
 * 03. 클래스·객체 - 추가 연습 (복습용)
 * 실행: java "-Dstdout.encoding=UTF-8" Problem2.java
 * Problem.java(은행 계좌)와 같은 문법을 "상품 재고" 문제로 연습한다.
 * 새로 추가된 것: 생성자 오버로딩 + this(...), 검사가 있는 setter
 *
 * 아래쪽 Product 클래스의 TODO를 채우세요. (main은 고치지 않기)
 */
public class Problem2 {

    public static void main(String[] args) {
        int before = Product.getProductCount();

        Product pencil = new Product("연필", 500, 10);
        check("상품 이름", "연필", pencil.getName());
        check("가격", 500, pencil.getPrice());
        check("재고", 10, pencil.getStock());

        Product eraser = new Product("지우개", 300); // 재고 없이 만드는 생성자
        check("재고 생략 시 0개", 0, eraser.getStock());
        check("재고 0이면 품절", true, eraser.isSoldOut());

        Product bad = new Product("불량", -100, -5);
        check("음수 가격은 0으로", 0, bad.getPrice());
        check("음수 재고는 0으로", 0, bad.getStock());

        check("만들어진 상품 수 (static, 생성자 2종류 모두 셈)", before + 3, Product.getProductCount());

        check("입고 5개 성공", true, pencil.addStock(5));
        check("입고 후 재고", 15, pencil.getStock());
        check("입고 0개 거절", false, pencil.addStock(0));
        check("입고 음수 거절", false, pencil.addStock(-3));
        check("거절 후 재고 그대로", 15, pencil.getStock());

        check("판매 4개 성공", true, pencil.sell(4));
        check("판매 후 재고", 11, pencil.getStock());
        check("재고보다 많이 판매 거절", false, pencil.sell(100));
        check("0개 판매 거절", false, pencil.sell(0));
        check("품절 상품 판매 거절", false, eraser.sell(1));
        check("거절 후 재고 그대로", 11, pencil.getStock());

        check("가격 변경 성공", true, pencil.setPrice(600));
        check("변경된 가격", 600, pencil.getPrice());
        check("음수 가격 변경 거절", false, pencil.setPrice(-1));
        check("거절 후 가격 그대로", 600, pencil.getPrice());

        check("재고 총액 (가격 x 재고)", 6600, pencil.totalValue());
        check("재고 있으면 품절 아님", false, pencil.isSoldOut());
        check("toString", "연필(600원, 재고 11개)", pencil.toString());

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

class Product {
    // TODO: private 필드 name(바뀌지 않음), price, stock 선언
    // TODO: 만들어진 상품 수를 세는 static 필드 선언

    // 생성자 1: 이름, 가격, 재고
    //   가격·재고가 음수면 0으로, 상품 수 +1
    Product(String name, int price, int stock) {
        // TODO
    }

    // 생성자 2: 이름, 가격 (재고는 0)
    //   조건: 위 생성자를 this(...)로 불러서 써야 한다! (검사·카운트 코드를 또 쓰지 않기)
    Product(String name, int price) {
        // TODO
    }

    String getName() {
        // TODO
        return null;
    }

    int getPrice() {
        // TODO
        return -1;
    }

    int getStock() {
        // TODO
        return -1;
    }

    static int getProductCount() {
        // TODO
        return 0;
    }

    // 음수면 바꾸지 않고 false, 아니면 가격을 바꾸고 true
    boolean setPrice(int price) {
        // TODO
        return false;
    }

    // 0 이하면 false, 아니면 재고를 늘리고 true
    boolean addStock(int amount) {
        // TODO
        return false;
    }

    // 0 이하이거나 재고보다 많으면 false, 아니면 재고를 줄이고 true
    boolean sell(int amount) {
        // TODO
        return false;
    }

    // 가격 x 재고
    int totalValue() {
        // TODO
        return -1;
    }

    // 재고가 0이면 true
    boolean isSoldOut() {
        // TODO
        return false;
    }

    // TODO: toString() 오버라이딩 -> "연필(600원, 재고 11개)"
}
