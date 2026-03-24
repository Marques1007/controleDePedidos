package br.com.cotiinformatica.services;

import br.com.cotiinformatica.entities.Cliente;
import br.com.cotiinformatica.entities.Pedido;
import br.com.cotiinformatica.entities.Produto;
import br.com.cotiinformatica.repositories.ClienteRepository;
import br.com.cotiinformatica.repositories.PedidoRepository;
import br.com.cotiinformatica.repositories.ProdutoRepository;

import java.util.List;

public class PedidoService {

    public void criarPedido (Pedido pedido, Cliente cliente, List<Produto> produtos) {

    var clienteRepository = new ClienteRepository();
    var produtoRepository = new ProdutoRepository();
    var pedidoRepository = new PedidoRepository();

        try {

            //verificar se ha pelo menos 1 produto
            if(produtos.isEmpty()) {
                System.out.println("\nNão há produtos adicionados neste pedido.");
                return; //o metodo para aqui, mesmo com void que não retorna nada
            }


            //verificar se o email estas cadastrado no banco
            if(clienteRepository.emailExistente(cliente.getEmail())) {
                System.out.println("\nO email informado ja esta cadastrado.");
                return; //o metodo para aqui, mesmo com void que não retorna nada
            }

            //cadastrar o cliente
            var idCliente = clienteRepository.criar(cliente); //o id foi vazio
            cliente.setId(idCliente); //o id voltou e colocou na propria classe

            //Cadastrar os produtos
            for(var produto : produtos) {
                var idProduto = produtoRepository.criar(produto);
                produto.setId(idProduto);
            }

            //Criar o pedido
            pedido.setCliente(cliente); //Associando o pedido ao cliente
            pedido.setProdutos(produtos); //Associando o pedido aos produtos

            var idPedido = pedidoRepository.criar(pedido);
            pedido.setId(idPedido);

            System.out.println("\nPèdido cadastrado com sucesso: " + pedido.getId());
        }
        catch(Exception e) {
            System.out.println("\nFalha: " + e.getMessage());
        }


    }

}
