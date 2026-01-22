<%-- 
    Document   : register
    Created on : Jan 22, 2026, 8:57:42 PM
    Author     : Lenovo
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <body>
        <h1>Register</h1>
        <form action="MainController" method="POST">
            ID: <input type="text" name="userID" value="${param.userID}"/>
            <span style="color:red">${USER_ERROR.userIDError}</span><br/>
            
            Name: <input type="text" name="fullName" value="${param.fullName}"/><br/>
            
            Pass: <input type="password" name="password"/>
            <span style="color:red">${USER_ERROR.passwordError}</span><br/>
            
            Confirm: <input type="password" name="confirm"/>
            <span style="color:red">${USER_ERROR.confirmPasswordError}</span><br/>
            
            <input type="submit" name="action" value="Register"/>
        </form>
    </body>
</html>
