import java.util.*;
import java.io.*;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;

// @WebServlet("/home")
public class EventManagementSystem extends HttpServlet{
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
                throws ServletException, IOException{

        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("user") == null) {
            response.sendRedirect("login.html");
            return;
        }

        // response.setContentType("text/html");
        // PrintWriter out = response.getWriter();

        String option = request.getParameter("value");

        if("1".equals(option)){
            System.out.println("1");
            response.sendRedirect("addUser.html");
        }
        else if("2".equals(option)){
            response.sendRedirect("viewUsers.html");
        }
        else if("3".equals(option)){
            response.sendRedirect("deleteUser.html");
        }
        else if("4".equals(option)){
            response.sendRedirect("updateUser.html");
        }else {
        // Fallback if no valid option is sent
        response.setContentType("text/html");
        response.getWriter().println("Invalid selection: " + option);
    }

        }
    
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
                throws ServletException, IOException{
        
                    
    }

}