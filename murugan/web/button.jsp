<%-- 
    Document   : reglp
    Created on : 6 Feb, 2026, 7:33:04 PM
    Author     : ELCOT
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Document</title>
    <link rel="stylesheet" href="button.css">
</head>
<body style="display: flex; justify-content: center; background-color: rgb(223, 227, 228);">
    <div style="height: 100px; width: 100%; background-color: white;">
        <a href="index.html"><button style="border-color: transparent; font-size: large; position: absolute; left: 10px; top: 25px; background-color: transparent
        ;">⇦</button></a>
    <h3 style="position: absolute; left: 50px;">Add delivery address</h3>
    </div>
   <form action="buttonconnection.jsp">
     <div id="a">
         <input type="text" placeholder="Fulll Name (Requird)" name="name" style="height: 50px; width: 90%; margin-top: 40px ; font-size: medium;">
         <input type="number" placeholder="Phone number (Required)" name="phonenumber"  style="height: 50px; width: 90%; margin-top: 30px; font-size: medium;">
         <input type="num" placeholder="Pincode (Required)" name="pincode" style="height: 50px; width: 90%; margin-top: 30px; font-size: medium;">
         <input type="text" placeholder="State (Required)"  name="state" style="height: 50px; width: 90%; margin-top: 30px; font-size: medium;">
          <input type="text" placeholder="Address (Required)" name="address"  style="height: 50px; width: 90%; margin-top: 30px; font-size: medium;">
          <p>check your address</p>
          <button style="width: 100%; height: 30px; background-color: orangered; font-size: medium; margin-top: 20px; border-color: transparent;">Buy Now</button>
    </div>
   </form>
</body>
</html>