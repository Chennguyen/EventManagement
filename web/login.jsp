<%-- 
    Document   : login
    Created on : Jan 22, 2026, 8:57:12 PM
    Author     : Lenovo
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <body>
        <h1>Login</h1>
        <h3 style="color:red">${requestScope.ERROR}</h3>
        <form action="MainController" method="POST">
            UserID: <input type="text" name="userID" required/><br/>
            Password: <input type="password" name="password" required/><br/>
            <input type="submit" name="action" value="Login"/>
            <a href="register.jsp">Create Account</a>
        </form>
    </body>
</html>
