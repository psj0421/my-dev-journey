import java.util.Objects;

/**
 * 04. 상속·다형성·인터페이스 - 직접 작성 문제
 * 실행: java Problem.java
 */
public class Problem {

    // 문제 3. 모든 도형의 넓이 합을 반환하세요. (도형 종류별 if문 금지!)
    static double totalArea(Shape[] shapes) {
        double sum=0;
        for(Shape s : shapes)
            sum+=s.area();
        return sum;
    }

    // 문제 4. Resizable을 구현한 도형이 몇 개인지 반환하세요. (instanceof)
    static int countResizable(Shape[] shapes) {
        int count=0;
        for(Shape s : shapes){
            if(s instanceof Resizable){
                count++;
            }
        }
        return count;
    }

    // 문제 5. Resizable인 도형만 ratio배로 크기를 바꾸세요. (instanceof 패턴 매칭)
    static void resizeAll(Shape[] shapes, double ratio) {

        for(Shape s : shapes){
            if(s instanceof Resizable r){
               r.resize(ratio);
            }
        }

    }

    public static void main(String[] args) {
        Shape c = new Circle(1);
        Shape r = new Rectangle(3, 4);

        check("원 이름", "원", c.getName());
        check("원 넓이 (r=1)", 3.14, round2(c.area()));
        check("사각형 넓이 (3x4)", 12.0, round2(r.area()));
        check("describe (부모 메서드 + 자식 area)", "사각형 넓이: 12.00", r.describe());

        Shape[] shapes = {new Circle(1), new Rectangle(3, 4), new Rectangle(1, 1)};
        check("넓이 합", 16.14, round2(totalArea(shapes)));
        check("Resizable 개수", 2, countResizable(shapes));

        resizeAll(shapes, 2);
        check("크기 2배 후 넓이 합 (원은 그대로)", 55.14, round2(totalArea(shapes)));

        // 🏆 도전: 아래에 Triangle 클래스를 직접 만들고 다음 세 줄의 주석을 푸세요.
        Shape t = new Triangle(4, 5);
        check("삼각형 넓이", 10.0, round2(t.area()));
        check("삼각형 describe", "삼각형 넓이: 10.00", t.describe());

        report();
    }

    static double round2(double value) {
        return Math.round(value * 100) / 100.0;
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

// ===== 주어진 코드 (수정하지 마세요) =====
abstract class Shape {
    private final String name;

    Shape(String name) {
        this.name = name;
    }

    String getName() {
        return name;
    }

    // 자식이 반드시 구현해야 하는 메서드
    abstract double area();

    // 부모가 구현해 둔 메서드: 안에서 부르는 area()는 "실제 객체"의 것이 실행된다
    String describe() {
        return name + " 넓이: " + String.format("%.2f", area());
    }
}

interface Resizable {
    void resize(double ratio); // 자동으로 public abstract
}

// ===== 여기부터 작성 =====

// 문제 1. 원
class Circle extends Shape {
    // TODO: 반지름 필드
    private final double radius;

    Circle(double radius) {
        super("원");
        this.radius=radius;
    }

    @Override
    double area() {
        return radius*radius*Math.PI;
    }
}

// 문제 2. 사각형 (크기 변경 가능)
class Rectangle extends Shape implements Resizable {
    // TODO: 가로, 세로 필드
    private double width;
    private double height;

    Rectangle(double width, double height) {
        super("사각형");
        this.width=width;
        this.height=height;
    }

    @Override
    double area() {
        return width * height;
    }

    @Override
    public void resize(double ratio) { // 생각해 보기: 왜 여기만 public이 필요할까?
        width *=ratio;
        height *=ratio;
    }
}

// 🏆 도전: Triangle 클래스를 여기에 직접 작성
class Triangle extends Shape{
    private final double base;
    private final double hight;

    Triangle(double base, double hight){
        super("삼각형");
        this.base=base;
        this.hight=hight;
    }
    @Override
    double area(){
        return base * hight / 2;
    }
}