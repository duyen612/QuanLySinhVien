package OOP2; 


import java.sql.*; 
import java.util.*; 
import java.sql.*; 
import java.util.ArrayList; 
import java.util.List; 

public class StudentDAO { 
	public void add(Student2 s) { 
		String sql = "INSERT INTO students VALUES (?,?,?,?,?,?)"; 
		try (Connection c = DBConnection.getConnection(); 
				PreparedStatement ps = c.prepareStatement(sql)) { 
					ps.setString(1, s.getMaSV()); 
					ps.setString(2, s.getHoTen()); 
					ps.setString(3, s.getNgaySinh()); 
					ps.setString(4, s.getNganh()); 
					ps.setDouble(5, s.getDiemTB()); 
					ps.setString(6, s.getLop()); 
					ps.executeUpdate(); 
					System.out.println("Thêm thành công!"); 
					} 
		catch (Exception e) { 
			e.printStackTrace(); 
		}
	} 
	public void delete(String maSV) { 
		String sql = "DELETE FROM students WHERE maSV=?"; 
		try (Connection c = DBConnection.getConnection(); 
				PreparedStatement ps = c.prepareStatement(sql)) { 
					ps.setString(1, maSV); ps.executeUpdate(); 
					System.out.println("Xóa thành công!"); 
				} 
		catch (Exception e) { 
			e.printStackTrace(); 
		}
	} 
	public void update(String maSV, double diemMoi) { 
		String sql = "UPDATE students SET diemTB=? WHERE maSV=?"; 
		try (Connection c = DBConnection.getConnection(); 
				PreparedStatement ps = c.prepareStatement(sql)) { 
					ps.setDouble(1, diemMoi); 
					ps.setString(2, maSV); 
					ps.executeUpdate(); 
					System.out.println("Cập nhật thành công!"); 
		} 
		catch (Exception e) { 
			e.printStackTrace(); 
		} 
	} 
	public List<Student2> getAll(String condition) { 
		List<Student2> list = new ArrayList<>(); 
		String sql = "SELECT * FROM students " + (condition == null ? "" : condition); 
		try (Connection c = DBConnection.getConnection(); 
				Statement st = c.createStatement(); 
				ResultSet rs = st.executeQuery(sql)) { 
					while (rs.next()) { 
						Student2 s = new Student2( rs.getString("maSV"), 
								rs.getString("hoTen"), rs.getString("ngaySinh"), 
								rs.getString("nganh"), rs.getDouble("diemTB"), 
								rs.getString("lop") ); list.add(s); 
					} 
		} 
		catch (Exception e) { 
			e.printStackTrace(); 
		} 
		return list; 
		}
	}