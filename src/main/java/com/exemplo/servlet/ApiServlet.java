package com.exemplo.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet(name = "ApiServlet", urlPatterns = {"/api/dados"})
public class ApiServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("application/json;charset=UTF-8");

        PrintWriter out = response.getWriter();

        // Simulando uma resposta JSON
        String json = """
                {
                    "status": "success",
                    "mensagem": "API funcionando!",
                    "dados": {
                        "usuarios": 150,
                        "produtos": 89,
                        "vendas": 234
                    },
                    "timestamp": "%s"
                }
                """.formatted(System.currentTimeMillis());

        out.print(json);
        out.flush();
    }
}