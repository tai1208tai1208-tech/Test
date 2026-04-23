package chapter4;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import tool.Page;


	@WebServlet(urlPatterns= {"/chapter4/hello4"})
	public class Hello4 extends HttpServlet {
		public void doget (
				HttpServletRequest request,
				HttpServletResponse response)
						throws ServletException,IOException {
			response.setContentType("text/html;charset=UTF-8");
			PrintWriter out=response.getWriter();
			
			Page.header(out);
			
			out.println("Hello");
			out.println("こんにちは");
			out.println("<p>"+new java.util.Date()+"</p>");{
			
			
		}
	}

}
