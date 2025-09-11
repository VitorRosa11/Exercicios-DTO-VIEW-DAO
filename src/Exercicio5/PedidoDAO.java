package Exercicio5;

import java.util.ArrayList;

public class PedidoDAO {
    
      private ArrayList<PedidoDTO> listaPedidos = new ArrayList<>();

    public void adicionarPedido(PedidoDTO pedido) {
        listaPedidos.add(pedido);
    }

    public void removerPedido(int numeroPedido) {
        listaPedidos.removeIf(p -> p.getNumeroPedido() == numeroPedido);
    }

    public ArrayList<PedidoDTO> listarPedidos() {
        return listaPedidos;
    }
}
