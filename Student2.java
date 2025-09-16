package OOP2;

import java.time.LocalDate;
import java.time.Period;
import java.time.format.DateTimeFormatter;

public class Student2 {
    private String maSV;
    private String hoTen;
    private String ngaySinh; // lưu dạng String yyyy-MM-dd
    private String nganh;
    private double diemTB;
    private String lop;

    public Student2(String maSV, String hoTen, String ngaySinh, String nganh, double diemTB, String lop) {
        this.maSV = validateMaSV(maSV, nganh);
        this.hoTen = chuanHoaTen(hoTen);
        this.ngaySinh = validateNgaySinh(ngaySinh);
        this.nganh = validateNganh(nganh);
        this.diemTB = validateDiem(diemTB);
        this.lop = lop;
    }

    // --- VALIDATION ---
    private String validateMaSV(String maSV, String nganh) {
        if (!maSV.matches("\\d{10}")) {
            throw new IllegalArgumentException("Mã SV phải là 10 chữ số!");
        }
        if (nganh.equals("CNTT") && !maSV.startsWith("455105")) {
            throw new IllegalArgumentException("Mã SV ngành CNTT phải bắt đầu bằng 455105xxxx");
        }
        if (nganh.equals("KTPM") && !maSV.startsWith("455109")) {
            throw new IllegalArgumentException("Mã SV ngành KTPM phải bắt đầu bằng 455109xxxx");
        }
        return maSV;
    }

    private String validateNgaySinh(String ngaySinh) {
        try {
            LocalDate birth = LocalDate.parse(ngaySinh, DateTimeFormatter.ofPattern("yyyy-MM-dd"));
            int age = Period.between(birth, LocalDate.now()).getYears();
            if (age < 15 || age > 110) {
                throw new IllegalArgumentException("Tuổi sinh viên phải từ 15 đến 110!");
            }
            return ngaySinh;
        } catch (Exception e) {
            throw new IllegalArgumentException("Ngày sinh không hợp lệ, định dạng yyyy-MM-dd!");
        }
    }

    private String validateNganh(String nganh) {
        if (!nganh.equals("CNTT") && !nganh.equals("KTPM")) {
            throw new IllegalArgumentException("Ngành phải là CNTT hoặc KTPM!");
        }
        return nganh;
    }

    private double validateDiem(double diem) {
        if (diem < 0.0 || diem > 10.0) {
            throw new IllegalArgumentException("Điểm trung bình phải trong đoạn [0.0, 10.0]!");
        }
        return diem;
    }

    // chuẩn hóa tên: viết hoa chữ cái đầu
    private String chuanHoaTen(String ten) {
        ten = ten.trim().toLowerCase();
        String[] arr = ten.split("\\s+");
        StringBuilder sb = new StringBuilder();
        for (String w : arr) {
            sb.append(Character.toUpperCase(w.charAt(0)))
              .append(w.substring(1)).append(" ");
        }
        return sb.toString().trim();
    }

    // getter
    public String getMaSV() { return maSV; }
    public String getHoTen() { return hoTen; }
    public String getNgaySinh() { return ngaySinh; }
    public String getNganh() { return nganh; }
    public double getDiemTB() { return diemTB; }
    public String getLop() { return lop; }

    @Override
    public String toString() {
        return maSV + " - " + hoTen + " - " + ngaySinh + " - " + nganh + " - " + diemTB + " - " + lop;
    }
}
