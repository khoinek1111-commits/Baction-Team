
public class QuanLyNhanSu {

    public static void main(String[] args) {

        // 1. Tao 4 doi tuong
        GiangVien son = new GiangVien(
                "GV000001", "Nguyen Thanh Son",
                9500000, "TS.", 270
        );

        GiangVien khoa = new GiangVien(
                "GV000002", "Tran Minh Khoa",
                8000000, "ThS.", 300
        );

        NhanVienHanhChinh hoa = new NhanVienHanhChinh(
                "NV000001", "Le Thi Hoa",
                7000000, "Phong Dao Tao"
        );

        NhanVienKyThuat hung = new NhanVienKyThuat(
                "KT000001", "Vo Van Hung",
                6500000, "Mang may tinh", 12
        );

        // 2. Goi hienThiThongTin() cho 4 doi tuong
        System.out.println("--- 1. Thong tin chung (ke thua tu NhanVien) ---");

        son.hienThiThongTin();
        khoa.hienThiThongTin();
        hoa.hienThiThongTin();
        hung.hienThiThongTin();


        // 3. Goi cac phuong thuc rieng
        System.out.println("--- 2. Cong viec rieng ---");

        son.giangDay();
        khoa.giangDay(30);

        hoa.xuLyHoSo();

        hung.baoTri();


        // 4. Tang luong
        System.out.println("--- 3. Tang luong (viet mot lan o NhanVien) ---");

        System.out.println("Tang 5% cho Son: " + son.tangLuong(5));
        System.out.println("Tang 80% cho Khoa: " + khoa.tangLuong(80));

        son.hienThiThongTin();
        khoa.hienThiThongTin();


        // 5. In chuoi ke thua
        System.out.println("--- 4. Chuoi ke thua ---");

        System.out.println(
                son.getClass().getSimpleName()
                        + " -> "
                        + son.getClass().getSuperclass().getSimpleName()
        );
    }
}
