import java.io.IOException;
import java.sql.*;
import java.util.*;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;

@WebServlet("/selectShowtime")
public class selectShowtime extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String theatreIdStr = request.getParameter("theatre_id");
        String movieIdStr = request.getParameter("movie_id");

        if(theatreIdStr == null || movieIdStr == null){
            response.sendRedirect("selectCity.jsp");
            return;
        }

        int theatreId = Integer.parseInt(theatreIdStr);
        int movieId = Integer.parseInt(movieIdStr);

        List<String[]> showtimes = new ArrayList<>();

        try {
            Class.forName("oracle.jdbc.driver.OracleDriver");
            Connection con = DriverManager.getConnection(
                    "jdbc:oracle:thin:@localhost:1521:XE","system","manager");

            PreparedStatement ps = con.prepareStatement(
                    "SELECT id, TO_CHAR(show_date,'YYYY-MM-DD') AS show_date, show_time, available_seats " +
                    "FROM Showtimes WHERE theatre_id=? AND movie_id=? ORDER BY show_date, show_time");
            ps.setInt(1, theatreId);
            ps.setInt(2, movieId);

            ResultSet rs = ps.executeQuery();
            while(rs.next()){
                showtimes.add(new String[]{
                        rs.getString("id"),
                        rs.getString("show_date"),
                        rs.getString("show_time"),
                        rs.getString("available_seats")
                });
            }

            rs.close();
            ps.close();
            con.close();

            request.setAttribute("showtimes", showtimes);
            request.setAttribute("theatre_id", theatreId);
            request.setAttribute("movie_id", movieId);
            RequestDispatcher rd = request.getRequestDispatcher("selectShowtime.jsp");
            rd.forward(request, response);

        } catch(Exception e){
            e.printStackTrace();
        }
    }
}
