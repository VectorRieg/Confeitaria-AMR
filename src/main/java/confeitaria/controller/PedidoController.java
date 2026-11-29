/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package confeitaria.controller;

import confeitaria.dao.PedidoDao;
import confeitaria.model.ItemPedido;
import confeitaria.model.Pedido;
import confeitaria.model.Produto;
import confeitaria.model.Usuario;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
/**
 *
 * @author vector
 */
public class PedidoController
{
    public static final String[] FORMAS_PAGAMENTO = {"DINHEIRO", "PIX", "CARTAO"};
    public static final String[] STATUS = {"PENDENTE", "CONFIRMADO", "ENTREGUE", "CANCELADO"};
    private static final int QUANTIDADE_MAXIMA = 99;
    //carrinho do usuario logado
    private static final List<ItemPedido> carrinho = new ArrayList<>();
    private static int donoDoCarrinho = 0;//id do usuario a quem o carrinho pertence
    private final PedidoDao dao = new PedidoDao();
    //Coloca o produto no carrinho e se tiver é +1
    public void adicionar(Produto produto, int quantidade)
    {
        prepararCarrinho();
        if (produto == null || produto.getId() == 0)
        {
            throw new RuntimeException("Selecione um produto na tabela.");
        }
        if (quantidade < 1 || quantidade > QUANTIDADE_MAXIMA)
        {
            throw new RuntimeException("A quantidade deve ser entre 1 e " + QUANTIDADE_MAXIMA + ".");
        }
        for (ItemPedido item : carrinho)
        {
            if (item.getIdProduto() == produto.getId())
            {
                if (item.getQuantidade() + quantidade > QUANTIDADE_MAXIMA)
                {
                    throw new RuntimeException("Máximo de " + QUANTIDADE_MAXIMA + " unidades por produto.");
                }
                item.setQuantidade(item.getQuantidade() + quantidade);
                return;
            }
        }
        ItemPedido novo = new ItemPedido();
        novo.setIdProduto(produto.getId());
        novo.setNomeProduto(produto.getNome());
        novo.setQuantidade(quantidade);
        novo.setPrecoUnitario(produto.getPreco()); //só para mostrar
        carrinho.add(novo);
    }
    //Tira uma linha do carrinho
    public void remover(int posicao)
    {
        prepararCarrinho();
        if (posicao < 0 || posicao >= carrinho.size())
        {
            throw new RuntimeException("Selecione um item do carrinho.");
        }
        carrinho.remove(posicao);
    }
    
    public void esvaziar()
    {
        prepararCarrinho();
        carrinho.clear();
    }
    //Cópia dos itens do carrinho
    public List<ItemPedido> getItens()
    {
        prepararCarrinho();
        return new ArrayList<>(carrinho);
    }
    
    public double getTotal()
    {
        double total = 0;
        for (ItemPedido item : getItens())
        {
            total += item.getSubtotal();
        }
        return Math.round(total * 100.0) / 100.0;
    }
    
    public int finalizar(String pagamento)
    {
        Usuario u = prepararCarrinho();
        if (carrinho.isEmpty())
        {
            throw new RuntimeException("O carrinho está vazio.");
        }
        if (pagamento == null || !Arrays.asList(FORMAS_PAGAMENTO).contains(pagamento))
        {
            throw new RuntimeException("Escolha a forma de pagamento.");
        }

        int numero = dao.inserir(u.getId(), pagamento, new ArrayList<>(carrinho));
        carrinho.clear();//esvazia o carrinho
        return numero;
    }
    //ADMIN ve os pedidos tudo
    public List<Pedido> listar()
    {
        Usuario u = usuarioLogado();
        return dao.listar(u.isAdmin() ? 0 : u.getId());
    }
    //Itens de um pedido
    public List<ItemPedido> itens(int idPedido)
    {
        buscarPedidoPermitido(idPedido);
        return dao.itens(idPedido);
    }
    //O cliente cancela o próprio pedido, mas só enquanto estiver PENDENTE
    public void cancelar(int idPedido)
    {
        Pedido p = buscarPedidoPermitido(idPedido);
        if (!"PENDENTE".equals(p.getStatus()))
        {
            throw new RuntimeException("Só é possível cancelar pedidos pendentes.");
        }
        dao.atualizarStatus(idPedido, "CANCELADO");
    }
    //Só o ADMIN muda o status (ex.: PENDENTE -> CONFIRMADO -> ENTREGUE)
    public void mudarStatus(int idPedido, String novoStatus)
    {
        UsuarioController.exigirAdmin("pedido", "Somente o administrador pode alterar o status do pedido.");
        if (novoStatus == null || !Arrays.asList(STATUS).contains(novoStatus))
        {
            throw new RuntimeException("Status inválido.");
        }
        Pedido p = dao.buscar(idPedido);
        if (p == null)
        {
            throw new RuntimeException("Pedido não encontrado.");
        }
        if ("ENTREGUE".equals(p.getStatus()) || "CANCELADO".equals(p.getStatus()))
        {
            throw new RuntimeException("Este pedido já foi finalizado e não pode mais ser alterado.");
        }
        dao.atualizarStatus(idPedido, novoStatus);
    }
    //devolve o usuário logado ou lança erro se ninguém estiver logado
    private Usuario usuarioLogado()
    {
        Usuario u = UsuarioController.getLogado();
        if (u == null)
        {
            throw new RuntimeException("Faça login para continuar.");
        }
        return u;
    }
    //garante que o carrinho é do usuário logadoé
    private Usuario prepararCarrinho()
    {
        Usuario u = usuarioLogado();
        if (u.getId() != donoDoCarrinho)
        {
            carrinho.clear();
            donoDoCarrinho = u.getId();
        }
        return u;
    }
    //busca o pedido e confere se o usuário logado pode vê
    private Pedido buscarPedidoPermitido(int idPedido)
    {
        Usuario u = usuarioLogado();
        Pedido p = dao.buscar(idPedido);
        if (p == null)
        {
            throw new RuntimeException("Pedido não encontrado.");
        }
        if (p.getIdUsuario() != u.getId())
        {
            UsuarioController.exigirAdmin("pedido", "Você só pode ver os seus próprios pedidos.");
        }
        return p;
    }
}
