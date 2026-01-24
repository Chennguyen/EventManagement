<%-- 
    Document   : updateEvent
    Created on : Jan 22, 2026, 8:58:35 PM
    Author     : Lenovo
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Update Event</title>
    </head>
    <body>
        <h1>Update Event Details</h1>
        
        <form action="MainController" method="POST">
            Event ID: <input type="text" name="id" value="${EVENT.id}" readonly/><br/><br/>
            
            Name: <input type="text" name="name" value="${EVENT.name}" required/><br/><br/>
            
            Location: <input type="text" name="location" value="${EVENT.location}" required/><br/><br/>
            
            Date: <input type="date" name="date" value="${EVENT.date}" required/><br/><br/>
            
            Price: <input type="number" step="0.01" name="price" value="${EVENT.price}" required/><br/><br/>
            
            Available Seats: <input type="number" name="availableSeats" value="${EVENT.availableSeats}" required/><br/><br/>
            
            <input type="hidden" name="search" value="${param.search}"/>
            
            <input type="submit" name="action" value="Update"/>
            <input type="reset" value="Reset"/>
        </form>
        
        <br/>
        <a href="eventList.jsp">Back to List</a>
    </body>
</html>
