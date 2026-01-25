/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package controller;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Date;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import model.BookingDAO;
import model.BookingDTO;
import model.DiscountDAO;
import model.UserDTO;

/**
 *
 * @author Lenovo
 */
public class BookingController extends HttpServlet {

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
        request.setCharacterEncoding("UTF-8");
        String url = "SearchController"; // Mặc định load lại trang danh sách
        
        try {
            HttpSession session = request.getSession();
            UserDTO user = (UserDTO) session.getAttribute("LOGIN_USER");
            
            // 1. Check Login
            if (user == null) {
                response.sendRedirect("login.jsp");
                return;
            }

            // 2. Lấy dữ liệu từ Form
            String eventID = request.getParameter("eventID");
            int quantity = Integer.parseInt(request.getParameter("quantity"));
            double price = Double.parseDouble(request.getParameter("price"));
            String voucherCode = request.getParameter("voucher"); // Lấy mã voucher user nhập
            
            // 3. Xử lý Mã Giảm Giá
            int discountPercent = 0;
            DiscountDAO discountDAO = new DiscountDAO();
            
            if (voucherCode != null && !voucherCode.trim().isEmpty()) {
                // Gọi DAO check mã
                discountPercent = discountDAO.getDiscount(voucherCode);
            }

            // 4. Tính Toán Tổng Tiền
            double subTotal = price * quantity;
            double totalAfterDiscount = subTotal * (1.0 - (discountPercent / 100.0));
            
            Date today = new Date(System.currentTimeMillis());

            // 5. Tạo BookingDTO
            BookingDTO booking = new BookingDTO(user.getUserID(), eventID, quantity, totalAfterDiscount, today);
            
            // 6. Gọi BookingDAO để Insert vé
            BookingDAO bookingDAO = new BookingDAO();
            boolean check = bookingDAO.insertBooking(booking);
            
            if (check) {
                // QUAN TRỌNG: Nếu book thành công thì mới trừ số lượng Voucher
                if (discountPercent > 0) {
                    discountDAO.decreaseQuantity(voucherCode);
                }
                
                String msg = "Booking Success! Total: $" + totalAfterDiscount;
                if (discountPercent > 0) {
                    msg += " (Discount applied: " + discountPercent + "% with code " + voucherCode + ")";
                }
                request.setAttribute("SUCCESS_MSG", msg);
            } else {
                request.setAttribute("ERROR_MSG", "Booking Failed! Not enough seats or System Error.");
            }

        } catch (Exception e) {
            log("Error at BookingController: " + e.toString());
        } finally {
            request.getRequestDispatcher(url).forward(request, response);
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
