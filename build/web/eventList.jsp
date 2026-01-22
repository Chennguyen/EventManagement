<%-- 
    Document   : eventList
    Created on : Jan 22, 2026, 8:58:09 PM
    Author     : Lenovo
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <body>
        <c:if test="${empty sessionScope.LOGIN_USER}"><c:redirect url="login.jsp"/></c:if>
        
        <h1>Welcome, ${sessionScope.LOGIN_USER.fullName}</h1>
        <a href="MainController?action=Logout">Logout</a>
        <hr/>
        
        <form action="MainController">
            Search: <input type="text" name="search" value="${param.search}"/>
            <input type="submit" name="action" value="Search"/>
        </form>
        
        <c:if test="${not empty requestScope.LIST_EVENT}">
            <table border="1">
                <thead><tr><th>ID</th><th>Name</th><th>Location</th><th>Date</th><th>Price</th>
                <c:if test="${sessionScope.LOGIN_USER.roleID == 'AD'}"><th>Action</th></c:if>
                </tr></thead>
                <tbody>
                    <c:forEach var="o" items="${requestScope.LIST_EVENT}">
                        <tr>
                            <td>${o.id}</td><td>${o.name}</td><td>${o.location}</td><td>${o.date}</td><td>${o.price}</td>
                            <c:if test="${sessionScope.LOGIN_USER.roleID == 'AD'}">
                                <td>
                                    <a href="MainController?action=Edit&id=${o.id}&search=${param.search}">Update</a> |
                                    <a href="MainController?action=Delete&id=${o.id}&search=${param.search}" onclick="return confirm('Sure?');">Delete</a>
                                </td>
                            </c:if>
                        </tr>
                    </c:forEach>
                </tbody>
            </table>
        </c:if>
    </body>
</html>
