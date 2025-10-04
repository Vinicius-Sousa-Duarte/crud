<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>

<!DOCTYPE html>
<html>
<head>
    <title>Consulta de Produtos</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body>
    <div class="container">
        
        <jsp:include page="header.jsp" />
       
        <div class="table-container">
            <h2>Produtos Cadastrados</h2>
            <table>
                <thead>
                    <tr>
                        <th>ID</th>
                        <th>Descrição</th>
                        <th>Cód. Barras</th>
                        <th>Preço Custo</th>
                        <th>Preço Venda</th>
                        <th>Estoque Atual</th>
                        <th>Unidade</th>
                        <th style="width: 240px;">Ações</th>
                    </tr>
                </thead>
                <tbody>
                    <c:if test="${empty listaProdutos}">
                        <tr>
                            <td colspan="8" style="text-align: center;">Nenhum produto cadastrado.</td>
                        </tr>
                    </c:if>

                    <c:forEach var="produto" items="${listaProdutos}">
                        <tr>
                            <td>${produto.id}</td>
                            <td>${produto.descricao}</td>
                            <td>${produto.codigoBarras}</td>
                            <td><fmt:formatNumber value="${produto.precoCusto}" type="currency" currencySymbol="R$ "/></td>
                            <td><fmt:formatNumber value="${produto.precoVenda}" type="currency" currencySymbol="R$ "/></td>
                            <td>${produto.estoqueAtual}</td>
                            <td>${produto.unidade}</td>
                            <td>
                                <c:choose>
                                    <c:when test="${usuarioLogado.perfil == 'ADMINISTRADOR'}">
                                        <a href="produtos?action=editar&id=${produto.id}">Editar</a>
                                        <a href="produtos?action=excluir&id=${produto.id}" onclick="return confirm('Tem certeza?')">Excluir</a>
                                        <%-- ADICIONADO: Link de estoque para o Admin --%>
                                        <a href="produtos?action=formGerenciarEstoque&id=${produto.id}">Estoque</a>
                                    </c:when>
                                    <c:when test="${usuarioLogado.perfil == 'ESTOQUISTA'}">
                                        <%-- CORRIGIDO: Link agora é funcional --%>
                                        <a href="produtos?action=formGerenciarEstoque&id=${produto.id}">Gerenciar Estoque</a>
                                    </c:when>
                                    <c:otherwise>
                                        <span style="color: var(--subtle-text-color);">Apenas consulta</span>
                                    </c:otherwise>
                                </c:choose>
                            </td>
                        </tr>
                    </c:forEach>
                </tbody>
            </table>
        </div>
    </div>
</body>
</html>