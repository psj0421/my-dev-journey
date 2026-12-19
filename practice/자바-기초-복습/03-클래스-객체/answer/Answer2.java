import java.util.Objects;

/**
 * 03. 클래스·객체 - 추가 연습 정답
 * 실행: java "-Dstdout.encoding=UTF-8" Answer2.java
 */
public class Answer2 {

    public static void main(String[] args) {
        int before = Product.getProductCount();

        Product pencil = new Product("연필", 500, 10);
        check("상품 이름", "연필", pencil.getName());
        check("가격", 500, pencil.getPrice());
        check("재고", 10, pencil.getStock());

        Product eraser = new Product("지우개", 300);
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

class Product {
    private final String name;   // 이름은 바뀌지 않으니 final
    private int price;           // setPrice로 바뀌니까 final 아님
    private int stock;
    private static int productCount = 0; // 모든 상품이 공유하는 "칠판"

    Product(String name, int price, int stock) {
        this.name = name;
        this.price = Math.max(price, 0);
        this.stock = Math.max(stock, 0);
        productCount++;
    }

    // this(...): 같은 클래스의 다른 생성자에게 일을 넘긴다 (반드시 첫 줄)
    //   검사 코드와 productCount++ 를 한 곳에만 두니까, 규칙이 바뀌어도 한 군데만 고치면 된다
    //   여기서 productCount++ 를 또 쓰면? 지우개 하나에 2가 늘어서 테스트가 실패한다
    Product(String name, int price) {
        this(name, price, 0);
    }

    String getName() {
        return name;
    }

    int getPrice() {
        return price;
    }

    int getStock() {
        return stock;
    }

    static int getProductCount() {
        return productCount;
    }

    // setter에 검사를 넣는 것이 캡슐화의 핵심: 필드가 public이면 pencil.price = -1 을 막을 방법이 없다
    boolean setPrice(int price) {
        if (price < 0) return false;
        this.price = price;
        return true;
    }

    boolean addStock(int amount) {
        if (amount <= 0) return false;
        stock += amount;
        return true;
    }

    boolean sell(int amount) {
        if (amount <= 0 || amount > stock) return false;
        stock -= amount;
        return true;
    }

    int totalValue() {
        return price * stock;
    }

    // 비교식 자체가 boolean이라 if문 없이 바로 반환할 수 있다
    //   if (stock == 0) return true; else return false; 와 같은 뜻
    boolean isSoldOut() {
        return stock == 0;
    }

    @Override
    public String toString() {
        return name + "(" + price + "원, 재고 " + stock + "개)";
    }
}
