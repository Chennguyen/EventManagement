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
import model.EventDAO;
import model.EventDTO;

/**
 *
 * @author Lenovo
 */
public class SearchController extends HttpServlet {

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
            // 1. Nhận tất cả tham số tìm kiếm
            String search = request.getParameter("search");    // Keyword tên
            String location = request.getParameter("location"); // Địa điểm
            String minPrice = request.getParameter("minPrice"); // Giá min
            String maxPrice = request.getParameter("maxPrice"); // Giá max

            // Xử lý null để tránh lỗi logic
            if (search == null) search = "";
            if (location == null) location = "";
            if (minPrice == null) minPrice = "";
            if (maxPrice == null) maxPrice = "";

            EventDAO dao = new EventDAO();
            
            // 2. Gọi hàm Search Đa Tiêu Chí mới viết bên DAO
            List<EventDTO> list = dao.searchEvents(search, location, minPrice, maxPrice);

            // 3. Đẩy kết quả ra trang JSP
            request.setAttribute("LIST_EVENT", list);
            
            // 4. Retain Value (Giữ lại giá trị user đã nhập trên form)
            request.setAttribute("LAST_SEARCH", search);
            request.setAttribute("LAST_LOC", location);
            request.setAttribute("LAST_MIN", minPrice);
            request.setAttribute("LAST_MAX", maxPrice);
            
        } catch (Exception e) {
            log("Error at SearchController: " + e.toString());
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
