import java.io.*;
import java.sql.*;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;

@WebServlet("/confirmBooking")
public class confirmBooking extends HttpServlet {

    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        HttpSession session = req.getSession(false);

        // 🔴 Session check (login required)
        if (session == null || session.getAttribute("userId") == null) {
            res.sendRedirect("login.html");
            return;
        }

        int userId = (int) session.getAttribute("userId");

        String showtimeStr = req.getParameter("showtime_id");
        String seatsStr = req.getParameter("seats");

        // 🔴 NULL SAFETY CHECK
        if (showtimeStr == null || seatsStr == null) {
            throw new ServletException("showtime_id or seats is missing");
        }

        int showtimeId = Integer.parseInt(showtimeStr);
        int seats = Integer.parseInt(seatsStr);

        Connection con = null;
        PreparedStatement ps = null;

        try {
            Class.forName("oracle.jdbc.driver.OracleDriver");
            con = DriverManager.getConnection(
                    "jdbc:oracle:thin:@localhost:1521:XE",
                    "system",
                    "manager"
            );

            // 🔥 INSERT BOOKING
            String sql =
                "INSERT INTO bookings (id, user_id, showtime_id, seats_booked, status) " +
                "VALUES (bookings_seq.NEXTVAL, ?, ?, ?, ?)";

            ps = con.prepareStatement(sql);
            ps.setInt(1, userId);
            ps.setInt(2, showtimeId);
            ps.setInt(3, seats);
            ps.setString(4, "CONFIRMED");

            ps.executeUpdate();

            // ✅ SUCCESS
            res.sendRedirect("bookingSuccess.jsp");

        } catch (Exception e) {
            e.printStackTrace();
            throw new ServletException(e);
        } finally {
            try {
                if (ps != null) ps.close();
                if (con != null) con.close();
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        }
    }
}
