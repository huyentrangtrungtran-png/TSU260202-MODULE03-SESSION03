
import java.util.Scanner;

public class QuanLyLuong {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Các biến tích lũy dữ liệu toàn cục
        int tongSoNhanVien = 0;
        double tongLuong = 0;
        double luongCaoNhat = -1;
        double luongThapNhat = 500000001; // Lớn hơn mức trần 500 triệu để tìm min chính xác
        double tongTienThuong = 0;

        while (true) {
            // Hiển thị menu lựa chọn
            System.out.println("\n***************MENU NHẬP LƯƠNG***************");
            System.out.println("1. Nhập lương nhân viên");
            System.out.println("2. Hiển thị thống kê");
            System.out.println("3. Tính tổng số tiền thưởng cho nhân viên");
            System.out.println("4. Thoát");
            System.out.print("Lựa chọn của bạn: ");

            int luaChon = scanner.nextInt();

            switch (luaChon) {
                case 1:
                    System.out.println("\n--- NHẬP LƯƠNG NHÂN VIÊN (Nhập -1 để dừng) ---");
                    while (true) {
                        System.out.print("Nhập lương nhân viên (VND): ");
                        double luong = scanner.nextDouble();

                        // Nếu nhập -1 thì kết thúc quá trình nhập
                        if (luong == -1) {
                            System.out.println("Đã hoàn thành lượt nhập lương.");
                            break;
                        }

                        // Lương phải có giá trị từ 0 đến 500 triệu (500,000,000)
                        if (luong < 0 || luong > 500000000) {
                            System.out.println("Cảnh báo: Lương phải nằm trong khoảng từ 0 đến 500,000,000 VND. Vui lòng nhập lại!");
                            continue;
                        }

                        // Phân loại lương nhân viên
                        String phanLoai = "";
                        if (luong < 5000000) {
                            phanLoai = "Thu nhập thấp";
                        } else if (luong >= 5000000 && luong <= 15000000) {
                            phanLoai = "Thu nhập trung bình";
                        } else if (luong > 15000000 && luong <= 50000000) {
                            phanLoai = "Thu nhập khá";
                        } else {
                            phanLoai = "Thu nhập cao";
                        }
                        System.out.println("-> Phân loại: " + phanLoai);

                        // Tính toán tiền thưởng tương ứng của nhân viên này để tích lũy
                        double thuong = 0;
                        if (luong >= 0 && luong < 5000000) {
                            thuong = luong * 0.05;
                        } else if (luong >= 5000000 && luong <= 15000000) {
                            thuong = luong * 0.10;
                        } else if (luong > 15000000 && luong <= 50000000) {
                            thuong = luong * 0.15;
                        } else if (luong > 50000000 && luong <= 100000000) {
                            thuong = luong * 0.20;
                        } else if (luong > 100000000) {
                            thuong = luong * 0.25;
                        }

                        // Cập nhật các số liệu thống kê tổng hợp
                        tongSoNhanVien++;
                        tongLuong += luong;
                        tongTienThuong += thuong;

                        if (luong > luongCaoNhat) {
                            luongCaoNhat = luong;
                        }
                        if (luong < luongThapNhat) {
                            luongThapNhat = luong;
                        }
                    }
                    break;

                case 2:
                    System.out.println("\n--- THỐNG KÊ LƯƠNG NHÂN VIÊN ---");
                    // Nếu chưa có nhân viên nào, hiển thị thông báo “Chưa có dữ liệu”
                    if (tongSoNhanVien == 0) {
                        System.out.println("Chưa có dữ liệu");
                    } else {
                        double luongTrungBinh = tongLuong / tongSoNhanVien;
                        System.out.println("Số nhân viên đã nhập: " + tongSoNhanVien);
                        System.out.printf("Lương trung bình:     %,.0f VND\n", luongTrungBinh);
                        System.out.printf("Lương cao nhất:       %,.0f VND\n", luongCaoNhat);
                        System.out.printf("Lương thấp nhất:      %,.0f VND\n", luongThapNhat);
                        System.out.printf("Tổng tiền lương:      %,.0f VND\n", tongLuong);
                    }
                    break;

                case 3:
                    System.out.println("\n--- TỔNG SỐ TIỀN THƯỞNG ---");
                    if (tongSoNhanVien == 0) {
                        System.out.println("Chưa có dữ liệu nhân viên để tính thưởng.");
                    } else {
                        // Hiển thị tổng số tiền thưởng tích lũy cho toàn bộ nhân viên
                        System.out.printf("Tổng số tiền thưởng cho nhân viên: %,.0f VND\n", tongTienThuong);
                    }
                    break;

                case 4:
                    System.out.println("Đang thoát chương trình quản lý lương. Tạm biệt!");
                    scanner.close();
                    System.exit(0);
                    break;

                default:
                    System.out.println("Lựa chọn không hợp lệ. Vui lòng chọn từ 1 đến 4!");
                    break;
            }
        }
    }
}


