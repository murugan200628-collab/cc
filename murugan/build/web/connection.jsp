<%-- 
    Document   : regdb
    Created on : 1 Feb, 2026, 11:40:28 AM
    Author     : ELCOT
--%>

<%@page import="java.sql.Statement"%>
<%@page import="java.sql.DriverManager"%>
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
                String n=request.getParameter("phone_number");
                String p=request.getParameter("password");
                String q = "INSERT INTO reg (phone_number, password) VALUES ('"+n+"','"+p+"')";

                Class.forName("com.mysql.jdbc.Driver");
                Connection ob=DriverManager.getConnection("jdbc:mysql://localhost:3306/user","root","");
                Statement st=ob.createStatement();
                int i=st.executeUpdate(q);
                if(i>0){
                    %>
                    <script>
                        alert("Register successfully");
                        window.location="product.jsp";
                    </script>
                    <%
                }
                
          
}
            
            catch(Exception ex){
                out.print("error:"+ex.getMessage());                
            }
        %>
    </body>
</html>
