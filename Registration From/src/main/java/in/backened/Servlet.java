package in.backened;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.Connection;

import com.mysql.cj.jdbc.Driver;
public class Servlet extends HttpServlet
{
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	String myname=request.getParameter("name1");
	String myemail=request.getParameter("email1");
	String mypassword=request.getParameter("password1");
	try
	{
		Class.forName("com.mysql.cj.jdbc.Driver");
		Object DriverManger;
		Connection con =((Object) DriverManger).n("jdbc:mysql://localhost:3306/yt_demo");
		PreparedStatement ps = con.prepareStatement("insert into register values(?,?,?)");
	}
	catch(Exception e)
	{
		e.printStackTrace();
	}
	}
}
