import java.io.*;
import java.sql.*;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;

@WebServlet("/logValidate")
public class logValidate extends HttpServlet {

    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        String email = req.getParameter("email");
        String password = req.getParameter("password");

        try {
            Class.forName("oracle.jdbc.driver.OracleDriver");
            Connection con = DriverManager.getConnection(
                "jdbc:oracle:thin:@localhost:1521:XE", "system", "manager");

            PreparedStatement ps = con.prepareStatement(
                "SELECT id,name FROM users WHERE email=? AND password=?");
            ps.setString(1, email);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                int userId = rs.getInt("id");
                String username = rs.getString("name");

                HttpSession session = req.getSession();
                
                session.setAttribute("userId", userId);
                session.setAttribute("username", username);

                // 👉 forward to JSP
                RequestDispatcher rd = req.getRequestDispatcher("userDashboard.jsp");
                rd.forward(req, res);

            } else {
                res.sendRedirect("login.html?error=invalid");
            }

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
