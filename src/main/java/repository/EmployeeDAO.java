package repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import model.Employee;

public class EmployeeDAO {

	public static void addEmployee(Employee employee) throws ClassNotFoundException, SQLException {
		String sql = "insert into employee(name,dob,position,department)\r\n" + "values(?,?,?,?)";

		Connection con;
		try {
			con = DBConnection.myConnection();
			PreparedStatement ps = con.prepareStatement(sql);
			ps.setString(1, employee.getName());
			ps.setString(2, employee.getDob());
			ps.setString(3, employee.getPosition());
			ps.setString(4, employee.getDepartment());

			int row = ps.executeUpdate();
			System.out.println("Data add successful!");
			if (row > 0) {
				System.out.println("Insert data successful");
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			throw e;
		}
	}

	public List<Employee> getEmployee() throws SQLException, ClassNotFoundException {
		List<Employee> employees = new ArrayList<Employee>();
		String sql = "select * from employee";

		Connection con = DBConnection.myConnection();
		PreparedStatement ps = con.prepareStatement(sql);
		ResultSet rs = ps.executeQuery();
		while (rs.next()) {
			Employee emp = new Employee();
			emp.setId(rs.getInt("id"));
			emp.setName(rs.getString("name"));
			emp.setDob(rs.getString("dob"));
			emp.setPosition(rs.getString("position"));
			emp.setDepartment(rs.getString("department"));
			employees.add(emp);
		}
		return employees;
	}

	public static Employee getByEmployeeId(int id) throws ClassNotFoundException, SQLException {
		Employee emp = null;

		String sql = "select * from employee where id=?";

		Connection con = DBConnection.myConnection();
		PreparedStatement ps = con.prepareStatement(sql);

		ps.setInt(1, id);

		ResultSet rs = ps.executeQuery();

		while (rs.next()) {
			emp = new Employee();
			emp.setId(rs.getInt("id"));
			emp.setName(rs.getString("name"));
			emp.setDob(rs.getString("dob"));
			emp.setPosition(rs.getString("position"));
			emp.setDepartment(rs.getString("department"));
		}

		return emp;

	}

	public static boolean updateEmployee(Employee emp) throws ClassNotFoundException, SQLException {
		String sql = "update employee set name=?,dob=?,position=?,department=? " + "where id=?";
		int row = 0;
		Connection con = DBConnection.myConnection();
		PreparedStatement ps = con.prepareStatement(sql);

		ps.setString(1, emp.getName());
		ps.setString(2, emp.getDob());
		ps.setString(3, emp.getPosition());
		ps.setString(4, emp.getDepartment());
		ps.setInt(5, emp.getId());
		row = ps.executeUpdate();
		if (row > 0) {
			System.out.println("Update data successfully");
			return true;
		} else {
			System.out.println("Employee ID not found!");
			return false;
		}
	}

	public static boolean deleteEmployee(int id) throws ClassNotFoundException, SQLException {

		String sql = "DELETE FROM employee WHERE id=?";

		Connection con = DBConnection.myConnection();
		PreparedStatement ps = con.prepareStatement(sql);

		ps.setInt(1, id);

		int row = ps.executeUpdate();

		return row > 0;
	}
}
