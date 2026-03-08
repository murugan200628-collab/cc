package org.apache.jsp;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.jsp.*;

public final class product_jsp extends org.apache.jasper.runtime.HttpJspBase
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
      out.write("</head>\n");
      out.write("<body>\n");
      out.write("    <h3 style=\"font-size: 20px;\">popular products</h3>\n");
      out.write("    <div style=\"display: flex; flex-wrap: wrap; gap: 100px;\">\n");
      out.write("<div style=\"border: 2px solid red; height: 350px; width: 200px; background-color: black; border-radius: 20px;\">\n");
      out.write("    <img src=\"https://encrypted-tbn3.gstatic.com/shopping?q=tbn:ANd9GcT-g4Rg-eWhUJvnlRo2hP0feUCK29UksNFOR-_s6RIpBWyG1awwCS95PeuTCCO276MQn2fFI78djCk4UP3mJoFFreLUnrAE67exWA7tQMflh5KUq05R4ssk\" alt=\"\" style=\"width: 200px; height: 200px; border-top-left-radius: 20px; border-top-right-radius: 20px;\">\n");
      out.write("    <h3 style=\"color: white; margin-left: 10px;\">red tape sneakers</h3>\n");
      out.write("    <p style=\"color: white; margin-left: 10px;\">₹1100</p>\n");
      out.write("    <a href=\"button.jsp\"><button style=\"color: black; width: 200px; height: 55px; border-bottom-left-radius: 20px; border-bottom-right-radius: 20px; font-size: large;\">Buy</button></a>\n");
      out.write("    </div>\n");
      out.write("\n");
      out.write("    <div style=\"border: 2px solid red; height: 350px; width: 200px; background-color: black; border-radius: 20px;\">\n");
      out.write("    <img src=\"https://encrypted-tbn1.gstatic.com/shopping?q=tbn:ANd9GcTa9weh5uAnFHmB0ld-__BMrT8aHLULTbseYJT7e2kA0_8QSlrE3ZpuQ4d1nFArxMT2rvM1xGVWiOsusiXyEjkTTFy_Ryxu1IQL9cpwXmY\" alt=\"\" style=\"width: 200px; height: 200px; border-top-left-radius: 20px; border-top-right-radius: 20px;\">\n");
      out.write("    <h3 style=\"color: white; margin-left: 10px;\">pro running shoe</h3>\n");
      out.write("    <p style=\"color: white; margin-left: 10px;\">₹2900</p>\n");
      out.write("    <a href=\"button.jsp\"><button style=\"color: black; width: 200px; height: 55px; border-bottom-left-radius: 20px; border-bottom-right-radius: 20px; font-size: large;\">Buy</button></a>\n");
      out.write("    </div>\n");
      out.write("\n");
      out.write("    <div style=\"border: 2px solid red; height: 350px; width: 200px; background-color: black; border-radius: 20px;\">\n");
      out.write("    <img src=\"https://encrypted-tbn0.gstatic.com/shopping?q=tbn:ANd9GcTpezIdRCJ2xism4MBhASVVVs-Q5_yqZZTQQuSBcFXcSONV8UrJNEzKehaCLao91u5kAfJnlRSePodgZQxjQf9H7I1AKbp-wfqjpcLsylSFF8yy2t_o2jEI\" alt=\"\" style=\"width: 200px; height: 200px; border-top-left-radius: 20px; border-top-right-radius: 20px;\">\n");
      out.write("    <h3 style=\"color: white; margin-left: 10px;\">white tape  sneaker</h3>\n");
      out.write("    <p style=\"color: white; margin-left: 10px;\">₹1900</p>\n");
      out.write("    <a href=\"button.jsp\"><button style=\"color: black; width: 200px; height: 55px; border-bottom-left-radius: 20px; border-bottom-right-radius: 20px; font-size: large;\">Buy</button></a>\n");
      out.write("    </div>\n");
      out.write("\n");
      out.write("    <div style=\"border: 2px solid red; height: 350px; width: 200px; background-color: black; border-radius: 20px;\">\n");
      out.write("    <img src=\"https://encrypted-tbn0.gstatic.com/shopping?q=tbn:ANd9GcSaoeitSwBZ8r3k_kJfhUTlc-4Lt3m0LUmVCL8d45a9cOMOICm_g9AlXryHuK2T1YB38t7UKfV3VUontB0i_TXJhtgAOViEakLN9gLq9_MhhOQipkxk-e1Jeg\" alt=\"\" style=\"width: 200px; height: 200px; border-top-left-radius: 20px; border-top-right-radius: 20px;\">\n");
      out.write("    <h3 style=\"color: white; margin-left: 10px;\">solid sneaker</h3>\n");
      out.write("    <p style=\"color: white; margin-left: 10px;\">₹3999</p>\n");
      out.write("    <a href=\"button.jsp\"><button style=\"color: black; width: 200px; height: 55px; border-bottom-left-radius: 20px; border-bottom-right-radius: 20px; font-size: large;\">Buy</button></a>\n");
      out.write("    </div>\n");
      out.write("\n");
      out.write("    <div style=\"border: 2px solid red; height: 350px; width: 200px; background-color: black; border-radius: 20px;\">\n");
      out.write("    <img src=\"https://encrypted-tbn2.gstatic.com/shopping?q=tbn:ANd9GcRNSoegLDtJEk6ZdhvvvtyTvSEwwv2RYyGhtjXIvhwRvL6OUo3ZvGTrZXlyIo3xzofExrWmocw4h3xF-yhzT50vcGsW2gsKXj7cSAfW2iGeWyTAaSQ1NvyAUw\" alt=\"\" style=\"width: 200px; height: 200px; border-top-left-radius: 20px; border-top-right-radius: 20px;\">\n");
      out.write("    <h3 style=\"color: white; margin-left: 10px;\">vitalli sneaker</h3>\n");
      out.write("    <p style=\"color: white; margin-left: 10px;\">₹999</p>\n");
      out.write("    <a href=\"button.jsp\"><button style=\"color: black; width: 200px; height: 55px; border-bottom-left-radius: 20px; border-bottom-right-radius: 20px; font-size: large;\">Buy</button></a>\n");
      out.write("    </div>\n");
      out.write("\n");
      out.write("    <div style=\"border: 2px solid red; height: 350px; width: 200px; background-color: black; border-radius: 20px;\">\n");
      out.write("    <img src=\"https://encrypted-tbn2.gstatic.com/shopping?q=tbn:ANd9GcQQeY5FwVkdMp97HW_vWNM8ygxZElVtliyiw9q8UfciG3IhqwLlRzeRgEU2h5dYl0arhsjJI4VmRMsrhUquH8ABFfevhAVK5-lhiRFvofu4Ek_HH3ngGHzUhQ\" alt=\"\" style=\"width: 200px; height: 200px; border-top-left-radius: 20px; border-top-right-radius: 20px;\">\n");
      out.write("    <h3 style=\"color: white;margin-left: 10px;\">running shoe</h3>\n");
      out.write("    <p style=\"color: white; margin-left: 10px;\">₹1999</p>\n");
      out.write("    <a href=\"button.jsp\"><button style=\"color: black; width: 200px; height: 55px; border-bottom-left-radius: 20px; border-bottom-right-radius: 20px; font-size: large;\">Buy</button></a>\n");
      out.write("    </div>\n");
      out.write("\n");
      out.write("    <div style=\"border: 2px solid red; height: 350px; width: 200px; background-color: black; border-radius: 20px;\">\n");
      out.write("    <img src=\"https://encrypted-tbn3.gstatic.com/shopping?q=tbn:ANd9GcRaX-YLdUSx619dfB-mdoIZTXpSAjmINMmET4SHr1kHkcss5O1SBpzWmEaQQU5ZsAcQT-Sjt6oJSATdzGjwOTccpJYu38bl8rnnD1J3EDyGtEE7LZT07FeQ2A\" alt=\"\" style=\"width: 200px; height: 200px; border-top-left-radius: 20px; border-top-right-radius: 20px;\">\n");
      out.write("    <h3 style=\"color: white; margin-left: 10px;\">mens sneaker</h3>\n");
      out.write("    <p style=\"color: white; margin-left: 10px;\">₹2999</p>\n");
      out.write("    <a href=\"button.jsp\"><button style=\"color: black; width: 200px; height: 55px; border-bottom-left-radius: 20px; border-bottom-right-radius: 20px; font-size: large;\">Buy</button></a>\n");
      out.write("    </div>\n");
      out.write("\n");
      out.write("    <div style=\"border: 2px solid red; height: 350px; width: 200px; background-color: black; border-radius: 20px;\">\n");
      out.write("    <img src=\"https://encrypted-tbn1.gstatic.com/shopping?q=tbn:ANd9GcSZ3kxMq6G2U-rQBZlk5wBGxpwfsUNFKdw4WgEONM7Vf0iLtLWuznesy5Ybd7PJciltFQExk1YQfKUTt3y_WTgaUZsn96vwCuo5AW6im8c\" alt=\"\" style=\"width: 200px; height: 200px; border-top-left-radius: 20px; border-top-right-radius: 20px;\">\n");
      out.write("    <h3 style=\"color: white; margin-left: 10px; \">mens ASEND sneaker</h3>\n");
      out.write("    <p style=\"color: white; margin-left: 10px;\">₹1999</p>\n");
      out.write("    <a href=\"button.jsp\"><button style=\"color: black; width: 200px; height: 55px; border-bottom-left-radius: 20px; border-bottom-right-radius: 20px; font-size: large;\">Buy</button></a>\n");
      out.write("    </div>\n");
      out.write("    </div>\n");
      out.write("</body>\n");
      out.write("</html>\n");
      out.write("\n");
      out.write("\n");
      out.write("\n");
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
