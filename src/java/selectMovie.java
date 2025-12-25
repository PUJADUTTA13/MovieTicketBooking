import java.io.IOException;
import java.sql.*;
import java.util.*;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;

@WebServlet("/selectMovie")
public class selectMovie extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String theatreIdStr = request.getParameter("theatre_id");
        if(theatreIdStr == null || theatreIdStr.isEmpty()){
            response.sendRedirect("selectCity.jsp");
            return;
        }

        int theatreId = Integer.parseInt(theatreIdStr);
        List<String[]> movies = new ArrayList<>();

        try {
            Class.forName("oracle.jdbc.driver.OracleDriver");
            Connection con = DriverManager.getConnection(
                    "jdbc:oracle:thin:@localhost:1521:XE", "system", "manager");

            // Fetch movies for the selected theatre
            PreparedStatement ps = con.prepareStatement(
                    "SELECT id, movie_name FROM Movies WHERE theatre_id=? ORDER BY movie_name");
            ps.setInt(1, theatreId);
            ResultSet rs = ps.executeQuery();

            while(rs.next()){
                movies.add(new String[]{ rs.getString("id"), rs.getString("movie_name") });
            }

            rs.close();
            ps.close();
            con.close();

            request.setAttribute("movies", movies);
            request.setAttribute("theatre_id", theatreId); // pass theatre_id to next step
            RequestDispatcher rd = request.getRequestDispatcher("selectMovie.jsp");
            rd.forward(request, response);

        } catch(Exception e){
            e.printStackTrace();
        }
    }
}
