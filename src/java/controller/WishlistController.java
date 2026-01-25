/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package controller;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import model.EventDTO;
import model.UserDTO;
import model.WishlistDAO;

/**
 *
 * @author Lenovo
 */
public class WishlistController extends HttpServlet {

    /**
     * Processes requests for both HTTP <code>GET</code> and <code>POST</code>
     * methods.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String url = "eventList.jsp";
        try {
            HttpSession session = request.getSession();
            UserDTO user = (UserDTO) session.getAttribute("LOGIN_USER");
            
            // Check login
            if (user == null) {
                response.sendRedirect("login.jsp");
                return;
            }

            String actionType = request.getParameter("type"); // "toggle" hoặc "view"

            WishlistDAO dao = new WishlistDAO();

            if ("toggle".equals(actionType)) {
                // --- LOGIC THẢ TIM ---
                String eventID = request.getParameter("eventID");
                dao.toggleWishlist(user.getUserID(), eventID);
                
                // Sau khi thả tim, quay lại trang tìm kiếm cũ (giữ nguyên từ khóa search)
                String search = request.getParameter("search");
                if (search == null) search = "";
                url = "SearchController?search=" + search;
                
            } else if ("view".equals(actionType)) {
                // --- LOGIC XEM DANH SÁCH YÊU THÍCH ---
                List<EventDTO> list = dao.getWishlistByUser(user.getUserID());
                request.setAttribute("WISHLIST", list);
                url = "myWishlist.jsp";
            }

        } catch (Exception e) {
            log("Error Wishlist: " + e.toString());
        }
        request.getRequestDispatcher(url).forward(request, response);
    }

    // <editor-fold defaultstate="collapsed" desc="HttpServlet methods. Click on the + sign on the left to edit the code.">
    /**
     * Handles the HTTP <code>GET</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    /**
     * Handles the HTTP <code>POST</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    /**
     * Returns a short description of the servlet.
     *
     * @return a String containing servlet description
     */
    @Override
    public String getServletInfo() {
        return "Short description";
    }// </editor-fold>

}
