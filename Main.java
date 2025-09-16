package OOP2;

import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        StudentDAO dao = new StudentDAO();

        while (true) {
            System.out.println("\n===== MENU =====");
            System.out.println("1. Thêm SV");
            System.out.println("2. Xóa SV");
            System.out.println("3. Sửa điểm SV");
            System.out.println("4. In toàn bộ SV");
            System.out.println("5. In SV theo lớp");
            System.out.println("6. In SV theo ngành");
            System.out.println("7. In SV sắp xếp theo điểm");
            System.out.println("8. In SV sinh trong tháng");
            System.out.println("0. Thoát");
            System.out.print("Chọn: ");
            int chon = sc.nextInt(); sc.nextLine();

            switch (chon) {
                case 1:
                    System.out.print("Mã SV: ");
                    String ma = sc.nextLine();
                    System.out.print("Họ tên: ");
                    String ten = sc.nextLine();
                    System.out.print("Ngày sinh (yyyy-MM-dd): ");
                    String ns = sc.nextLine();
                    System.out.print("Ngành (CNTT/KTPM): ");
                    String ng = sc.nextLine();
                    System.out.print("Điểm TB: ");
                    double d = sc.nextDouble(); sc.nextLine();
                    System.out.print("Lớp: ");
                    String lop = sc.nextLine();
                    dao.add(new Student2(ma, ten, ns, ng, d, lop));
                    break;
                case 2:
                    System.out.print("Mã SV cần xóa: ");
                    dao.delete(sc.nextLine());
                    break;
                case 3:
                    System.out.print("Mã SV cần sửa: ");
                    String ma2 = sc.nextLine();
                    System.out.print("Điểm mới: ");
                    dao.update(ma2, sc.nextDouble());
                    break;
                case 4:
                    dao.getAll(null).forEach(s -> 
                        System.out.println(s.getMaSV()+" - "+s.getHoTen()+" - "+s.getLop()+" - "+s.getDiemTB()));
                    break;
                case 5:
                    System.out.print("Lớp: ");
                    String lop2 = sc.nextLine();
                    dao.getAll("WHERE lop='"+lop2+"'").forEach(s -> 
                        System.out.println(s.getMaSV()+" - "+s.getHoTen()));
                    break;
                case 6:
                    System.out.print("Ngành: ");
                    String ng2 = sc.nextLine();
                    dao.getAll("WHERE nganh='"+ng2+"'").forEach(s -> 
                        System.out.println(s.getMaSV()+" - "+s.getHoTen()));
                    break;
                case 7:
                    dao.getAll("ORDER BY diemTB DESC").forEach(s -> 
                        System.out.println(s.getMaSV()+" - "+s.getHoTen()+" - "+s.getDiemTB()));
                    break;
                case 8:
                    System.out.print("Nhập tháng (1-12): ");
                    int th = sc.nextInt();
                    dao.getAll("WHERE MONTH(ngaySinh)="+th).forEach(s -> 
                        System.out.println(s.getMaSV()+" - "+s.getHoTen()+" - "+s.getNgaySinh()));
                    break;
                case 0: return;
            }
        }
    }
}

