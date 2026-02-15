package org.example;

import java.util.Scanner;

public class XuLyDuLieu {
    public static void main(String[] args){
                Scanner sc = new Scanner(System.in);
                Scanner scanner = new Scanner(System.in);
                double tongDiem = 0;
                int soLuong = 0;
                double diem;
                System.out.println("Nhập điểm (từ 0 đến 10, nhập -1 để dừng).");
                do {
                    System.out.print("Nhập điểm: ");
                    diem = scanner.nextDouble();
                    if (diem == -1) {
                        break;
                    }
                    if (diem < 0 || diem > 10) {
                        System.out.println("Điểm không hợp lệ. Nhập lại.");
                        continue;
                    }
                    tongDiem = tongDiem + diem;
                    soLuong++;
                } while (true);
                if (soLuong > 0) {
                    double diemTrungBinh = tongDiem / soLuong;
                    System.out.println("Kết quả:");
                    System.out.println("Tổng số điểm hợp lệ: " + soLuong);
                    System.out.println("Tổng điểm: " + tongDiem);
                    System.out.printf("Điểm trung bình: %.2f\n", diemTrungBinh);
                } else {
                    System.out.println("Không có điểm hợp lệ nào được nhập.");
                }
                System.out.println();

                System.out.println("=====Chức năng 2===== ");
                System.out.println();
                while (true) {
                    System.out.println("=====MENU=====");
                    System.out.println("1.Tính điểm trung bình. ");
                    System.out.println("2.Phân loại học lực. ");
                    System.out.println("3.Thoát trương trình. ");
                    System.out.println("=================");
                    System.out.println();
                    System.out.print("Nhập lựa chọn của bạn: ");
                    System.out.println();
                    int luaChon = sc.nextInt();
                    double diemTrungBinh2 = 0;

                    if (luaChon == -1) {
                        break;
                    }

                    switch (luaChon) {
                        case 1:
                            do {
                                System.out.println("Nhập điểm: ");
                                diem = sc.nextDouble();

                                if (diem == -2) {
                                    break;
                                }
                                if (diem > 10 || diem < 0) {
                                    System.out.println("Điểm không hợp lệ. Nhập lại. ");
                                    continue;
                                }
                                tongDiem += diem;
                                soLuong++;
                                diemTrungBinh2 = tongDiem / soLuong;

                                while(true);
                                if (soLuong > 0) {
                                    double diemTrungBinh = tongDiem / soLuong;
                                    System.out.println();
                                    System.out.println("=====Kết quả=====");
                                    System.out.println("Số các điểm đã nhập: " + soLuong);
                                    System.out.println("Tổng các điểm đã nhập: " + tongDiem);
                                    System.out.println("Kết quả trung bình là: " + diemTrungBinh2);
                                } else {
                                    System.out.println("Không có điểm hợp lệ nào được nhận.");
                                }
                                System.out.println();
                            }
                            return;


                        case 2:
                            System.out.println("Kết quả trung bình là: " + diemTrungBinh2);
                            if (diemTrungBinh2 >= 0 && diemTrungBinh2 < 5) {
                                System.out.println("Dưới 5:" + " " +"Yếu ");
                            }
                            else if (diemTrungBinh2 >= 5 && diemTrungBinh2 < 6.5) {
                                System.out.println("5 - Dưới 6.5: " + " " + "Trung bình ");
                            }
                            else if (diemTrungBinh2 >= 6.5 && diemTrungBinh2 < 8) {
                                System.out.println("6.5 - Dưới 8: " + " " + "Khá ");
                            }
                            else if (diemTrungBinh2 >= 8 && diemTrungBinh2 < 9) {
                                System.out.println("8 - Dưới 9: " + " " + "Giỏi ");
                            }
                            else if (diemTrungBinh2 >= 9 && diemTrungBinh2 < 10) {
                                System.out.println("9 - 10: " + " " + "Xuất sắc ");
                            }
                            return;

                        case 3:
                            if (luaChon == 3) {
                                System.out.println("Cảm ơn bạn đã sử dụng trương trình.");
                                return;
                            } else {
                                break;
                            }

                    }
                }
            }
        }