<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<!DOCTYPE html>
<html>
<head>
    <title>Gerenciamento de Perfis</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body>
    <div class="container">
        
        <jsp:include page="header.jsp" />

        <div class="table-container">
            <div style="display: flex; justify-content: space-between; align-items: center;">
                <h2>Usuários do Sistema</h2>
                <a href="usuarios?action=novo" style="text-decoration: none;"><button type="button">Novo Usuário</button></a>
            </div>
            
            <c:if test="${param.error == 'autodelete'}">
                <p style="color: #dc3545; background-color: #f8d7da; border: 1px solid #f5c6cb; padding: 10px; border-radius: 8px; margin-bottom: 15px; text-align: center;">Você não pode excluir seu próprio usuário.</p>
            </c:if>

            <table>
                <thead>
                    <tr>
                        <th>ID</th>
                        <th>Login</th>
                        <th>Perfil</th>
                        <th>Ações</th>
                    </tr>
                </thead>
                <tbody>
                    <c:forEach var="usuario" items="${listaUsuarios}">
                        <tr>
                            <td>${usuario.id}</td>
                            <td>${usuario.login}</td>
                            <td>${usuario.perfil}</td>
                            <td>
                                <a href="usuarios?action=editar&id=${usuario.id}">Editar</a>
                                <c:if test="${usuarioLogado.id != usuario.id}">
                                     <a href="usuarios?action=excluir&id=${usuario.id}" onclick="return confirm('Tem certeza?')">Excluir</a>
                                </c:if>
                            </td>
                        </tr>
                    </c:forEach>
                </tbody>
            </table>
        </div>
    </div>
</body>
</html>