import java.util.Scanner;

public class HDSieuThi {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // 1. Nhập thông tin từ người dùng
        System.out.print("Nhập tên khách hàng: ");
        String tenKhachHang = scanner.nextLine();

        System.out.print("Nhập tên sản phẩm: ");
        String tenSanPham = scanner.nextLine();

        System.out.print("Nhập giá sản phẩm: ");
        double giaSanPham = scanner.nextDouble();

        System.out.print("Nhập số lượng mua: ");
        int soLuong = scanner.nextInt();

        System.out.print("Có thẻ thành viên không? (true/false): ");
        boolean laThanhVien = scanner.nextBoolean();

        // 2. Thực hiện các tính toán toán học
        double thanhTien = giaSanPham * soLuong;

        // Giảm giá 10% nếu là thành viên
        double giamGia = 0;
        if (laThanhVien) {
            giamGia = thanhTien * 0.10;
        }

        // Tính tiền VAT 8% dựa trên số tiền sau khi đã trừ giảm giá
        double tienVat = (thanhTien - giamGia) * 0.08;

        // Tổng tiền thanh toán cuối cùng
        double tongThanhToan = thanhTien - giamGia + tienVat;

        // 3. In thông tin hóa đơn theo định dạng rõ ràng
        System.out.println("\n==========================================");
        System.out.println("            HÓA ĐƠN BÁN HÀNG              ");
        System.out.println("==========================================");
        System.out.printf("Khách hàng:      %s\n", tenKhachHang);
        System.out.printf("Sản phẩm:        %s\n", tenSanPham);
        System.out.printf("Số lượng:        %d\n", soLuong);
        System.out.printf("Đơn giá:         %,.2f\n", giaSanPham);
        System.out.println("------------------------------------------");
        System.out.printf("Thành tiền:      %,.2f\n", thanhTien);
        System.out.printf("Giảm giá:        -%,.2f\n", giamGia);
        System.out.printf("Tiền VAT (8%%):   +%,.2f\n", tienVat);
        System.out.println("------------------------------------------");
        System.out.printf("TỔNG THANH TOÁN: %,.2f\n", tongThanhToan);
        System.out.println("==========================================");

        scanner.close();
    }
}
