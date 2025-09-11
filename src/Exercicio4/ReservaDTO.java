package Exercicio4;

public class ReservaDTO {
    
    private String cliente;
    private int numeroQuarto;
    private String dataEntrada;
    private String dataSaida;

    public ReservaDTO() {
    }

    public ReservaDTO(String cliente, int numeroQuarto, String dataEntrada, String dataSaida) {
        this.cliente = cliente;
        this.numeroQuarto = numeroQuarto;
        this.dataEntrada = dataEntrada;
        this.dataSaida = dataSaida;
    }

    public String getCliente() {
        return cliente;
    }

    public void setCliente(String cliente) {
        this.cliente = cliente;
    }

    public int getNumeroQuarto() {
        return numeroQuarto;
    }

    public void setNumeroQuarto(int numeroQuarto) {
        this.numeroQuarto = numeroQuarto;
    }

    public String getDataEntrada() {
        return dataEntrada;
    }

    public void setDataEntrada(String dataEntrada) {
        this.dataEntrada = dataEntrada;
    }

    public String getDataSaida() {
        return dataSaida;
    }

    public void setDataSaida(String dataSaida) {
        this.dataSaida = dataSaida;
    }

    @Override
    public String toString() {
        return "ReservaDTO{" + "cliente=" + cliente + ", numeroQuarto=" + numeroQuarto + ", dataEntrada=" + dataEntrada + ", dataSaida=" + dataSaida + '}';
    }
    
    
    
}
