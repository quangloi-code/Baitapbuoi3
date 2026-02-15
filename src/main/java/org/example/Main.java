package org.example;

import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        // Bài tập LAB: Viết trương trình Java thực hiện các bước sau:
        /* Nhập vào tên và điểm của 3 học sinh.
        Lưu tên vào mảng String[], điểm vào mảng double[]
        In ra danh sách học sinh và điểm tương ứng.
        Tính và in ra điểm trung bình của cả lớp.
        In ra học sinh có điểm từ 8 trở lên.*/
        Scanner sc = new Scanner(System.in);
        System.out.println("Nhập thông tin 3 học sinh.");
        String[] name = new String[3];
        double[] diem = new double[3];
        double total = 0;

        for (int i = 0; i < name.length; i++){
            System.out.print("Nhập tên học sinh " + (i + 1) + ":" + " ");
            name[i] = sc.nextLine();
            System.out.print("Nhập điểm:" + " ");
            diem[i] = sc.nextDouble();
            sc.nextLine();

            total = total + diem[i];
            System.out.println();
        }
        System.out.println("Danh sách học sinh: ");
        for (int i = 0; i < name.length; i++) {
            System.out.println(name[i] + " - " + diem[i]);
        }
        double diemTrungBinh = total / name.length;
        System.out.print("Điểm trung bình của cả lớp là: " + diemTrungBinh);
            System.out.println();

        System.out.print("Học sinh có điểm >= 8: ");
        boolean check = false;
        for (int i = 0; i < name.length; i++) {
            if (diem[i] >= 8){
            System.out.print(name[i] + " - " + diem[i]);
            check = true;
            }
    }
        if (!check) {
            System.out.println("Không có học sinh có điểm 8 trở lên.");
        }
    }
}


