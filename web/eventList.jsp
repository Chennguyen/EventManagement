<%-- 
    Document   : eventList
    Created on : Jan 22, 2026, 8:58:09 PM
    Author     : Lenovo
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Event Management</title>
    </head>
    <body>
        <c:if test="${empty sessionScope.LOGIN_USER}">
            <c:redirect url="login.jsp"></c:redirect>
        </c:if>

        <h1>Welcome, ${sessionScope.LOGIN_USER.fullName}</h1>
        
        <form action="MainController">
            <input type="submit" name="action" value="Logout"/>
        </form>
        
        <hr/>
        
        <form action="MainController">
            Search Event Name: 
            <input type="text" name="search" value="${param.search}"/>
            <input type="submit" name="action" value="Search"/>
        </form>
        <br/>

        <c:if test="${not empty requestScope.LIST_EVENT}">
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
                        
                        <c:if test="${sessionScope.LOGIN_USER.roleID == 'AD'}">
                            <th>Action</th>
                        </c:if>
                    </tr>
                </thead>
                <tbody>
                    <c:forEach var="dto" items="${requestScope.LIST_EVENT}" varStatus="counter">
                        <tr>
                            <td>${counter.count}</td>
                            <td>${dto.id}</td>
                            <td>${dto.name}</td>
                            <td>${dto.location}</td>
                            <td>${dto.date}</td>
                            <td>${dto.price}</td>
                            <td>${dto.availableSeats}</td>
                            
                            <c:if test="${sessionScope.LOGIN_USER.roleID == 'AD'}">
                                <td>
                                    <c:url var="editLink" value="MainController">
                                        <c:param name="action" value="Edit"/>
                                        <c:param name="id" value="${dto.id}"/>
                                        <c:param name="search" value="${param.search}"/> </c:url>
                                    <a href="${editLink}">Update</a>
                                    
                                    &nbsp;|&nbsp;
                                    
                                    <c:url var="deleteLink" value="MainController">
                                        <c:param name="action" value="Delete"/>
                                        <c:param name="id" value="${dto.id}"/>
                                        <c:param name="search" value="${param.search}"/>
                                    </c:url>
                                    <a href="${deleteLink}" onclick="return confirm('Are you sure you want to delete this event?');">Delete</a>
                                </td>
                            </c:if>
                        </tr>
                    </c:forEach>
                </tbody>
            </table>
        </c:if>
            
        <c:if test="${empty requestScope.LIST_EVENT && param.search != null}">
            <h3>No result found!</h3>
        </c:if>
            
    </body>
</html>
