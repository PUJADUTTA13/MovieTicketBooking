import java.io.IOException;
import java.sql.*;
import java.util.*;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;

@WebServlet("/selectTheatre")
public class selectTheatre extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String cityIdStr = request.getParameter("city_id");
        if(cityIdStr == null || cityIdStr.isEmpty()){
            response.sendRedirect("selectCity.jsp");
            return;
        }

        int cityId = Integer.parseInt(cityIdStr);
        List<String[]> theatres = new ArrayList<>();

        try {
            Class.forName("oracle.jdbc.driver.OracleDriver");
            Connection con = DriverManager.getConnection(
                    "jdbc:oracle:thin:@localhost:1521:XE", "system", "manager");

            // Fetch theatres for the selected city
            PreparedStatement ps = con.prepareStatement(
                    "SELECT id, theatre_name FROM Theatres WHERE location_id=? ORDER BY theatre_name");
            ps.setInt(1, cityId);
            ResultSet rs = ps.executeQuery();

            while(rs.next()){
                theatres.add(new String[]{ rs.getString("id"), rs.getString("theatre_name") });
            }

            rs.close();
            ps.close();
            con.close();

            request.setAttribute("theatres", theatres);
            RequestDispatcher rd = request.getRequestDispatcher("selectTheatre.jsp");
            rd.forward(request, response);

        } catch(Exception e){
            e.printStackTrace();
        }
    }
}
