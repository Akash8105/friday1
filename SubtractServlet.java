import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/subtract")
public class SubtractServlet extends HttpServlet {

	protected void doPost(HttpServletRequest request,HttpServletResponse Response) throws ServletException, IOException{
		int n1=Integer.parseInt(request.getParameter("num1"));
		int n2=Integer.parseInt(request.getParameter("num2"));
		
		int result=n1-n2;
		
		response.setContentType("text/html");
		
		PrintWriter out=response.getWriter();
		
		out.println("<h2>Substraction result="+result+"</h2>");
	}
}
