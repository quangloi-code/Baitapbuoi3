package org.example;

import java.util.Scanner;

public class MangMotChieu {
    public static void main(String[] args){
        /*Đề bài: Viết một trương trình Java.
        Yêu cầu người dùng nhập vào 5 số nguyên từ bàn phím
        Lưu các số này vào mảng một chiều
        Tính tổng của tất cả các phần tử trong mảng
        Tính và in ra số lớn nhất trong mảng*/
        Scanner sc = new Scanner(System.in);
        System.out.println("In kết quả ra màn hình");
        int[] soNguyen = new int[5];
        System.out.println("Nhập số nguyên vào bàn phím: " + " ");
        for (int i = 0; i < 5; i++) {
            soNguyen[i] = sc.nextInt();
        }
        System.out.print("Các số bạn đã nhập là: ");
        for (int i = 0; i < 5; i++){
            System.out.print(soNguyen[i] + " ");
        }
        int tong = 0;
        for (int i = 0; i < soNguyen.length; i++) {
            tong = tong + soNguyen[i];
        }
        System.out.print("Tổng các số là: " + tong);
        int max = soNguyen[0];
        for (int i = 0; i < soNguyen.length; i++){
            if (soNguyen[i] > max);
            max = soNguyen[i];
        }
        System.out.println("Số lớn nhất là: " + max);

    }
}
