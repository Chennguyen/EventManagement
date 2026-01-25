<%-- 
    Document   : viewHistory
    Created on : Jan 25, 2026, 10:02:56 AM
    Author     : Lenovo
--%>

<%@page import="model.BookingDTO"%>
<%@page import="java.util.List"%>
<%@page import="model.UserDTO"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>My Booking History</title>
        <style>
            table { width: 100%; border-collapse: collapse; }
            th, td { border: 1px solid #ddd; padding: 8px; text-align: left; }
            th { background-color: #f2f2f2; }
            /* Style form review cho gọn */
            .review-form { display: flex; gap: 5px; align-items: center; }
            .review-form input[type=text] { width: 150px; }
        </style>
    </head>
    <body>
        <%-- 1. Check Login --%>
        <%
            UserDTO user = (UserDTO) session.getAttribute("LOGIN_USER");
            if (user == null) {
                response.sendRedirect("login.jsp");
                return;
            }
        %>

        <h1>My Booking History</h1>
        <a href="eventList.jsp">Back to Event List</a>
        <hr/>
        
        <%-- 2. Hiển thị bảng lịch sử --%>
        <%
            List<BookingDTO> historyList = (List<BookingDTO>) request.getAttribute("HISTORY_LIST");
            if (historyList != null && !historyList.isEmpty()) {
        %>
            <table>
                <thead>
                    <tr>
                        <th>ID</th>
                        <th>Event Name</th>
                        <th>Date Bought</th>
                        <th>Qty</th>
                        <th>Total</th>
                        <th>Write a Review</th> 
                    </tr>
                </thead>
                <tbody>
                    <%
                        for (BookingDTO b : historyList) {
                    %>
                    <tr>
                        <td><%= b.getBookingID() %></td>
                        <td><%= b.getEventName() %></td> 
                        <td><%= b.getBookingDate() %></td>
                        <td><%= b.getQuantity() %></td>
                        <td style="color:green; font-weight:bold;">$<%= b.getTotalPrice() %></td>
                        
                        <td>
                            <form action="FeedbackController" method="POST" class="review-form">
                                <input type="hidden" name="eventID" value="<%= b.getEventID() %>"/>
                                
                                <select name="rating">
                                    <option value="5">5 &#9733;</option>
                                    <option value="4">4 &#9733;</option>
                                    <option value="3">3 &#9733;</option>
                                    <option value="2">2 &#9733;</option>
                                    <option value="1">1 &#9733;</option>
                                </select>
                                
                                <input type="text" name="comment" placeholder="Comment..." required/>
                                <input type="submit" value="Send"/>
                            </form>
                        </td>
                    </tr>
                    <% 
                        } // Kết thúc vòng for
                    %>
                </tbody>
            </table>
        <% 
            } else { 
        %>
            <%-- 3. Trường hợp chưa mua vé --%>
            <h3>You haven't booked any tickets yet.</h3>
        <% 
            } 
        %>
    </body>
</html>