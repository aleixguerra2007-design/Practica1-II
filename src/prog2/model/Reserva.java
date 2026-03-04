package prog2.model;

import prog2.vista.ExcepcioReserva;

import java.time.temporal.ChronoUnit;
import java.time.LocalDate;

public class Reserva implements InReserva{

    private Allotjament allotjament;
    private Client client;
    private LocalDate dataEntrada;
    private LocalDate dataSortida;

    public Reserva(Allotjament allotjament, Client client, LocalDate dataEntrada, LocalDate dataSortida) throws ExcepcioReserva{
        this.allotjament = allotjament;
        this.client = client;
        if(dataSortida.isBefore(dataEntrada)){
            throw new ExcepcioReserva("La data de sortida no pot ser abans de la data d'entrada");
        }
        this.dataEntrada = dataEntrada;
        this.dataSortida = dataSortida;
    }

    /**
     * Getter del atributo alojamiento de la clase Reserva
     * @return allotjament
     */
    public Allotjament getAllotjament_() {
        return allotjament;
    }

    /**
     * Getter del atributo client de la clase Reserva
     * @return client
     */
    public Client getClient() {
        return client;
    }

    /**
     * Getter del atributo dataEntrada de la clase Reserva
     * @return dataEntrada
     */
    public LocalDate getDataEntrada() {
        return dataEntrada;
    }

    /**
     * Getter del atributo dataSortida de la clase Reserva
     * @return dataSortida
     */
    public LocalDate getDataSortida() {
        return dataSortida;
    }

    /**
     * Setter del atributo allotjament de la clase Reserva
     * @param allotjament_
     */
    public void setAllotjament_(Allotjament allotjament_) {
        this.allotjament = allotjament_;
    }

    /**
     * Setter del atributo client de la clase Reserva
     * @param client_
     */
    public void setClient(Client client_) {
        this.client = client_;
    }

    /**
     * Setter del atributo dataEntrada de la clase Reserva
     * @param dataEntrada_
     */
    public void setDataEntrada(LocalDate dataEntrada_){
        this.dataEntrada = dataEntrada_;
    }

    /**
     * Setter del atributo dataSortida de la clase Reserva
     * @param dataSortida_
     */
    public void setDataSortida(LocalDate dataSortida_) {
        this.dataSortida = dataSortida_;
    }

    /**
     * Devuelve el tiempo total que queda reservado el alojamiento
     * @return dias reservados
     */
    public long getEstada(){
        return ChronoUnit.DAYS.between(dataEntrada, dataSortida);
    }
}
