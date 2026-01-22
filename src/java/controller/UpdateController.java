package controller;

import java.io.IOException;
import java.sql.Date;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import model.EventDAO;
import model.EventDTO;

public class UpdateController extends HttpServlet {

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // Hỗ trợ tiếng Việt
        request.setCharacterEncoding("UTF-8");
        
        try {
            EventDTO event = new EventDTO(
                request.getParameter("id"),
                request.getParameter("name"),
                request.getParameter("location"),
                Date.valueOf(request.getParameter("date")), // Convert String -> SQL Date
                Double.parseDouble(request.getParameter("price")),
                Integer.parseInt(request.getParameter("availableSeats"))
            );
            new EventDAO().updateEvent(event);
        } catch (Exception e) {
            log("Error Update: " + e.toString());
        }
        
        // Update xong thì search lại để load list mới
        // Lấy lại từ khóa search cũ để người dùng không bị reset danh sách
        String searchValue = request.getParameter("search");
        if(searchValue == null){
            searchValue = "";
        }
        
        request.getRequestDispatcher("SearchController?search=" + searchValue).forward(request, response);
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