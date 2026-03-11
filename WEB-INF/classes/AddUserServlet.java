import java.io.*;
import java.sql.*;
import jakarta.servlet.*;
import jakarta.servlet.http.*;

public class AddUserServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
                          throws ServletException, IOException {

        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("user") == null) {
            response.sendRedirect("login.html");
            return;
        }

        String name = request.getParameter("name");
        String email = request.getParameter("email");
        String eventDescription = request.getParameter("event_description");
        String eventDate = request.getParameter("event_date");
        String venue = request.getParameter("venue");
        String seats = request.getParameter("available_seats");
        String fee = request.getParameter("registration_fee");

        try {

            Connection conn = DBConnection.getConnection();

            String sql = "INSERT INTO users(name,email,event_description,event_date,venue,available_seats,registration_fee) VALUES(?,?,?,?,?,?,?)";

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, name);
            ps.setString(2, email);
            ps.setString(3, eventDescription);
            ps.setDate(4, Date.valueOf(eventDate));
            ps.setString(5, venue);
            ps.setInt(6, Integer.parseInt(seats));
            ps.setDouble(7, Double.parseDouble(fee));

            ps.executeUpdate();

            response.setContentType("text/html");

            PrintWriter out = response.getWriter();

            out.println("<h2 style='color:green;'>Event Created Successfully!</h2>");
            out.println("<br>");
            out.println("<a href='index.html'>Go to Home Page</a>");

        } catch(Exception e){
            e.printStackTrace();
        }
    }
}