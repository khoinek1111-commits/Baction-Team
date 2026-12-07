
public class NhanVienHanhChinh extends NhanVien {

    private String phongBan;

    public NhanVienHanhChinh(String maNhanVien, String hoTen,
                             double luongCoBan, String phongBan) {

        super(maNhanVien, hoTen, luongCoBan);

        this.phongBan = phongBan;
    }

    public void xuLyHoSo() {
        System.out.println(hoTen + " xu ly ho so");
    }

    public String getPhongBan() {
        return phongBan;
    }

    //public String xuLyHoSo() {
        //return getHoTen() + " xu ly ho so tai " + phongBan;
    //}

    public boolean chuyenPhongBan(String phongMoi) {

        if (phongMoi == null || phongMoi.trim().isEmpty()) {
            return false;
        }

        phongBan = phongMoi;

        return true;
    }
}

