<%-- 
    Document   : buttonconnection
    Created on : 2 Mar, 2026, 1:58:32 PM
    Author     : ELCOT
--%>

<%@page import="java.sql.DriverManager"%>
<%@page import="java.sql.Statement"%>
<%@page import="java.sql.Connection"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>JSP Page</title>
    </head>
    <body>
        <% 
       try{
            String n = request.getParameter("name");
        String p = request.getParameter("phonenumber");
        String pi = request.getParameter("pincode");
        String s = request.getParameter("state");
        String a =request.getParameter("address");
        String q = "INSERT INTO customer (name,phonenumber,pincode,state,address) VALUES ('"+n+"','"+p+"','"+pi+"','"+s+"','"+a+"')";
        
        Class.forName("com.mysql.jdbc.Driver");
        Connection ob =DriverManager.getConnection("jdbc:mysql://localhost:3306/user","root","");
        Statement st =ob.createStatement();
        int i= st.executeUpdate(q);
        if(i>0){
           %>
           <script>
               alert("your address saved");
               window.location="payment.jsp";
           </script>
           <%
        }
       }catch(Exception e){
      out.print("Error:"+e.getMessage());
}
        %>
    </body>
</html>
