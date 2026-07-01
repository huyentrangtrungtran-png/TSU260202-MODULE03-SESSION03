import java.util.Scanner;

public class QuanLyDiem {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Biến lưu trữ số liệu thống kê tổng hợp
        int tongSoHocVien = 0;
        double tongDiem = 0;
        double diemCaoNhat = -1;
        double diemThapNhat = 11;

        while (true) {
            // Hiển thị menu lựa chọn
            System.out.println("\n***************MENU NHẬP ĐIỂM***************");
            System.out.println("1. Nhập điểm học viên");
            System.out.println("2. Hiển thị thống kê");
            System.out.println("3. Thoát");
            System.out.print("Lựa chọn của bạn: ");

            int luaChon = scanner.nextInt();

            switch (luaChon) {
                case 1:
                    System.out.println("\n--- NHẬP ĐIỂM HỌC VIÊN (Nhập -1 để dừng) ---");
                    while (true) {
                        System.out.print("Nhập điểm học viên tiếp theo: ");
                        double diem = scanner.nextDouble();

                        // Nếu nhập -1 thì kết thúc quá trình nhập
                        if (diem == -1) {
                            System.out.println("Đã hoàn thành lượt nhập điểm.");
                            break;
                        }

                        // Nếu nhập sai (ngoài khoảng 0-10), in cảnh báo và yêu cầu nhập lại
                        if (diem < 0 || diem > 10) {
                            System.out.println("Cảnh báo: Điểm phải nằm trong khoảng từ 0 đến 10. Vui lòng nhập lại!");
                            continue;
                        }

                        // Mỗi điểm nhập xong, in ra xếp loại học lực
                        String xepLoai = "";
                        if (diem >= 0 && diem < 5) {
                            xepLoai = "Yếu";
                        } else if (diem >= 5 && diem < 7) {
                            xepLoai = "Trung Bình";
                        } else if (diem >= 7 && diem < 8) {
                            xepLoai = "Khá";
                        } else if (diem >= 8 && diem < 9) {
                            xepLoai = "Giỏi";
                        } else if (diem >= 9 && diem <= 10) {
                            xepLoai = "Xuất sắc";
                        }
                        System.out.println("-> Xếp loại học lực: " + xepLoai);

                        // Cập nhật số liệu tính toán tích lũy
                        tongSoHocVien++;
                        tongDiem += diem;

                        if (diem > diemCaoNhat) {
                            diemCaoNhat = diem;
                        }
                        if (diem < diemThapNhat) {
                            diemThapNhat = diem;
                        }
                    }
                    break;

                case 2:
                    System.out.println("\n--- KẾT QUẢ THỐNG KÊ ---");
                    // Nếu chưa có học viên nào, hiển thị thông báo “Chưa có dữ liệu”
                    if (tongSoHocVien == 0) {
                        System.out.println("Chưa có dữ liệu");
                    } else {
                        // Ngược lại, in ra các thông tin thống kê dữ liệu
                        double diemTrungBinh = tongDiem / tongSoHocVien;
                        System.out.println("Số học viên đã nhập: " + tongSoHocVien);
                        System.out.printf("Điểm trung bình:     %,.2f\n", diemTrungBinh);
                        System.out.printf("Điểm cao nhất:       %,.1f\n", diemCaoNhat);
                        System.out.printf("Điểm thấp nhất:      %,.1f\n", diemThapNhat);
                    }
                    break;

                case 3:
                    // In thông báo kết thúc và thoát chương trình
                    System.out.println("Cảm ơn bạn đã sử dụng chương trình. Tạm biệt!");
                    scanner.close();
                    System.exit(0);
                    break;

                default:
                    System.out.println("Lựa chọn không hợp lệ. Vui lòng chọn từ 1 đến 3!");
                    break;
            }
        }
    }
}
