package org.jsp;

import java.io.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/result")
public class ResultServlet extends HttpServlet {

    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws IOException {

        res.setContentType("text/html");
        PrintWriter out = res.getWriter();

        int n1 = Integer.parseInt(req.getParameter("n1"));
        int n2 = Integer.parseInt(req.getParameter("n2"));
        String op = req.getParameter("op");

        int result = 0;
        if (op.equals("add")) result = n1 + n2;
        else if (op.equals("sub")) result = n1 - n2;
        else if (op.equals("mul")) result = n1 * n2;
        else if (op.equals("div")) result = n1 / n2;

        out.println("<html><head>");
        out.println("<title>Result</title>");
        out.println("<link rel='stylesheet' href='style.css'>");
        out.println("</head><body>");

        out.println("<div class='container'>");
        out.println("<div class='header'>Welcome To Final Result Page</div>");

        out.println("<h2>Result is : " + result + "</h2>");

        out.println("<form action='index.html' method='get'>");
        out.println("<button>Home</button>");
        out.println("</form>");

        out.println("</div></body></html>");
    }
}
