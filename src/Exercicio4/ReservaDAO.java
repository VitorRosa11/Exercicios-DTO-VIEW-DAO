
package Exercicio4;

import Exercicio4.ReservaDTO;
import java.util.ArrayList;

public class ReservaDAO {
    
     private ArrayList<ReservaDTO> listaReservas = new ArrayList<>();

    public void adicionarReserva(ReservaDTO reserva) {
        listaReservas.add(reserva);
    }

    public ArrayList<ReservaDTO> listarReservas() {
        return listaReservas;
    }
}
