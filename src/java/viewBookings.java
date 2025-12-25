import java.io.*;
import java.sql.*;
import java.util.*;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;

@WebServlet("/viewBookings")
public class viewBookings extends HttpServlet {

    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        List<String[]> bookings = new ArrayList<>();

        try {
            Class.forName("oracle.jdbc.driver.OracleDriver");
            Connection con = DriverManager.getConnection(
                "jdbc:oracle:thin:@localhost:1521:XE", "system", "manager");

            String sql =
              "SELECT b.id, u.name, m.movie_name, t.theatre_name, " +
              "s.show_date, s.show_time, b.seats_booked, b.status, b.booking_date " +
              "FROM bookings b " +
              "JOIN users u ON b.user_id = u.id " +
              "JOIN showtimes s ON b.showtime_id = s.id " +
              "JOIN movies m ON s.movie_id = m.id " +
              "JOIN theatres t ON s.theatre_id = t.id " +
              "ORDER BY b.booking_date DESC";

            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                bookings.add(new String[]{
                    rs.getString(1), // booking id
                    rs.getString(2), // user name
                    rs.getString(3), // movie
                    rs.getString(4), // theatre
                    rs.getString(5), // date
                    rs.getString(6), // time
                    rs.getString(7), // seats
                    rs.getString(8), // status
                    rs.getString(9)  // booking date
                });
            }

            req.setAttribute("bookings", bookings);
            RequestDispatcher rd = req.getRequestDispatcher("viewBookings.jsp");
            rd.forward(req, res);

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
