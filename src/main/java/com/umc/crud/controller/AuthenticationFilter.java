package com.umc.crud.controller;

import com.umc.crud.model.Perfil;
import com.umc.crud.model.Usuario;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.util.Arrays;
import java.util.List;

@WebFilter("/*") // Intercepta todas as requisições
public class AuthenticationFilter implements Filter {

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {
        
        HttpServletRequest httpRequest = (HttpServletRequest) request;
        HttpServletResponse httpResponse = (HttpServletResponse) response;
        String uri = httpRequest.getRequestURI();
        String contextPath = httpRequest.getContextPath();

        // Libera o acesso a recursos públicos (login, css, js, etc.)
        if (uri.endsWith("/login") || uri.endsWith(".css") || uri.endsWith(".js")) {
            chain.doFilter(request, response);
            return;
        }

        HttpSession session = httpRequest.getSession(false);

        // Se não há sessão ou usuário logado, redireciona para o login
        if (session == null || session.getAttribute("usuarioLogado") == null) {
            httpResponse.sendRedirect(contextPath + "/login");
            return;
        }

        // --- LÓGICA DE AUTORIZAÇÃO REESTRUTURADA ---
        Usuario usuarioLogado = (Usuario) session.getAttribute("usuarioLogado");
        boolean autorizado = false;

        // REGRA 1: Administrador tem acesso a tudo.
        if (usuarioLogado.getPerfil() == Perfil.ADMINISTRADOR) {
            autorizado = true;
        } else {
            // REGRA 2: Lógica para outros perfis, separada por contexto (URI)
            if (uri.contains("/produtos")) {
                // ---- Permissões para a área de PRODUTOS ----
                String action = httpRequest.getParameter("action");
                if (action == null) action = "listar"; // Ação padrão

                Perfil perfil = usuarioLogado.getPerfil();
                if (perfil == Perfil.ESTOQUISTA) {
                    // CORREÇÃO AQUI: "salvarEstoque" foi alterado para "atualizarEstoque"
                    List<String> acoesPermitidas = Arrays.asList("listar", "formGerenciarEstoque", "atualizarEstoque");
                    if (acoesPermitidas.contains(action)) autorizado = true;
                } else if (perfil == Perfil.VENDEDOR) {
                    if ("listar".equals(action)) autorizado = true;
                }
            } else if (uri.contains("/usuarios")) {
                // ---- Permissões para a área de USUÁRIOS ----
                // Se não for admin (verificado na REGRA 1), ninguém mais pode acessar.
                autorizado = false;
            } else if (uri.endsWith("/logout") || uri.equals(contextPath + "/")) {
                // ---- Permissões para Logout e página inicial ----
                // Qualquer usuário logado pode fazer logout ou acessar a página inicial
                autorizado = true;
            }
        }

        // --- Resultado da Autorização ---
        if (autorizado) {
            chain.doFilter(request, response); // Usuário autorizado, continua a requisição.
        } else {
            // Se não estiver autorizado, envia erro 403 (Acesso Proibido).
            httpResponse.sendError(HttpServletResponse.SC_FORBIDDEN, "Acesso Negado");
        }
    }
}