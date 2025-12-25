import java.io.IOException;
import java.sql.*;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;

@WebServlet("/bookSeats")
public class bookSeats extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String showtimeIdStr = request.getParameter("showtime_id");
        if(showtimeIdStr == null){
            response.sendRedirect("selectCity.jsp");
            return;
        }

        int showtimeId = Integer.parseInt(showtimeIdStr);
        int availableSeats = 0;

        try {
            Class.forName("oracle.jdbc.driver.OracleDriver");
            Connection con = DriverManager.getConnection(
                    "jdbc:oracle:thin:@localhost:1521:XE","system","manager");

            PreparedStatement ps = con.prepareStatement(
                    "SELECT available_seats FROM Showtimes WHERE id=?");
            ps.setInt(1, showtimeId);
            ResultSet rs = ps.executeQuery();
            if(rs.next()){
                availableSeats = rs.getInt("available_seats");
            }
            rs.close();
            ps.close();
            con.close();

            request.setAttribute("showtime_id", showtimeId);
            request.setAttribute("available_seats", availableSeats);
            RequestDispatcher rd = request.getRequestDispatcher("bookSeats.jsp");
            rd.forward(request, response);

        } catch(Exception e){
            e.printStackTrace();
        }
    }
}