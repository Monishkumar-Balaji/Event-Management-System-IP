import java.io.*;
import java.sql.*;
import jakarta.servlet.*;
import jakarta.servlet.http.*;

public class UpdateUserServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
                          throws ServletException, IOException {

        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("user") == null) {
            response.sendRedirect("login.html");
            return;
        }

        int id = Integer.parseInt(request.getParameter("id"));
        String name = request.getParameter("name");
        String email = request.getParameter("email");
        String eventDescription = request.getParameter("event_description");
        String eventDate = request.getParameter("event_date");
        String venue = request.getParameter("venue");
        int seats = Integer.parseInt(request.getParameter("available_seats"));
        double fee = Double.parseDouble(request.getParameter("registration_fee"));

        try {

            Connection conn = DBConnection.getConnection();

            String sql = "UPDATE users SET name=?, email=?, event_description=?, event_date=?, venue=?, available_seats=?, registration_fee=? WHERE id=?";

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, name);
            ps.setString(2, email);
            ps.setString(3, eventDescription);
            ps.setDate(4, Date.valueOf(eventDate));
            ps.setString(5, venue);
            ps.setInt(6, seats);
            ps.setDouble(7, fee);
            ps.setInt(8, id);

            ps.executeUpdate();

            response.getWriter().println("User Updated Successfully");

        } catch(Exception e){
            e.printStackTrace();
        }
    }
}