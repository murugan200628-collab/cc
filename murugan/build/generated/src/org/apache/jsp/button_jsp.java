package org.apache.jsp;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.jsp.*;

public final class button_jsp extends org.apache.jasper.runtime.HttpJspBase
    implements org.apache.jasper.runtime.JspSourceDependent {

  private static final JspFactory _jspxFactory = JspFactory.getDefaultFactory();

  private static java.util.List<String> _jspx_dependants;

  private org.glassfish.jsp.api.ResourceInjector _jspx_resourceInjector;

  public java.util.List<String> getDependants() {
    return _jspx_dependants;
  }

  public void _jspService(HttpServletRequest request, HttpServletResponse response)
        throws java.io.IOException, ServletException {

    PageContext pageContext = null;
    HttpSession session = null;
    ServletContext application = null;
    ServletConfig config = null;
    JspWriter out = null;
    Object page = this;
    JspWriter _jspx_out = null;
    PageContext _jspx_page_context = null;

    try {
      response.setContentType("text/html;charset=UTF-8");
      pageContext = _jspxFactory.getPageContext(this, request, response,
      			null, true, 8192, true);
      _jspx_page_context = pageContext;
      application = pageContext.getServletContext();
      config = pageContext.getServletConfig();
      session = pageContext.getSession();
      out = pageContext.getOut();
      _jspx_out = out;
      _jspx_resourceInjector = (org.glassfish.jsp.api.ResourceInjector) application.getAttribute("com.sun.appserv.jsp.resource.injector");

      out.write("\n");
      out.write("\n");
      out.write("\n");
      out.write("<!DOCTYPE html>\n");
      out.write("<html lang=\"en\">\n");
      out.write("<head>\n");
      out.write("    <meta charset=\"UTF-8\">\n");
      out.write("    <meta name=\"viewport\" content=\"width=device-width, initial-scale=1.0\">\n");
      out.write("    <title>Document</title>\n");
      out.write("    <link rel=\"stylesheet\" href=\"button.css\">\n");
      out.write("</head>\n");
      out.write("<body style=\"display: flex; justify-content: center; background-color: rgb(223, 227, 228);\">\n");
      out.write("    <div style=\"height: 100px; width: 100%; background-color: white;\">\n");
      out.write("        <a href=\"index.html\"><button style=\"border-color: transparent; font-size: large; position: absolute; left: 10px; top: 25px; background-color: transparent\n");
      out.write("        ;\">⇦</button></a>\n");
      out.write("    <h3 style=\"position: absolute; left: 50px;\">Add delivery address</h3>\n");
      out.write("    </div>\n");
      out.write("   <form action=\"buttonconnection.jsp\">\n");
      out.write("     <div id=\"a\">\n");
      out.write("         <input type=\"text\" placeholder=\"Fulll Name (Requird)\" name=\"name\" style=\"height: 50px; width: 90%; margin-top: 40px ; font-size: medium;\">\n");
      out.write("         <input type=\"number\" placeholder=\"Phone number (Required)\" name=\"phonenumber\"  style=\"height: 50px; width: 90%; margin-top: 30px; font-size: medium;\">\n");
      out.write("         <input type=\"num\" placeholder=\"Pincode (Required)\" name=\"pincode\" style=\"height: 50px; width: 90%; margin-top: 30px; font-size: medium;\">\n");
      out.write("         <input type=\"text\" placeholder=\"State (Required)\"  name=\"state\" style=\"height: 50px; width: 90%; margin-top: 30px; font-size: medium;\">\n");
      out.write("          <input type=\"text\" placeholder=\"Address (Required)\" name=\"address\"  style=\"height: 50px; width: 90%; margin-top: 30px; font-size: medium;\">\n");
      out.write("          <p>check your address</p>\n");
      out.write("          <button style=\"width: 100%; height: 30px; background-color: orangered; font-size: medium; margin-top: 20px; border-color: transparent;\">Buy Now</button>\n");
      out.write("    </div>\n");
      out.write("   </form>\n");
      out.write("</body>\n");
      out.write("</html>");
    } catch (Throwable t) {
      if (!(t instanceof SkipPageException)){
        out = _jspx_out;
        if (out != null && out.getBufferSize() != 0)
          out.clearBuffer();
        if (_jspx_page_context != null) _jspx_page_context.handlePageException(t);
        else throw new ServletException(t);
      }
    } finally {
      _jspxFactory.releasePageContext(_jspx_page_context);
    }
  }
}
