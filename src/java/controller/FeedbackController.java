/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package controller;

import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import model.FeedbackDAO;
import model.UserDTO;

/**
 *
 * @author Lenovo
 */
public class FeedbackController extends HttpServlet {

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
        // 1. Set encoding để nhận comment tiếng Việt không bị lỗi font
        request.setCharacterEncoding("UTF-8");
        
        try {
            // 2. Kiểm tra login (Chỉ user đã login mới được đánh giá)
            UserDTO user = (UserDTO) request.getSession().getAttribute("LOGIN_USER");
            
            if (user != null) {
                // 3. Lấy dữ liệu từ form (bên viewHistory.jsp gửi sang)
                String eventID = request.getParameter("eventID");
                // Cần parse Int cho rating, nên dùng try-catch để tránh lỗi nếu null
                int rating = Integer.parseInt(request.getParameter("rating"));
                String comment = request.getParameter("comment");
                
                // 4. Gọi DAO để lưu vào DB
                FeedbackDAO dao = new FeedbackDAO();
                boolean check = dao.insertFeedback(user.getUserID(), eventID, rating, comment);
                
                if(check) {
                    // Nếu muốn thông báo thành công, có thể lưu vào session hoặc dùng param
                    // Nhưng ở đây redirect nhanh về lịch sử là được
                }
            }
        } catch (Exception e) {
            log("Error at FeedbackController: " + e.toString());
        } finally {
            // 5. Quay lại trang Lịch sử để user xem tiếp
            response.sendRedirect("MainController?action=History");
        }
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
