<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <c:set var="formTitle" value="${empty usuario ? 'Cadastrar Novo Usuário' : 'Editar Usuário'}" />
    <title>${formTitle}</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body>
    <div class="container">
        <div class="form-container">
            <h2>${formTitle}</h2>
            <form action="usuarios" method="post">
                <c:if test="${not empty usuario}">
                    <input type="hidden" name="id" value="${usuario.id}">
                </c:if>

                <div class="form-group">
                    <label for="login">Login:</label>
                    <input type="text" id="login" name="login" value="${usuario.login}" required>
                </div>
                <div class="form-group">
                    <label for="senha">Senha:</label>
                    <input type="password" id="senha" name="senha" ${empty usuario ? 'required' : ''} 
                           placeholder="${not empty usuario ? 'Deixe em branco para não alterar' : ''}">
                </div>
                <div class="form-group">
                    <label for="perfil">Perfil:</label>
                    <select id="perfil" name="perfil" required>
                        <c:forEach var="perfil" items="${perfis}">
                            <option value="${perfil}" ${usuario.perfil == perfil ? 'selected' : ''}>${perfil}</option>
                        </c:forEach>
                    </select>
                </div>

                <div class="form-actions">
                    <a href="usuarios" style="text-decoration: none;"><button type="button" class="reset">Cancelar</button></a>
                    <button type="submit">Salvar</button>
                </div>
            </form>
        </div>
    </div>
</body>
</html>