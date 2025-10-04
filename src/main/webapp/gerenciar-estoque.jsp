<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<!DOCTYPE html>
<html>
<head>
    <title>Gerenciamento de Estoque</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body>
    <div class="container">
        <div class="form-container">
            <h2>Gerenciamento de Estoque</h2>

            <fieldset disabled style="border: 1px solid #ddd; padding: 20px; border-radius: 8px; margin-bottom: 20px;">
                <legend>Produto Selecionado</legend>
                <div class="form-row">
                    <div class="form-group" style="flex: 2;">
                        <label>Descrição</label>
                        <input type="text" value="${produto.descricao}" readonly>
                    </div>
                    <div class="form-group">
                        <label>Estoque Atual</label>
                        <input type="text" value="${produto.estoqueAtual} ${produto.unidade}" readonly>
                    </div>
                </div>
            </fieldset>

            <form action="produtos" method="post">
                <input type="hidden" name="action" value="atualizarEstoque">
                <input type="hidden" name="id" value="${produto.id}">

                <div class="form-group">
                    <label for="quantidade">Quantidade a Adicionar/Remover:</label>
                    <input type="number" id="quantidade" name="quantidade" 
                           placeholder="Use um número negativo para remover (ex: -10)" required
                           style="font-size: 1.2em; text-align: center;">
                    <small style="color: #666;">Para adicionar 5 itens, digite: <strong>5</strong>. Para remover 3 itens, digite: <strong>-3</strong>.</small>
                </div>
                
                <div class="form-actions">
                    <a href="produtos" style="text-decoration: none;"><button type="button" class="reset">Cancelar</button></a>
                    <button type="submit">Atualizar Estoque</button>
                </div>
            </form>
        </div>
    </div>
</body>
</html>