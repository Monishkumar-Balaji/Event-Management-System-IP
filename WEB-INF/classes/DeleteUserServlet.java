import java.io.*;
import java.sql.*;
import jakarta.servlet.*;
import jakarta.servlet.http.*;

public class DeleteUserServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
                          throws ServletException, IOException {

        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("user") == null) {
            response.sendRedirect("login.html");
            return;
        }

        int id = Integer.parseInt(request.getParameter("id"));

        try {

            Connection conn = DBConnection.getConnection();

            String sql = "DELETE FROM users WHERE id=?";

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setInt(1,id);

            ps.executeUpdate();

            response.setContentType("text/html");

            PrintWriter out = response.getWriter();

            out.println("<h2 style='color:green;'>Event Deleted Successfully!</h2>");
            out.println("<br>");
            out.println("<a href='index.html'>Go to Home Page</a>");

        } catch(Exception e){
            e.printStackTrace();
        }
    }
}