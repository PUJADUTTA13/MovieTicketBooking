import java.io.*;
import java.sql.*;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;

@WebServlet("/adminRegister")
public class adminRegister extends HttpServlet {

    public void doPost(HttpServletRequest req, HttpServletResponse res)
            throws IOException, ServletException {

        res.setContentType("text/html");
        PrintWriter pw = res.getWriter();

        String name = req.getParameter("fullname");
        String email = req.getParameter("email");
        String password = req.getParameter("password");
        String confirm = req.getParameter("confirm");

        // Password match check
        if (!password.equals(confirm)) {
            pw.println("<h2 style='color:red;text-align:center;'>Passwords do not match!</h2>");
            pw.println("<a href='adminRegister.html'>Go Back</a>");
            return;
        }

        Connection con = null;
        PreparedStatement ps = null;

        try {
            Class.forName("oracle.jdbc.driver.OracleDriver");

            con = DriverManager.getConnection(
                "jdbc:oracle:thin:@localhost:1521:XE",
                "system",
                "manager"
            );

            String sql = "INSERT INTO admin (name, email, password) VALUES (?, ?, ?)";
            ps = con.prepareStatement(sql);
            ps.setString(1, name);
            ps.setString(2, email);
            ps.setString(3, password);

            int x = ps.executeUpdate();

            if (x > 0) {
                // SIMPLE SUCCESS PAGE
                pw.println("<!DOCTYPE html>");
                pw.println("<html>");
                pw.println("<head>");
                pw.println("<title>Registration Successful</title>");
                pw.println("<style>");
                pw.println("body{font-family:Arial;text-align:center;margin-top:100px;}");
                pw.println("h1{color:green;}");
                pw.println("a{display:inline-block;margin-top:20px;text-decoration:none;color:white;background:#007bff;padding:10px 20px;border-radius:5px;}");
                pw.println("</style>");
                pw.println("</head>");
                pw.println("<body>");
                pw.println("<h1>Welcome " + name + " 👋</h1>");
                pw.println("<h2>Registration Successful</h2>");
                pw.println("<a href='adminLogin.html'>Click here to Login</a>");
                pw.println("</body>");
                pw.println("</html>");
            }

        } catch (SQLException e) {
            if (e.getErrorCode() == 1) {
                pw.println("<h2 style='color:red;text-align:center;'>Email already registered!</h2>");
                pw.println("<a href='adminRegister.html'>Try Again</a>");
            } else {
                pw.println("<h3>Error: " + e.getMessage() + "</h3>");
            }
        } catch (Exception e) {
            pw.println("<h3>Error: " + e.getMessage() + "</h3>");
        } finally {
            try {
                if (ps != null) ps.close();
                if (con != null) con.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}
