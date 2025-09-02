package iuh.fit.is;

import java.util.Scanner;

/**
 * @description: Bài tập
 * @author:  Lê Nguyễn Quốc Khánh
 * @version: 1.0
 * @created: 29-Aug-2025
 */
public class TestRectangle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhập chiều dài: ");
        double length = sc.nextDouble();
        System.out.print("Nhập chiều rộng: ");
        double width = sc.nextDouble();

        try {
            Ractangle r = new Ractangle(length, width);
            System.out.println("Chu vi: " + r.getPerimeter());
            System.out.println("Diện tích: " + r.getArea());
            System.out.println("Biểu diễn: " + r.toString());
        } catch (IllegalArgumentException ex) {
            System.err.println("Lỗi: " + ex.getMessage());
        } finally {
            sc.close();
        }
    }
}
