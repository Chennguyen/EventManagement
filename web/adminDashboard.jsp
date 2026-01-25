<%-- 
    Document   : adminDashboard
    Created on : Jan 25, 2026, 10:19:55 AM
    Author     : Lenovo
--%>

<%@page import="model.UserDTO"%>
<%@page import="model.EventStatsDTO"%>
<%@page import="java.util.List"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head><title>Admin Dashboard</title></head>
    <body>
        <%-- 1. Security Check (Admin Only) --%>
        <%
            UserDTO user = (UserDTO) session.getAttribute("LOGIN_USER");
            if (user == null || !"AD".equals(user.getRoleID())) {
                response.sendRedirect("login.jsp");
                return;
            }
        %>

        <h1>Revenue Statistics</h1>
        <a href="eventList.jsp">Back to Home</a>
        <hr/>
        
        <table border="1" cellpadding="10" style="border-collapse: collapse; width: 60%;">
            <tr style="background-color: #f2f2f2;">
                <th>Event Name</th>
                <th>Tickets Sold</th>
                <th>Total Revenue ($)</th>
            </tr>
            <%
                List<EventStatsDTO> statsList = (List<EventStatsDTO>) request.getAttribute("STATS_LIST");
                if (statsList != null) {
                    for (EventStatsDTO s : statsList) {
            %>
            <tr>
                <td><%= s.getEventName() %></td>
                <td style="text-align: center;"><%= s.getSoldTickets() %></td>
                <td style="text-align: right; color: green; font-weight: bold;">
                    <%= s.getTotalRevenue() %>
                </td>
            </tr>
            <% 
                    } // Kết thúc for
                } // Kết thúc if
            %>
        </table>
    </body>
</html>