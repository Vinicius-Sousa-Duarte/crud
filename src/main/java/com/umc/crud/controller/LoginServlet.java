package com.umc.crud.controller;

import com.umc.crud.dao.UsuarioDAO;
import com.umc.crud.model.Usuario;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {
    private UsuarioDAO usuarioDAO = new UsuarioDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.getRequestDispatcher("login.jsp").forward(req, resp);
    }
    
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String login = req.getParameter("login");
        String senha = req.getParameter("senha");

        Usuario usuario = usuarioDAO.findByLoginAndSenha(login, senha);

        if (usuario != null) {
            // Usuário autenticado com sucesso
            HttpSession session = req.getSession();
            session.setAttribute("usuarioLogado", usuario);
            resp.sendRedirect("produtos"); // Redireciona para a lista de produtos
        } else {
            // Falha na autenticação
            req.setAttribute("errorMessage", "Usuário ou senha inválidos.");
            req.getRequestDispatcher("login.jsp").forward(req, resp);
        }
    }
}