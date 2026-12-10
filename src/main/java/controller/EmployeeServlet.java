package controller;

import java.io.IOException;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.Department;
import model.Employee;
import repository.EmployeeDAO;
import repository.departmentDAO;

/**
 * Servlet implementation class EmployeeServlet
 */
@WebServlet("/EmployeeServlet")
public class EmployeeServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	/**
	 * Default constructor.
	 */
	public EmployeeServlet() {
		// TODO Auto-generated constructor stub
	}

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse
	 *      response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		List<Department> departments;
		try {
			departments = departmentDAO.getAllDepartments();
			System.out.println("Department count: " + departments.size());
			for (Department dept : departments) {
				System.out.println(dept.getId() + " - " + dept.getName());
			}
			request.setAttribute("departments", departments);
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			request.setAttribute("departments", new ArrayList<Department>());
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			request.setAttribute("departments", new ArrayList<Department>());
		}

		request.getRequestDispatcher("/add.jsp").forward(request, response);
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse
	 *      response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		String name = request.getParameter("name");
		String dob = request.getParameter("dob");
		String position = request.getParameter("position");
		String departmentIdValue = request.getParameter("departmentId");

		try {
			int departmentId = Integer.parseInt(departmentIdValue);

			List<Department> departments = departmentDAO.getAllDepartments();
			String departmentName = null;
			for (Department dept : departments) {
				if (dept.getId() == departmentId) {
					departmentName = dept.getName();
					break;
				}
			}

			if (departmentName == null) {
				request.setAttribute("error", "Please select a valid department.");
				request.setAttribute("departments", departments);
				request.getRequestDispatcher("/add.jsp").forward(request, response);
				return;
			}

			Employee emp = new Employee();

			emp.setName(name);
			emp.setDob(dob);
			emp.setPosition(position);
			emp.setDepartmentId(departmentId);
			emp.setDepartment(departmentName);

			EmployeeDAO.addEmployee(emp);
			response.sendRedirect(request.getContextPath() + "/listEmployee");
			return;

		} catch (NumberFormatException e) {
			request.setAttribute("error", "Please select a department.");
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		try {
			request.setAttribute("departments", departmentDAO.getAllDepartments());
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		request.getRequestDispatcher("/add.jsp").forward(request, response);
	}

}
