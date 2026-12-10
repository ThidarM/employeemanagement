package repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import model.Department;

public class departmentDAO {
	
	public static List<Department> getAllDepartments() throws ClassNotFoundException, SQLException{
		List<Department> departments=new ArrayList<Department>();
		String sql="select * from department";
		
		Connection con=DBConnection.myConnection();
		try {
			PreparedStatement ps=con.prepareStatement(sql);
			ResultSet rs=ps.executeQuery();
			
			while(rs.next()) {
				Department dept=new Department();
				dept.setId(rs.getInt("id"));
				dept.setName(rs.getString("name"));
				dept.setDescription(rs.getString("description"));
				departments.add(dept);
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			throw e;
		}
		 return departments;	
	}
}
