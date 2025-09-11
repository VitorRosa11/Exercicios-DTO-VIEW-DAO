package Exercicio5;

public class PedidoDTO {
    
    private int numeroPedido;
    private String cliente;
    private String itens;
    private double total;

    public PedidoDTO() {
    }

    public PedidoDTO(int numeroPedido, String modelo, String itens, double total) {
        this.numeroPedido = numeroPedido;
        this.cliente = modelo;
        this.itens = itens;
        this.total = total;
    }

    public int getNumeroPedido() {
        return numeroPedido;
    }

    public void setNumeroPedido(int numeroPedido) {
        this.numeroPedido = numeroPedido;
    }

    public String getModelo() {
        return cliente;
    }

    public void setModelo(String modelo) {
        this.cliente = modelo;
    }

    public String getItens() {
        return itens;
    }

    public void setItens(String itens) {
        this.itens = itens;
    }

    public double getTotal() {
        return total;
    }

    public void setTotal(double total) {
        this.total = total;
    }

    @Override
    public String toString() {
        return "PedidoDTO{" + "numeroPedido=" + numeroPedido + ", modelo=" + cliente + ", itens=" + itens + ", total=" + total + '}';
    }
    
    
}
