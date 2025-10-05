package murach.admin;

import java.io.IOException;
import java.util.ArrayList;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import murach.business.User;
import murach.data.UserDB;

@WebServlet("/userAdmin")
public class UsersServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession();
        String url = "/index.jsp";
        String action = request.getParameter("action");
        if (action == null) action = "display_users";

        switch (action) {
            case "display_users":
                request.setAttribute("users", UserDB.selectUsers());
                break;

            case "display_user":
                String email = request.getParameter("email");
                User user = UserDB.selectUser(email);
                session.setAttribute("user", user);
                url = "/user.jsp";
                break;

            case "update_user":
                User u = (User) session.getAttribute("user");
                if (u != null) {
                    u.setFirstName(request.getParameter("firstName"));
                    u.setLastName(request.getParameter("lastName"));
                    UserDB.update(u);
                }
                request.setAttribute("users", UserDB.selectUsers());
                break;

            case "delete_user":
                String delEmail = request.getParameter("email");
                User del = UserDB.selectUser(delEmail);
                if (del != null) UserDB.delete(del);
                request.setAttribute("users", UserDB.selectUsers());
                break;
        }

        getServletContext().getRequestDispatcher(url).forward(request, response);
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        doPost(request, response);
    }
}
