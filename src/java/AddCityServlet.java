import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/AddCityServlet")
public class AddCityServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String cityName = request.getParameter("cityName");

        try {
            Class.forName("oracle.jdbc.driver.OracleDriver");

            Connection con = DriverManager.getConnection(
                    "jdbc:oracle:thin:@localhost:1521:xe",
                    "system",
                    "manager"
            );

            String sql = "INSERT INTO Locations (city_name) VALUES (?)";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, cityName);

            ps.executeUpdate();

            con.close();

            // ✅ success popup
            response.sendRedirect("addCity.html?success=1");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
