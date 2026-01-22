package controller;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import model.UserDAO;
import model.UserDTO;
import model.UserError;

public class RegisterController extends HttpServlet {

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String url = "register.jsp";
        UserError error = new UserError();
        boolean foundErr = false;
        try {
            String id = request.getParameter("userID");
            String full = request.getParameter("fullName");
            String pass = request.getParameter("password");
            String confirm = request.getParameter("confirm");
            UserDAO dao = new UserDAO();

            // Validate logic
            if (id.length() < 2) {
                error.setUserIDError("ID length error");
                foundErr = true;
            }
            if (dao.checkDuplicate(id)) {
                error.setUserIDError("ID exists");
                foundErr = true;
            }
            if (!pass.equals(confirm)) {
                error.setConfirmPasswordError("Not match");
                foundErr = true;
            }

            if (foundErr) {
                request.setAttribute("USER_ERROR", error);
            } else {
                if (dao.insertUser(new UserDTO(id, full, pass, "US"))) {
                    url = "login.jsp";
                }
            }
        } catch (Exception e) {
            log("Error Register: " + e.toString());
        }
        request.getRequestDispatcher(url).forward(request, response);
    }

    // <editor-fold defaultstate="collapsed" desc="HttpServlet methods. Click on the + sign on the left to edit the code.">
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    @Override
    public String getServletInfo() {
        return "Short description";
    }// </editor-fold>

}