package com.exemplo.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet(name = "HelloServlet", urlPatterns = {"/hello", "/"})
public class HelloServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html;charset=UTF-8");

        PrintWriter out = response.getWriter();
        out.println("<!DOCTYPE html>");
        out.println("<html>");
        out.println("<head>");
        out.println("<title>Meu Projeto Tomcat</title>");
        out.println("<style>");
        out.println("body { font-family: Arial, sans-serif; margin: 50px; background: #f0f0f0; }");
        out.println(".container { background: white; padding: 30px; border-radius: 10px; box-shadow: 0 2px 10px rgba(0,0,0,0.1); }");
        out.println("h1 { color: #ff6600; }");
        out.println(".info { background: #e8f5e9; padding: 15px; border-radius: 5px; margin: 20px 0; }");
        out.println("</style>");
        out.println("</head>");
        out.println("<body>");
        out.println("<div class='container'>");
        out.println("<h1>🚀 Bem-vindo ao Tomcat!</h1>");
        out.println("<p>Seu servidor está funcionando perfeitamente!</p>");
        out.println("<div class='info'>");
        out.println("<h3>Informações da Requisição:</h3>");
        out.println("<p><strong>Método:</strong> " + request.getMethod() + "</p>");
        out.println("<p><strong>URI:</strong> " + request.getRequestURI() + "</p>");
        out.println("<p><strong>Hora do servidor:</strong> " + new java.util.Date() + "</p>");
        out.println("</div>");
        out.println("<p><a href='/api/dados'>Ver API de Dados</a></p>");
        out.println("</div>");
        out.println("</body>");
        out.println("</html>");
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        doGet(request, response);
    }
}