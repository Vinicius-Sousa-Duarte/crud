package com.umc.crud.controller;

import com.umc.crud.dao.ProdutoDAO;
import com.umc.crud.model.Produto;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.math.BigDecimal;
import java.util.List;

@WebServlet("/produtos")
public class ProdutoServlet extends HttpServlet {
    private ProdutoDAO produtoDAO = new ProdutoDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String action = req.getParameter("action");
        if (action == null) {
            action = "listar";
        }

        try {
            switch (action) {
                case "novo":
                    exibirFormularioNovo(req, resp);
                    break;
                case "editar":
                    exibirFormularioEdicao(req, resp);
                    break;
                case "excluir":
                    excluirProduto(req, resp);
                    break;
                case "formGerenciarEstoque":
                    exibirFormularioEstoque(req, resp);
                    break;
                case "listar":
                default:
                    listarProdutos(req, resp);
                    break;
            }
        } catch (Exception e) {
            throw new ServletException(e);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        // --- MÉTODO doPost MODIFICADO ---
        String action = req.getParameter("action");
        
        // Se nenhuma ação for especificada no post, o padrão é salvar o produto.
        if (action == null) {
            action = "salvar";
        }

        try {
            switch (action) {
                case "atualizarEstoque":
                    atualizarEstoque(req, resp);
                    break;
                case "salvar":
                default:
                    salvarProduto(req, resp);
                    break;
            }
        } catch (Exception e) {
            throw new ServletException("Erro ao processar requisição POST", e);
        }
    }
    
    // --- MÉTODOS DE AÇÃO ---

    private void listarProdutos(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        List<Produto> produtos = produtoDAO.findAll();
        req.setAttribute("listaProdutos", produtos);
        RequestDispatcher dispatcher = req.getRequestDispatcher("consulta.jsp");
        dispatcher.forward(req, resp);
    }

    private void exibirFormularioNovo(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        RequestDispatcher dispatcher = req.getRequestDispatcher("cadastro.jsp");
        dispatcher.forward(req, resp);
    }

    private void exibirFormularioEdicao(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        int id = Integer.parseInt(req.getParameter("id"));
        Produto produtoExistente = produtoDAO.findById(id);
        req.setAttribute("produto", produtoExistente);
        RequestDispatcher dispatcher = req.getRequestDispatcher("cadastro.jsp");
        dispatcher.forward(req, resp);
    }

    private void salvarProduto(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        String idStr = req.getParameter("id");
        String codigoBarras = req.getParameter("codigoBarras");
        String ncm = req.getParameter("ncm");
        String descricao = req.getParameter("descricao");
        String unidade = req.getParameter("unidade");
        String tipo = req.getParameter("tipo");
        
        String ordemListaStr = req.getParameter("ordemLista");
        int ordemLista = (ordemListaStr != null && !ordemListaStr.isEmpty()) ? Integer.parseInt(ordemListaStr) : 0;

        String estoqueMinimoStr = req.getParameter("estoqueMinimo");
        int estoqueMinimo = (estoqueMinimoStr != null && !estoqueMinimoStr.isEmpty()) ? Integer.parseInt(estoqueMinimoStr) : 0;
        
        String estoqueAtualStr = req.getParameter("estoqueAtual");
        int estoqueAtual = (estoqueAtualStr != null && !estoqueAtualStr.isEmpty()) ? Integer.parseInt(estoqueAtualStr) : 0;

        String pesoStr = req.getParameter("peso");
        BigDecimal peso = (pesoStr != null && !pesoStr.isEmpty()) ? new BigDecimal(pesoStr) : BigDecimal.ZERO;
        
        String precoCustoStr = req.getParameter("precoCusto");
        BigDecimal precoCusto = (precoCustoStr != null && !precoCustoStr.isEmpty()) ? new BigDecimal(precoCustoStr) : BigDecimal.ZERO;

        String precoVendaStr = req.getParameter("precoVenda");
        BigDecimal precoVenda = (precoVendaStr != null && !precoVendaStr.isEmpty()) ? new BigDecimal(precoVendaStr) : BigDecimal.ZERO;

        String valorMinimoStr = req.getParameter("valorMinimo");
        BigDecimal valorMinimo = (valorMinimoStr != null && !valorMinimoStr.isEmpty()) ? new BigDecimal(valorMinimoStr) : BigDecimal.ZERO;

        String valorMaximoStr = req.getParameter("valorMaximo");
        BigDecimal valorMaximo = (valorMaximoStr != null && !valorMaximoStr.isEmpty()) ? new BigDecimal(valorMaximoStr) : BigDecimal.ZERO;

        boolean controlarEstoque = req.getParameter("controlarEstoque") != null; 
        
        Produto produto = new Produto();
        produto.setCodigoBarras(codigoBarras);
        produto.setOrdemLista(ordemLista);
        produto.setNcm(ncm);
        produto.setPeso(peso);
        produto.setDescricao(descricao);
        produto.setUnidade(unidade);
        produto.setTipo(tipo);
        produto.setPrecoCusto(precoCusto);
        produto.setPrecoVenda(precoVenda);
        produto.setValorMinimo(valorMinimo);
        produto.setValorMaximo(valorMaximo);
        produto.setControlarEstoque(controlarEstoque);
        produto.setEstoqueMinimo(estoqueMinimo);
        produto.setEstoqueAtual(estoqueAtual);

        if (idStr != null && !idStr.isEmpty()) {
            produto.setId(Integer.parseInt(idStr));
        }

        produtoDAO.save(produto);
        resp.sendRedirect("produtos?action=listar");
    }

    private void excluirProduto(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        int id = Integer.parseInt(req.getParameter("id"));
        produtoDAO.deleteById(id);
        resp.sendRedirect("produtos?action=listar");
    }
    
    private void exibirFormularioEstoque(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        int id = Integer.parseInt(req.getParameter("id"));
        Produto produto = produtoDAO.findById(id);
        req.setAttribute("produto", produto);
        req.getRequestDispatcher("gerenciar-estoque.jsp").forward(req, resp);
    }

    private void atualizarEstoque(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        int id = Integer.parseInt(req.getParameter("id"));
        int quantidade = Integer.parseInt(req.getParameter("quantidade"));
        
        produtoDAO.ajustarEstoque(id, quantidade);
        
        resp.sendRedirect("produtos?action=listar");
    }
}