import java.io.IOException;
import java.sql.*;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/addMovie")
public class addMovie extends HttpServlet {

    // 🔹 PAGE LOAD → THEATRE DROPDOWN
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        try {
            Class.forName("oracle.jdbc.driver.OracleDriver");
            Connection con = DriverManager.getConnection(
                "jdbc:oracle:thin:@localhost:1521:xe",
                "system",
                "manager"
            );

            PreparedStatement ps =
                con.prepareStatement("SELECT id, theatre_name FROM Theatres");

            ResultSet rs = ps.executeQuery();

            request.setAttribute("theatres", rs);
            RequestDispatcher rd =
                request.getRequestDispatcher("addMovie.jsp");
            rd.forward(request, response);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // 🔹 FORM SUBMIT → INSERT MOVIE
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String movieName = request.getParameter("movie_name");
        int duration = Integer.parseInt(request.getParameter("duration"));
        String language = request.getParameter("movie_language");
        int theatreId = Integer.parseInt(request.getParameter("theatre_id"));

        try {
            Class.forName("oracle.jdbc.driver.OracleDriver");
            Connection con = DriverManager.getConnection(
                "jdbc:oracle:thin:@localhost:1521:xe",
                "system",
                "manager"
            );

            PreparedStatement ps = con.prepareStatement(
                "INSERT INTO Movies (movie_name, duration, movie_language, theatre_id) VALUES (?, ?, ?, ?)"
            );

            ps.setString(1, movieName);
            ps.setInt(2, duration);
            ps.setString(3, language);
            ps.setInt(4, theatreId);

            ps.executeUpdate();
            con.close();

            // 🔁 Back to same page
//            response.sendRedirect("addMovie");
            // ✅ success popup
            response.sendRedirect("addMovie?success=1");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
