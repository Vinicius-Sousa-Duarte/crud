<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<!DOCTYPE html>
<html>
    <head>
        <%-- O título da página muda se estivermos editando ou criando um novo produto --%>
        <c:choose>
            <c:when test="${not empty produto}">
                <title>Editar Produto</title>
            </c:when>
            <c:otherwise>
                <title>Cadastro de Produtos</title>
            </c:otherwise>
        </c:choose>
        <link rel="stylesheet" href="css/style.css">
    </head>
    <body>
        <div class="container">

            <jsp:include page="header.jsp" />

            <div class="form-container">
                <c:choose>
                    <c:when test="${not empty produto}">
                        <h2>Editar Produto</h2>
                    </c:when>
                    <c:otherwise>
                        <h2>Cadastro de Produtos</h2>
                    </c:otherwise>
                </c:choose>

                <form action="produtos" method="post">
                    <%-- Se estiver editando, envia um parâmetro "id" oculto --%>
                    <c:if test="${not empty produto}">
                        <input type="hidden" name="id" value="${produto.id}" />
                    </c:if>

                    <fieldset>
                        <legend>Tipo</legend>
                        <%-- A opção correta é marcada automaticamente ao editar --%>
                        <input type="radio" id="tipo1" name="tipo" value="Produto Simples" ${produto.tipo == 'Produto Simples' || empty produto ? 'checked' : ''}><label for="tipo1">Produto Simples</label>
                        <input type="radio" id="tipo2" name="tipo" value="Produto C/ Retorno de Vasilhame" ${produto.tipo == 'Produto C/ Retorno de Vasilhame' ? 'checked' : ''}><label for="tipo2">Produto C/ Retorno de Vasilhame</label>
                        <input type="radio" id="tipo3" name="tipo" value="Servico" ${produto.tipo == 'Servico' ? 'checked' : ''}><label for="tipo3">Serviço</label>
                        <input type="radio" id="tipo4" name="tipo" value="Vasilhame" ${produto.tipo == 'Vasilhame' ? 'checked' : ''}><label for="tipo4">Vasilhame</label>
                    </fieldset>

                    <div class="form-row">
                        <div class="form-group">
                            <label for="codigoBarras">Código / Código de Barras</label>
                            <input type="text" id="codigoBarras" name="codigoBarras" value="${produto.codigoBarras}">
                        </div>
                        <div class="form-group">
                            <label for="ordemLista">Ordem na lista</label>
                            <input type="number" id="ordemLista" name="ordemLista" value="${produto.ordemLista}">
                        </div>
                        <div class="form-group">
                            <label for="ncm">NCM</label>
                            <input type="text" id="ncm" name="ncm" value="${produto.ncm}">
                        </div>
                        <div class="form-group">
                            <label for="peso">Peso (Kg)</label>
                            <input type="number" step="0.001" id="peso" name="peso" value="${produto.peso}">
                        </div>
                    </div>

                    <div class="form-row">
                         <div class="form-group" style="flex-grow: 3;">
                            <label for="descricao">Descrição do Produto</label>
                            <input type="text" id="descricao" name="descricao" value="${produto.descricao}" required>
                        </div>
                        <div class="form-group">
                            <label for="unidade">Unidade</label>
                            <input type="text" id="unidade" name="unidade" value="${not empty produto ? produto.unidade : 'UN'}">
                        </div>
                    </div>

                    <div class="form-row">
                        <div class="form-group">
                            <label for="precoCusto">Preço Custo</label>
                            <input type="number" step="0.01" id="precoCusto" name="precoCusto" value="${produto.precoCusto}">
                        </div>
                        <div class="form-group">
                            <label for="precoVenda">Preço Venda</label>
                            <input type="number" step="0.01" id="precoVenda" name="precoVenda" value="${produto.precoVenda}">
                        </div>
                        <div class="form-group">
                            <label for="lucro">Lucro (%)</label>
                            <input type="text" id="lucro" name="lucro" value="${produto.calcularLucro()}%" readonly style="background-color: #eee;">
                        </div>
                        <div class="form-group">
                            <label for="valorMinimo">Valor Min.</label>
                            <input type="number" step="0.01" id="valorMinimo" name="valorMinimo" value="${produto.valorMinimo}">
                        </div>
                        <div class="form-group">
                            <label for="valorMaximo">Valor Max.</label>
                            <input type="number" step="0.01" id="valorMaximo" name="valorMaximo" value="${produto.valorMaximo}">
                        </div>
                    </div>

                    <fieldset>
                        <legend>Estoque</legend>
                        <div class="form-row">
                            <div class="form-group form-group-checkbox">
                                 <input type="checkbox" id="controlarEstoque" name="controlarEstoque" ${produto.controlarEstoque ? 'checked' : ''}>
                                 <label for="controlarEstoque">Controlar Estoque?</label>
                            </div>
                            <div class="form-group">
                                <label for="estoqueMinimo">Estoque Mínimo</label>
                                <input type="number" id="estoqueMinimo" name="estoqueMinimo" value="${produto.estoqueMinimo}">
                            </div>
                            <div class="form-group">
                                <label for="estoqueAtual">Estoque Atual</label>
                                <input type="number" id="estoqueAtual" name="estoqueAtual" value="${produto.estoqueAtual}">
                            </div>
                        </div>
                    </fieldset>

                    <div class="form-actions">
                        <button type="submit">Salvar</button>
                        <button type="reset">Limpar</button>
                    </div>
                </form>
            </div>
        </div>
        <script src="js/scripts.js"></script>
    </body>
</html>