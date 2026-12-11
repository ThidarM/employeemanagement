package controller;

import java.io.IOException;
import java.sql.SQLException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.Employee;
import repository.EmployeeDAO;
import repository.departmentDAO;

/**
 * Servlet implementation class EditServlet
 */
@WebServlet("/EditServlet")
public class EditServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	/**
	 * @see HttpServlet#HttpServlet()
	 */
	public EditServlet() {
		super();
		// TODO Auto-generated constructor stub
	}

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse
	 *      response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		int id = Integer.parseInt(request.getParameter("id"));

		EmployeeDAO repo = new EmployeeDAO();

		try {
			Employee emp = repo.getByEmployeeId(id);

			if(emp != null) {

			    request.setAttribute("emp", emp);
			    request.setAttribute("departments", departmentDAO.getAllDepartments());

			    request.getRequestDispatcher("/edit.jsp")
			           .forward(request, response);

			} else {

			    response.sendRedirect(
			        request.getContextPath() + "/listEmployee"
			    );

			    return;
			}
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse
	 *      response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		int id = Integer.parseInt(request.getParameter("id"));
		String name = request.getParameter("name");
		String dob = request.getParameter("dob");
		String position = request.getParameter("position");
		int departmentId = Integer.parseInt(request.getParameter("departmentId"));

		Employee emp = new Employee();

		emp.setId(id);
		emp.setName(name);
		emp.setDob(dob);
		emp.setPosition(position);
		emp.setDepartmentId(departmentId);

		EmployeeDAO repo = new EmployeeDAO();

		try {
			boolean result = repo.updateEmployee(emp);

			if(result) {

			    response.sendRedirect(
			        request.getContextPath() + "/listEmployee"
			    );

			    return;

			} else {

			    request.setAttribute("emp", emp);

			    request.setAttribute("error",
			        "Employee update failed!");

			    request.getRequestDispatcher("/edit.jsp")
			           .forward(request, response);

			    return;
			}

		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}

}
