document.addEventListener('DOMContentLoaded', function() {

    const precoCustoInput = document.getElementById('precoCusto');
    const precoVendaInput = document.getElementById('precoVenda');
    const lucroInput = document.getElementById('lucro');
    
    const controlarEstoqueCheckbox = document.getElementById('controlarEstoque');
    const estoqueMinimoInput = document.getElementById('estoqueMinimo');
    const estoqueAtualInput = document.getElementById('estoqueAtual');

    /**
     * Função para calcular a porcentagem de lucro.
     */
    function calcularLucro() {
        const custo = parseFloat(precoCustoInput.value);
        const venda = parseFloat(precoVendaInput.value);

        if (!isNaN(custo) && !isNaN(venda) && custo > 0) {
            const lucroPercentual = ((venda - custo) / custo) * 100;
            lucroInput.value = lucroPercentual.toFixed(2) + '%';
        } else {
            lucroInput.value = '...%';
        }
    }

    /**
     * Função para habilitar/desabilitar os campos de estoque.
     */
    function toggleEstoqueFields() {
        const isChecked = controlarEstoqueCheckbox.checked;
        
        estoqueMinimoInput.disabled = !isChecked;
        estoqueAtualInput.disabled = !isChecked;

        if (!isChecked) {
            estoqueMinimoInput.style.backgroundColor = '#eee';
            estoqueAtualInput.style.backgroundColor = '#eee';
            estoqueMinimoInput.value = '';
            estoqueAtualInput.value = '';
        } else {
            estoqueMinimoInput.style.backgroundColor = '#fff';
            estoqueAtualInput.style.backgroundColor = '#fff';
        }
    }

    
    if (precoCustoInput && precoVendaInput) {
        precoCustoInput.addEventListener('input', calcularLucro);
        precoVendaInput.addEventListener('input', calcularLucro);
    }
    
    if (controlarEstoqueCheckbox) {
        controlarEstoqueCheckbox.addEventListener('change', toggleEstoqueFields);
        
        toggleEstoqueFields();
    }
});