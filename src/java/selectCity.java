import java.io.IOException;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;


@WebServlet("/selectCity")
public class selectCity extends HttpServlet {

protected void doGet(HttpServletRequest request, HttpServletResponse response)
        throws ServletException, IOException {

    List<String[]> cities = new ArrayList<>();

    try{
        Class.forName("oracle.jdbc.driver.OracleDriver");
        Connection con = DriverManager.getConnection(
            "jdbc:oracle:thin:@localhost:1521:xe","system","manager");

        PreparedStatement ps = con.prepareStatement(
            "SELECT id, city_name FROM Locations ORDER BY city_name");
        ResultSet rs = ps.executeQuery();

        while(rs.next()){
            cities.add(new String[]{
                rs.getString("id"),
                rs.getString("city_name")
            });
        }

        rs.close(); ps.close(); con.close();

        request.setAttribute("cities", cities);
        request.getRequestDispatcher("selectCity.jsp")
               .forward(request,response);

    }catch(Exception e){
        e.printStackTrace();
    }
}
}
