<%-- 
    Document   : reg
    Created on : 1 Feb, 2026, 11:40:08 AM
    Author     : ELCOT
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Document</title>
    <link rel="stylesheet" href="login.css">
</head>
<body id="body">
    <div id="div">
        <form action="connection.jsp" method="post">
    <h1 id="lab">login</h1>
    <p id="tag">please enter your phone number and password</p>
     <input type="number" id="inputbox" placeholder="Phone Number" name="phone_number" style="margin-top: 30px; margin-left: 70px;"><br>
     <input type="password" id="pass" placeholder="password" name="password" style="margin-top: 40px; margin-left: 70px;">
     <input type="checkbox" id="show" onclick="show1()">
     <script>
     function show1(){
     var x=document.getElementById('pass');
     if(x.type==="password"){
        x.type="text";
     }
     else{
     x.type="password";
     }
     }
     </script>
     <p id="a">show</p>
     <input type="submit" value="register" id="register" >
     
     </form>
    </div>
</body>
</html>