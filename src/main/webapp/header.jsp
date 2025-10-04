<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<%-- Bloco do Header: Informações do Usuário e Logout --%>
<div style="display: flex; justify-content: space-between; align-items: center; padding: 15px 40px; background-color: var(--bg-color); border-bottom: 1px solid var(--border-color);">
    <span style="font-weight: 500;">
        Olá, <c:out value="${usuarioLogado.login}"/> 
        (<span style="font-weight: bold; color: var(--primary-color);">${usuarioLogado.perfil}</span>)
    </span>
    <a href="logout" style="color: #c0392b; text-decoration: none; font-weight: 500;">Sair</a>
</div>

<nav class="tabs">
    <a href="produtos?action=listar" 
       class="${pageContext.request.servletPath.contains('/produtos') && (empty param.action || param.action == 'listar') ? 'active' : ''}">
       Consulta de Produtos
    </a>

    <c:if test="${usuarioLogado.perfil == 'ADMINISTRADOR'}">
        <a href="produtos?action=novo"
           class="${pageContext.request.servletPath.contains('/produtos') && (param.action == 'novo' || param.action == 'editar') ? 'active' : ''}">
           Cadastro de Produtos
        </a>
        <a href="usuarios?action=listar" 
           class="${pageContext.request.servletPath.contains('/usuarios') ? 'active' : ''}">
           Gerenciar Perfis
        </a>
    </c:if>
</nav>