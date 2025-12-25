import java.io.IOException;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/addTheatre")
public class addTheatre extends HttpServlet {

    // Show form with city dropdown
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        List<String[]> cities = new ArrayList<>();

        try {
            Class.forName("oracle.jdbc.driver.OracleDriver");

            try (Connection con = DriverManager.getConnection(
                        "jdbc:oracle:thin:@localhost:1521:xe",
                        "system",
                        "manager");
                 PreparedStatement ps = con.prepareStatement(
                        "SELECT id, city_name FROM LOCATIONS ORDER BY city_name");
                 ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {
                    cities.add(new String[]{
                        String.valueOf(rs.getInt("id")),
                        rs.getString("city_name")
                    });
                }
            }

            // Attach list to request and forward to JSP
            request.setAttribute("cities", cities);
            RequestDispatcher rd = request.getRequestDispatcher("addTheatre.jsp");
            rd.forward(request, response);

        } catch (Exception e) {
            e.printStackTrace();
            response.getWriter().println("Error: " + e.getMessage());
        }
    }

    // Handle form submission
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String theatreName = request.getParameter("theatre_name");
        int locationId = Integer.parseInt(request.getParameter("location_id"));
        int totalSeats = Integer.parseInt(request.getParameter("total_seats"));

        try {
            Class.forName("oracle.jdbc.driver.OracleDriver");

            try (Connection con = DriverManager.getConnection(
                        "jdbc:oracle:thin:@localhost:1521:xe",
                        "system",
                        "manager");
                 PreparedStatement ps = con.prepareStatement(
                        "INSERT INTO THEATRES (theatre_name, location_id, total_seats) VALUES (?, ?, ?)")) {

                ps.setString(1, theatreName);
                ps.setInt(2, locationId);
                ps.setInt(3, totalSeats);
                ps.executeUpdate();
            }

            // Redirect back to servlet → reload dropdown
//            response.sendRedirect("addTheatre");
            
            // ✅ success popup
            response.sendRedirect("addTheatre?success=1");

        } catch (Exception e) {
            e.printStackTrace();
            response.getWriter().println("Error: " + e.getMessage());
        }
    }
}