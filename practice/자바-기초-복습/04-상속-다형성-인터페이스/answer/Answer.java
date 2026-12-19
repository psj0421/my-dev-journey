import java.util.Objects;

/**
 * 04. 상속·다형성·인터페이스 - 정답
 * 실행: java Answer.java
 */
public class Answer {

    // 문제 3. 다형성: s가 원인지 사각형인지 몰라도 s.area()만 부르면 알아서 맞는 게 실행된다.
    //   새 도형(Triangle)이 생겨도 이 메서드는 한 줄도 안 고쳐도 된다 -> OCP와 연결!
    static double totalArea(Shape[] shapes) {
        double sum = 0;
        for (Shape s : shapes) {
            sum += s.area();
        }
        return sum;
    }

    // 문제 4. instanceof: "이 객체가 ~ 타입으로 볼 수 있나?"
    static int countResizable(Shape[] shapes) {
        int count = 0;
        for (Shape s : shapes) {
            if (s instanceof Resizable) count++;
        }
        return count;
    }

    // 문제 5. 패턴 매칭: 검사와 형변환을 한 번에. 옛날 방식은 ((Resizable) s).resize(ratio);
    static void resizeAll(Shape[] shapes, double ratio) {
        for (Shape s : shapes) {
            if (s instanceof Resizable r) {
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

        Shape t = new Triangle(4, 5);
        check("삼각형 넓이", 10.0, round2(t.area()));
        check("삼각형 describe", "삼각형 넓이: 10.00", t.describe());

        report();
    }

    static double round2(double value) {
        return Math.round(value * 100) / 100.0;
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

abstract class Shape {
    private final String name;

    Shape(String name) {
        this.name = name;
    }

    String getName() {
        return name;
    }

    abstract double area();

    String describe() {
        return name + " 넓이: " + String.format("%.2f", area());
    }
}

interface Resizable {
    void resize(double ratio);
}

class Circle extends Shape {
    private final double radius;

    Circle(double radius) {
        super("원"); // 부모 생성자가 먼저! (첫 줄)
        this.radius = radius;
    }

    @Override
    double area() {
        return Math.PI * radius * radius;
    }
}

class Rectangle extends Shape implements Resizable {
    private double width;   // resize로 바뀌니까 final 아님
    private double height;

    Rectangle(double width, double height) {
        super("사각형");
        this.width = width;
        this.height = height;
    }

    @Override
    double area() {
        return width * height;
    }

    // 인터페이스 메서드는 자동으로 public이라서, 구현할 때도 public이어야 한다
    // (부모보다 접근 범위를 좁힐 수 없음)
    @Override
    public void resize(double ratio) {
        width *= ratio;
        height *= ratio;
    }
}

// 도전: 틀 없이 직접 만든 삼각형
class Triangle extends Shape {
    private final double base;
    private final double height;

    Triangle(double base, double height) {
        super("삼각형");
        this.base = base;
        this.height = height;
    }

    @Override
    double area() {
        return base * height / 2;
    }
}
