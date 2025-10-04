package com.umc.crud.dao;

import com.umc.crud.connection.ConnectionFactory;
import com.umc.crud.model.Produto;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ProdutoDAO {

    public void save(Produto produto) {
        if (produto.getId() == 0) {
            String sql = "INSERT INTO produtos (codigoBarras, ordemLista, ncm, peso, descricao, unidade, tipo, " +
                         "precoCusto, precoVenda, valorMinimo, valorMaximo, controlarEstoque, estoqueMinimo, estoqueAtual) " +
                         "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
            
            try (Connection conn = ConnectionFactory.getConnection();
                 PreparedStatement stmt = conn.prepareStatement(sql)) {

                stmt.setString(1, produto.getCodigoBarras());
                stmt.setInt(2, produto.getOrdemLista());
                stmt.setString(3, produto.getNcm());
                stmt.setBigDecimal(4, produto.getPeso());
                stmt.setString(5, produto.getDescricao());
                stmt.setString(6, produto.getUnidade());
                stmt.setString(7, produto.getTipo());
                stmt.setBigDecimal(8, produto.getPrecoCusto());
                stmt.setBigDecimal(9, produto.getPrecoVenda());
                stmt.setBigDecimal(10, produto.getValorMinimo());
                stmt.setBigDecimal(11, produto.getValorMaximo());
                stmt.setBoolean(12, produto.isControlarEstoque());
                stmt.setInt(13, produto.getEstoqueMinimo());
                stmt.setInt(14, produto.getEstoqueAtual());
                
                stmt.executeUpdate();

            } catch (SQLException e) {
                throw new RuntimeException("Erro ao salvar o produto", e);
            }

        } else {
            String sql = "UPDATE produtos SET codigoBarras = ?, ordemLista = ?, ncm = ?, peso = ?, descricao = ?, " +
                         "unidade = ?, tipo = ?, precoCusto = ?, precoVenda = ?, valorMinimo = ?, valorMaximo = ?, " +
                         "controlarEstoque = ?, estoqueMinimo = ?, estoqueAtual = ? WHERE id = ?";

            try (Connection conn = ConnectionFactory.getConnection();
                 PreparedStatement stmt = conn.prepareStatement(sql)) {

                stmt.setString(1, produto.getCodigoBarras());
                stmt.setInt(2, produto.getOrdemLista());
                stmt.setString(3, produto.getNcm());
                stmt.setBigDecimal(4, produto.getPeso());
                stmt.setString(5, produto.getDescricao());
                stmt.setString(6, produto.getUnidade());
                stmt.setString(7, produto.getTipo());
                stmt.setBigDecimal(8, produto.getPrecoCusto());
                stmt.setBigDecimal(9, produto.getPrecoVenda());
                stmt.setBigDecimal(10, produto.getValorMinimo());
                stmt.setBigDecimal(11, produto.getValorMaximo());
                stmt.setBoolean(12, produto.isControlarEstoque());
                stmt.setInt(13, produto.getEstoqueMinimo());
                stmt.setInt(14, produto.getEstoqueAtual());
                stmt.setInt(15, produto.getId());
                
                stmt.executeUpdate();
                
            } catch (SQLException e) {
                throw new RuntimeException("Erro ao atualizar o produto", e);
            }
        }
    }

    public List<Produto> findAll() {
        String sql = "SELECT * FROM produtos ORDER BY descricao";
        List<Produto> produtos = new ArrayList<>();

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                Produto produto = mapResultSetToProduto(rs);
                produtos.add(produto);
            }

        } catch (SQLException e) {
            throw new RuntimeException("Erro ao listar os produtos", e);
        }
        return produtos;
    }

    public Produto findById(int id) {
        String sql = "SELECT * FROM produtos WHERE id = ?";
        Produto produto = null;

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, id);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    produto = mapResultSetToProduto(rs);
                }
            }
            
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao buscar produto por ID", e);
        }
        return produto;
    }

    public void deleteById(int id) {
        String sql = "DELETE FROM produtos WHERE id = ?";

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, id);
            stmt.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException("Erro ao deletar o produto", e);
        }
    }

    private Produto mapResultSetToProduto(ResultSet rs) throws SQLException {
        Produto produto = new Produto();
        produto.setId(rs.getInt("id"));
        produto.setCodigoBarras(rs.getString("codigoBarras"));
        produto.setOrdemLista(rs.getInt("ordemLista"));
        produto.setNcm(rs.getString("ncm"));
        produto.setPeso(rs.getBigDecimal("peso"));
        produto.setDescricao(rs.getString("descricao"));
        produto.setUnidade(rs.getString("unidade"));
        produto.setTipo(rs.getString("tipo"));
        produto.setPrecoCusto(rs.getBigDecimal("precoCusto"));
        produto.setPrecoVenda(rs.getBigDecimal("precoVenda"));
        produto.setValorMinimo(rs.getBigDecimal("valorMinimo"));
        produto.setValorMaximo(rs.getBigDecimal("valorMaximo"));
        produto.setControlarEstoque(rs.getBoolean("controlarEstoque"));
        produto.setEstoqueMinimo(rs.getInt("estoqueMinimo"));
        produto.setEstoqueAtual(rs.getInt("estoqueAtual"));
        return produto;
    }
    public void ajustarEstoque(int produtoId, int quantidade) {
        String sql = "UPDATE produtos SET estoqueAtual = estoqueAtual + ? WHERE id = ?";
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, quantidade);
            stmt.setInt(2, produtoId);
            stmt.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException("Erro ao ajustar estoque do produto", e);
        }
    }
}