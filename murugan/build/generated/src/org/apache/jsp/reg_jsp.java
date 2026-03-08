package org.apache.jsp;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.jsp.*;

public final class reg_jsp extends org.apache.jasper.runtime.HttpJspBase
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
      out.write("    <link rel=\"stylesheet\" href=\"login.css\">\n");
      out.write("</head>\n");
      out.write("<body id=\"body\">\n");
      out.write("    <div id=\"div\">\n");
      out.write("        <form action=\"regdb.jsp\" method=\"post\">\n");
      out.write("    <h1 id=\"lab\">login</h1>\n");
      out.write("    <p id=\"tag\">please enter your phone number and password</p>\n");
      out.write("     <input type=\"number\" id=\"inputbox\" placeholder=\"Phone Number\" name=\"phone_number\" style=\"margin-top: 30px; margin-left: 70px;\"><br>\n");
      out.write("     <input type=\"password\" id=\"pass\" placeholder=\"password\" name=\"password\" style=\"margin-top: 40px; margin-left: 70px;\">\n");
      out.write("     <input type=\"checkbox\" id=\"show\" onclick=\"show1()\">\n");
      out.write("     <script>\n");
      out.write("     function show1(){\n");
      out.write("     var x=document.getElementById('pass');\n");
      out.write("     if(x.type===\"password\"){\n");
      out.write("        x.type=\"text\";\n");
      out.write("     }\n");
      out.write("     else{\n");
      out.write("     x.type=\"password\";\n");
      out.write("     }\n");
      out.write("     }\n");
      out.write("     </script>\n");
      out.write("     <p id=\"a\">show</p>\n");
      out.write("     <input type=\"submit\" value=\"register\" id=\"register\" onclick=\"register\">\n");
      out.write("     \n");
      out.write("     </form>\n");
      out.write("    </div>\n");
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
