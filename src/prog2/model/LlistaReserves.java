package prog2.model;

import java.util.ArrayList;
import java.util.Iterator;
import prog2.vista.ExcepcioReserva;
import java.time.temporal.ChronoUnit;
import java.time.LocalDate;

public class LlistaReserves implements InLlistaReserves{
    private ArrayList<Reserva> llistaReserves;

    //Constructor:
    public LlistaReserves(){
        this.llistaReserves = new ArrayList<>();
    }

    /**
     * Comprueba si un alojamiento no esta reservado en un intervalo de tiempo determinado
     * @param allotjament el alojamiento que queremos ver si está reservado
     * @param dataEntrada fecha de entrada en la que se quiere observar si está disponible
     * @param dataSortida fecha de salida en la que se quiere observar si está disponible
     * @return true si el alojamiento está disponible en el intervalo dado, false en caso contrario
     */
    public boolean allotjamentDisponible(Allotjament allotjament, LocalDate dataEntrada, LocalDate dataSortida){
        Iterator <Reserva> itReserva = llistaReserves.iterator();
        Reserva reserva;
        while(itReserva.hasNext()){
            reserva = itReserva.next();
            if(reserva.getAllotjament_().equals(allotjament)){
                if(dataEntrada.isBefore(reserva.getDataSortida()) && dataSortida.isAfter(reserva.getDataEntrada())){
                    return false;
                }
            }
        }
        return true;
    }

    /**
     * Comprueba si el tiempo que se quiere reservar un alojamiento cumple
     * con la estadía mínima requerida del alojamiento según la temporada
     * @param allotjament alojamiento que se quiere reservar
     * @param dataEntrada fecha de entrada al alojamiento
     * @param dataSortida fecha de salida del alojamiento
     * @return true si el tiempo de la reserva es mayor o igual al mínimo requerido, false en caso contrario.
     */
    public boolean isEstadaMinima(Allotjament allotjament, LocalDate dataEntrada, LocalDate dataSortida){
        long dies = ChronoUnit.DAYS.between(dataEntrada, dataSortida);
        long estadaMinima = allotjament.getEstadaMinima(Camping.getTemporada(dataEntrada));

        return dies >= estadaMinima;
    }

    /**
     * Este método crea un objeto de la clase Reserva y lo añade a la lista de reservas
     * @param allotjament alojamiento que se quiere reservar
     * @param client cliente que hace la reserva
     * @param dataEntrada fecha de entrada al alojamiento
     * @param dataSortida fecha de salida del alojamiento
     * @throws ExcepcioReserva si el alojamiento no está disponible o si el tiempo de la reserva no cumple con el mínimo requerido según la temporada
     */
    public void afegirReserva(Allotjament allotjament, Client client, LocalDate dataEntrada, LocalDate dataSortida) throws ExcepcioReserva {
        Reserva reserva = new Reserva(allotjament, client, dataEntrada, dataSortida);

        if(!allotjamentDisponible(allotjament, dataEntrada, dataSortida)){
            throw new ExcepcioReserva("L'allotjament amb identificador " + allotjament.getId() + " no està disponible en la data demanada " +
                    dataEntrada + " pel client " + client.getNom() + " amb DNI: " + client.getDni() + ".");
        }
        else if(!isEstadaMinima(allotjament, dataEntrada, dataSortida)){
            throw new ExcepcioReserva("Les dates sol·licitades pel client " + client.getNom() + " amb DNI: " +
                    client.getDni() + " no compleixen l'estada mínima per l'allotjament amb identificador " + allotjament.getId());
        }
        else{
            llistaReserves.add(reserva);
        }
    }

    /**
     * Este método devuelve el total de reservas registradas
     * @return total de reservas registradas
     */
    public int getNumReserves() {
        return llistaReserves.size();
    }
}
