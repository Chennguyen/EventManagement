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

/**
 *
 * @author Lenovo
 */
public class MainController extends HttpServlet {

    /**
     * Processes requests for both HTTP <code>GET</code> and <code>POST</code>
     * methods.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    private static final String LOGIN = "LoginController";
    private static final String REGISTER = "RegisterController";
    private static final String LOGOUT = "LogoutController";
    
    // Module Event & Search
    private static final String SEARCH = "SearchController";
    private static final String DELETE = "DeleteController";
    private static final String EDIT = "EditController";
    private static final String UPDATE = "UpdateController";
    
    // Module Booking & History
    private static final String BOOKING = "BookingController";
    private static final String VIEW_HISTORY = "HistoryController";
    
    // [MỚI] Module Thống kê & Wishlist
    private static final String STATISTICS = "StatsController";
    private static final String WISHLIST = "WishlistController";

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String url = "login.jsp";
        String action = request.getParameter("action");
        try {
            if (action == null) {
                url = "login.jsp";
            } else if ("Login".equals(action)) {
                url = LOGIN;
            } else if ("Register".equals(action)) {
                url = REGISTER;
            } else if ("Logout".equals(action)) {
                url = LOGOUT;
            } else if ("Search".equals(action)) {
                url = SEARCH;
            } else if ("Delete".equals(action)) {
                url = DELETE;
            } else if ("Edit".equals(action)) {
                url = EDIT;
            } else if ("Update".equals(action)) {
                url = UPDATE;
            } else if ("Booking".equals(action)) {
                url = BOOKING;
            } else if ("History".equals(action)) {
                url = VIEW_HISTORY;
            } 
            // [MỚI] Mapping thêm các action này
            else if ("Statistics".equals(action)) {
                url = STATISTICS;
            } else if ("Wishlist".equals(action)) {
                url = WISHLIST;
            }
        } catch (Exception e) {
            log("Error MainController: " + e.toString());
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
