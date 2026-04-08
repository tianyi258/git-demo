import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("请输入三角形的三条边长：");
        double a = scanner.nextDouble();
        double b = scanner.nextDouble();
        double c = scanner.nextDouble();

        final double EPSILON = 1e-9;

        // 检查边长是否为正
        if (a <= 0 || b <= 0 || c <= 0) {
            System.out.println("不构成三角形（边长必须为正数）");
            return;
        }

        // 检查三角形条件
        boolean isTriangle = (a + b > c) && (a + c > b) && (b + c > a);
        if (!isTriangle) {
            System.out.println("不构成三角形");
            return;
        }

        // 判断三角形类型
        String type;
        boolean isEquilateral = Math.abs(a - b) < EPSILON
                && Math.abs(b - c) < EPSILON;
        boolean isIsosceles = Math.abs(a - b) < EPSILON
                || Math.abs(a - c) < EPSILON
                || Math.abs(b - c) <  EPSILON;

        if (isEquilateral) {
            type = "等边三角形";
        } else if (isIsosceles) {
            type = "等腰三角形";
        } else {
            type = "一般三角形";
        }

        // 计算周长
        double perimeter = a + b + c;
        System.out.printf("该三角形是%s，周长为%f\n", type, perimeter);
        System.out.println("hello word!");
        System.out.println("hello git");
        System.out.println("hello git1");
        System.out.println("main git ");
        System.out.println("hot_fix git");
    }
}