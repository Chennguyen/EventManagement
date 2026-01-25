<%-- 
    Document   : eventList
    Created on : Jan 22, 2026, 8:58:09 PM
    Author     : Lenovo
--%>

<%@page import="model.EventDTO"%>
<%@page import="java.util.List"%>
<%@page import="model.UserDTO"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Event Management</title>
        <style>
            .msg-success { color: green; font-weight: bold; }
            .msg-error { color: red; font-weight: bold; }
            fieldset { background-color: #f9f9f9; width: fit-content; padding: 10px; border-radius: 5px; border: 1px solid #ccc;}
            table { width: 100%; border-collapse: collapse; margin-top: 10px; }
            th, td { border: 1px solid #ddd; padding: 8px; text-align: left; }
            th { background-color: #f2f2f2; }
            /* Style nút logout cho gọn */
            .logout-btn { background: none; border: none; color: blue; text-decoration: underline; cursor: pointer; font-size: 1em; }
        </style>
    </head>
    <body>
        <%-- 1. KIỂM TRA LOGIN --%>
        <%
            // Lấy user từ session
            UserDTO user = (UserDTO) session.getAttribute("LOGIN_USER");
            if (user == null) {
                // Chưa login thì đá về
                response.sendRedirect("login.jsp");
                return;
            }
            
            // Lấy role để tiện check quyền sau này
            String roleID = user.getRoleID();
            boolean isAdmin = "AD".equals(roleID);
            boolean isUser = "US".equals(roleID);
        %>

        <%-- 2. HEADER --%>
        <h1>Welcome, <%= user.getFullName() %></h1>
        
        <%-- Link điều hướng cho USER --%>
        <% if (isUser) { %>
            <a href="MainController?action=History">View My Booking History</a>
            &nbsp;|&nbsp;
            <a href="MainController?action=Wishlist&type=view">My Wishlist &#9829;</a>
            <br/><br/>
        <% } %>

        <%-- Link điều hướng cho ADMIN --%>
        <% if (isAdmin) { %>
            <a href="MainController?action=Statistics" style="color: red; font-weight: bold;">[View Admin Dashboard]</a>
            <br/><br/>
        <% } %>

        <form action="MainController" method="POST" style="display:inline;">
            <input type="submit" name="action" value="Logout"/>
        </form>
        
        <hr/>
        
        <%-- 3. THÔNG BÁO (Success/Error) --%>
        <%
            String successMsg = (String) request.getAttribute("SUCCESS_MSG");
            if (successMsg != null) {
        %>
            <p class="msg-success"><%= successMsg %></p>
        <% } %>
        
        <%
            String errorMsg = (String) request.getAttribute("ERROR_MSG");
            if (errorMsg != null) {
        %>
            <p class="msg-error"><%= errorMsg %></p>
        <% } %>
        
        <%-- 4. FORM TÌM KIẾM NÂNG CAO --%>
        <%
            // Lấy lại các giá trị đã search để điền vào ô input (Retain value)
            String lastSearch = (String) request.getAttribute("LAST_SEARCH");
            if(lastSearch == null) lastSearch = "";
            
            String lastLoc = (String) request.getAttribute("LAST_LOC");
            if(lastLoc == null) lastLoc = "";
            
            String lastMin = (String) request.getAttribute("LAST_MIN");
            if(lastMin == null) lastMin = "";
            
            String lastMax = (String) request.getAttribute("LAST_MAX");
            if(lastMax == null) lastMax = "";
        %>
        
        <fieldset>
            <legend>Advanced Filter</legend>
            <form action="MainController" method="GET">
                <input type="hidden" name="action" value="Search"/>
                
                Name: <input type="text" name="search" value="<%= lastSearch %>" placeholder="Event Name..."/>
                
                Location: 
                <select name="location">
                    <option value="">-- All --</option>
                    <option value="Hall A" <%= "Hall A".equals(lastLoc) ? "selected" : "" %>>Hall A</option>
                    <option value="Stadium" <%= "Stadium".equals(lastLoc) ? "selected" : "" %>>Stadium</option>
                    <option value="Online" <%= "Online".equals(lastLoc) ? "selected" : "" %>>Online</option>
                </select>
                
                Price: 
                <input type="number" name="minPrice" value="<%= lastMin %>" placeholder="Min" style="width: 60px;"/> 
                - 
                <input type="number" name="maxPrice" value="<%= lastMax %>" placeholder="Max" style="width: 60px;"/>
                
                <input type="submit" value="Filter Now"/>
            </form>
        </fieldset>
        <br/>

        <%-- 5. DANH SÁCH SỰ KIỆN (DATA GRID) --%>
        <%
            List<EventDTO> list = (List<EventDTO>) request.getAttribute("LIST_EVENT");
            if (list != null && !list.isEmpty()) {
        %>
            <table border="1" cellpadding="5">
                <thead>
                    <tr>
                        <th>No</th>
                        <th>ID</th>
                        <th>Name</th>
                        <th>Location</th>
                        <th>Date</th>
                        <th>Price</th>
                        <th>Seats</th>
                        
                        <% if (isAdmin) { %>
                            <th>Admin Action</th>
                        <% } %>
                            
                        <% if (isUser) { %>
                            <th>Booking</th>
                        <% } %>
                    </tr>
                </thead>
                <tbody>
                    <%
                        int count = 0;
                        for (EventDTO dto : list) {
                            count++;
                            // Tạo link Update và Delete
                            String updateLink = "MainController?action=Edit&id=" + dto.getId() + "&search=" + lastSearch;
                            String deleteLink = "MainController?action=Delete&id=" + dto.getId() + "&search=" + lastSearch;
                            
                            // Tạo link Wishlist (Kèm đống params filter để giữ trang thái)
                            String wishlistLink = "MainController?action=Wishlist&type=toggle&eventID=" + dto.getId() 
                                    + "&search=" + lastSearch 
                                    + "&location=" + lastLoc 
                                    + "&minPrice=" + lastMin 
                                    + "&maxPrice=" + lastMax;
                    %>
                    <tr>
                        <td><%= count %></td>
                        <td><%= dto.getId() %></td>
                        <td><%= dto.getName() %></td>
                        <td><%= dto.getLocation() %></td>
                        <td><%= dto.getDate() %></td>
                        <td><%= dto.getPrice() %></td>
                        <td><%= dto.getAvailableSeats() %></td>
                        
                        <%-- CỘT CỦA ADMIN --%>
                        <% if (isAdmin) { %>
                            <td>
                                <a href="<%= updateLink %>">Update</a>
                                &nbsp;|&nbsp;
                                <a href="<%= deleteLink %>" onclick="return confirm('Are you sure you want to delete this event?');">Delete</a>
                            </td>
                        <% } %>
                            
                        <%-- CỘT CỦA USER (Booking & Wishlist) --%>
                        <% if (isUser) { %>
                            <td>
                                <% if (dto.getAvailableSeats() > 0) { %>
                                    <form action="MainController" method="POST" style="margin: 0; display:flex; gap:5px; align-items:center;">
                                        <input type="hidden" name="action" value="Booking"/>
                                        <input type="hidden" name="eventID" value="<%= dto.getId() %>"/>
                                        <input type="hidden" name="price" value="<%= dto.getPrice() %>"/>
                                        
                                        <%-- Gửi kèm params search ẩn để giữ bộ lọc sau khi mua --%>
                                        <input type="hidden" name="search" value="<%= lastSearch %>"/>
                                        <input type="hidden" name="location" value="<%= lastLoc %>"/>
                                        <input type="hidden" name="minPrice" value="<%= lastMin %>"/>
                                        <input type="hidden" name="maxPrice" value="<%= lastMax %>"/>
                                        
                                        <input type="number" name="quantity" min="1" max="<%= dto.getAvailableSeats() %>" value="1" style="width: 40px;"/>
                                        <input type="text" name="voucher" placeholder="Code?" style="width: 50px;" title="Voucher Code"/>
                                        
                                        <input type="submit" value="Buy" onclick="return confirm('Confirm booking?');"/>
                                    </form>
                                    
                                    <a href="<%= wishlistLink %>" 
                                       style="text-decoration:none; font-size:20px; color:red; margin-left: 5px;" 
                                       title="Add/Remove Wishlist">
                                       &#9825;
                                    </a>
                                <% } else { %>
                                    <span style="color:red; font-weight:bold;">SOLD OUT</span>
                                <% } %>
                            </td>
                        <% } %>
                    </tr>
                    <% } // Kết thúc vòng for %>
                </tbody>
            </table>
        <% 
            } else if ("Search".equals(request.getParameter("action"))) { 
        %>
            <%-- Nếu list rỗng và đang ở chế độ Search thì báo lỗi --%>
            <h3>No result found!</h3>
        <% } %>
            
    </body>
</html>