package org.jsp;

import java.io.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/mul")
public class MultiplicationServlet extends HttpServlet {

    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws IOException {

        res.setContentType("text/html");
        PrintWriter out = res.getWriter();

        out.println("<html><head>");
        out.println("<title>Mul</title>");
        out.println("<link rel='stylesheet' href='style.css'>");
        out.println("</head><body>");

        out.println("<div class='container'>");

        out.println("<div class='header'>Welcome To Multiplication Page</div>");

        out.println("<form class='nav-form' action='add'><button>Add</button></form>");
        out.println("<form class='nav-form' action='sub'><button>Sub</button></form>");
        
        out.println("<form class='nav-form' action='div'><button>Div</button></form>");

        out.println("<br><br>");

        out.println("<form action='result' method='post'>");
        out.println("<input type='text' name='n1' placeholder='Enter number 1'><br>");
        out.println("<input type='text' name='n2' placeholder='Enter number 2'><br>");
        out.println("<input type='hidden' name='op' value='mul'>");
        out.println("<button>Mul</button>");
        out.println("</form>");

        out.println("</div></body></html>");
    }
}
