package com.umc.crud.controller;

import com.umc.crud.dao.UsuarioDAO;
import com.umc.crud.model.Perfil;
import com.umc.crud.model.Usuario;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.List;

@WebServlet("/usuarios")
public class UsuarioServlet extends HttpServlet {
    private UsuarioDAO usuarioDAO = new UsuarioDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String action = req.getParameter("action");
        if (action == null) {
            action = "listar";
        }
        switch (action) {
            case "novo":
                exibirFormularioNovo(req, resp);
                break;
            case "editar":
                exibirFormularioEdicao(req, resp);
                break;
            case "excluir":
                excluirUsuario(req, resp);
                break;
            default:
                listarUsuarios(req, resp);
                break;
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        salvarUsuario(req, resp);
    }
    
    private void listarUsuarios(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        List<Usuario> usuarios = usuarioDAO.findAll();
        req.setAttribute("listaUsuarios", usuarios);
        req.getRequestDispatcher("gerenciar-usuarios.jsp").forward(req, resp);
    }
    
    private void exibirFormularioNovo(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.setAttribute("perfis", Perfil.values());
        req.getRequestDispatcher("form-usuario.jsp").forward(req, resp);
    }
    
    private void exibirFormularioEdicao(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        int id = Integer.parseInt(req.getParameter("id"));
        Usuario usuario = usuarioDAO.findById(id);
        req.setAttribute("usuario", usuario);
        req.setAttribute("perfis", Perfil.values());
        req.getRequestDispatcher("form-usuario.jsp").forward(req, resp);
    }
    
    private void salvarUsuario(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        String idStr = req.getParameter("id");
        String login = req.getParameter("login");
        String senha = req.getParameter("senha");
        String perfilStr = req.getParameter("perfil");

        Usuario usuario = new Usuario();
        usuario.setLogin(login);
        usuario.setSenha(senha);
        usuario.setPerfil(Perfil.valueOf(perfilStr));

        if (idStr != null && !idStr.isEmpty()) {
            usuario.setId(Integer.parseInt(idStr));
        }

        usuarioDAO.save(usuario);
        resp.sendRedirect("usuarios");
    }
    
    private void excluirUsuario(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        int id = Integer.parseInt(req.getParameter("id"));
        Usuario usuarioLogado = (Usuario) req.getSession().getAttribute("usuarioLogado");

        // Regra de segurança para não se auto-deletar
        if(id == usuarioLogado.getId()) {
            resp.sendRedirect("usuarios?error=autodelete");
            return;
        }
        
        usuarioDAO.deleteById(id);
        resp.sendRedirect("usuarios");
    }
}