package org.jsp;

import java.io.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/add")
public class AdditionServlet extends HttpServlet {

    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws IOException {

        res.setContentType("text/html");
        PrintWriter out = res.getWriter();

        out.println("<html><head>");
        out.println("<title>Add</title>");
        out.println("<link rel='stylesheet' href='style.css'>");
        out.println("</head><body>");

        out.println("<div class='container'>");

        out.println("<div class='header'>Welcome To Addition Page</div>");

        /* 🔹 Navigation buttons */

        out.println("<form class='nav-form' action='sub'><button>Sub</button></form>");
        out.println("<form class='nav-form' action='mul'><button>Mul</button></form>");
        out.println("<form class='nav-form' action='div'><button>Div</button></form>");

        out.println("<br><br>");

        /* 🔹 Operation form */
        out.println("<form action='result' method='post'>");
        out.println("<input type='text' name='n1' placeholder='Enter number 1'><br>");
        out.println("<input type='text' name='n2' placeholder='Enter number 2'><br>");
        out.println("<input type='hidden' name='op' value='add'>");
        out.println("<button>Add</button>");
        out.println("</form>");

        out.println("</div></body></html>");
    }
}
