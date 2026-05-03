import java.util.ArrayList;
import java.util.List;
public class KhachHangService {
    public List<KhachHang> danhSachKH;
    public KhachHangService() {
        danhSachKH = new ArrayList<>();
    }

    // Thêm khách hàng
    public void themKH(KhachHang kh) {
        for (KhachHang k : danhSachKH) {
            if (k.maKH.equals(kh.maKH)) {
                System.out.println("Khách hàng đã tồn tại!");
                return;
            }
        }
        danhSachKH.add(kh);
        System.out.println("Thêm khách hàng thành công!");
    }

    // Sửa khách hàng
    public void suaKH(String maKH, KhachHang kh) {
        for (int i = 0; i < danhSachKH.size(); i++) {
            if (danhSachKH.get(i).maKH.equals(maKH)) {
                danhSachKH.set(i, kh);
                System.out.println("Sửa khách hàng thành công!");
                return;
            }
        }
        System.out.println("Không tìm thấy khách hàng!");
    }

    // Xóa khách hàng
    public void xoaKH(String maKH) {
        for (KhachHang k : danhSachKH) {
            if (k.maKH.equals(maKH)) {
                danhSachKH.remove(k);
                System.out.println("Xóa khách hàng thành công!");
                return;
            }
        }
        System.out.println("Không tìm thấy khách hàng!");
    }

    // Tìm khách hàng theo từ khóa (tên hoặc sdt hoặc CCCD)
    public List<KhachHang> timKH(String tuKhoa) {
        List<KhachHang> ketQua = new ArrayList<>();
        for (KhachHang k : danhSachKH) {
            if (k.tenKH.contains(tuKhoa) ||
                k.sdt.contains(tuKhoa) ||
                k.cccd.contains(tuKhoa)) {
                ketQua.add(k);
            }
        }
        return ketQua;
    }
}
