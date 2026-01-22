<%-- 
    Document   : updateEvent
    Created on : Jan 22, 2026, 8:58:35 PM
    Author     : Lenovo
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <body>
        <h1>Update Event</h1>
        <form action="MainController" method="POST">
            ID: <input type="text" name="id" value="${EVENT.id}" readonly/><br/>
            Name: <input type="text" name="name" value="${EVENT.name}"/><br/>
            Location: <input type="text" name="location" value="${EVENT.location}"/><br/>
            Date: <input type="date" name="date" value="${EVENT.date}"/><br/>
            Price: <input type="number" name="price" value="${EVENT.price}"/><br/>
            Seats: <input type="number" name="availableSeats" value="${EVENT.availableSeats}"/><br/>
            
            <input type="hidden" name="search" value="${param.search}"/>
            <input type="submit" name="action" value="Update"/>
        </form>
    </body>
</html>
