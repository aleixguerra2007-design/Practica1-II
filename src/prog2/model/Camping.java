package prog2.model;

import prog2.vista.ExcepcioReserva;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Iterator;

public class Camping implements InCamping{

    private String nomCamping;
    private ArrayList<Allotjament> llistaAllotjaments;
    private ArrayList<Client> llistaClients;
    private LlistaReserves llistaReserves;

    //Constructor de la clase Camping
    public Camping(String nomCamping){
        this.nomCamping = nomCamping;
        this.llistaAllotjaments = new ArrayList<>();
        this.llistaClients = new ArrayList<>();
        this.llistaReserves = new LlistaReserves();
    }

    /**
     * Getter del atributo nom.
     * @return el nom del cámping.
     */
    public String getNom() {
        return nomCamping;
    }

    /**
     * Getter de la lista de reservas del cámping.
     * @return llistaReserves
     */
    public LlistaReserves getLlistaReserves() {
        return llistaReserves;
    }

    /**
     * Getter de la lista de alojamientos del cámping.
     * @return llistaAllotjaments
     */
    public ArrayList<Allotjament> getLlistaAllotjaments() {
        return llistaAllotjaments;
    }

    /**
     * Getter de la lista de clientes del cámping.
     * @return llistaClients
     */
    public ArrayList<Client> getLlistaClients() {
        return llistaClients;
    }

    /**
     * Devuelve el total de alojamientos que tiene el cámping.
     * @return el número total de alojamientos.
     */
    public int getNumAllotjaments() {
        return llistaAllotjaments.size();
    }

    /**
     * Devuelve el total de reservas.
     * @return el número total de reservas.
     */
    public int getNumReserves() {
        return llistaReserves.getNumReserves();
    }

    /**
     * Devuelve el total de clientes del cámping.
     * @return el número total de clientes.
     */
    public int getNumClients() {
        return llistaClients.size();
    }

    /**
     * Crea un nuevo objeto de la clase Cliente y lo añade a la lista de clientes.
     * @param nom_ el nombre del nuevo cliente.
     * @param dni_ el DNI del nuevo cliente.
     */
    public void afegirClient(String nom_, String dni_) {
        Client c = new Client(nom_, dni_);
        llistaClients.add(c);
    }

    /**
     * Crea un objeto de la clase Parcela y lo añade a la lista de alojamientos.
     * @param nom_ el nombre de la parcela.
     * @param idAllotjament_ el identificador único del alojamiento.
     * @param metres el tamaño de la parcela.
     * @param connexioElectrica true si dispone de conexión eléctrica, false en caso contrario.
     */
    public void afegirParcela(String nom_, String idAllotjament_, float metres, boolean connexioElectrica) {
        Parcela p = new Parcela(nom_, idAllotjament_, metres, connexioElectrica);
        llistaAllotjaments.add(p);
    }

    /**
     * Crea un objeto de la clase Bungalow y lo añade a la lista de alojamientos.
     * @param nom_ el nombre del bungalow.
     * @param idAllotjament_ el identificador único del alojamiento.
     * @param mida el tamaño del bungalow.
     * @param habitacions el número de habitaciones del bungalow.
     * @param placesPersones el número máximo de plazas para personas.
     * @param placesParquing el número de plazas de párquing disponibles.
     * @param terrassa true si dispone de terraza, false en caso contrario.
     * @param tv true si dispone de televisión, false en caso contrario.
     * @param aireFred true si dispone de aire acondicionado, false en caso contrario.
     */
    public void afegirBungalow(String nom_, String idAllotjament_, String mida, int habitacions, int placesPersones, int placesParquing, boolean terrassa, boolean tv, boolean aireFred) {
        Bungalow b = new Bungalow(nom_, idAllotjament_, Casa.Mida.valueOf(mida.toUpperCase()), habitacions, placesPersones, placesParquing, terrassa, tv, aireFred);
        llistaAllotjaments.add(b);
    }

    /**
     * Crea un objeto de la clase Bungalow Premium y lo añade a la lista de alojamientos.
     * @param serveisExtra true si ofrece servicios extra, false en caso contrario.
     * @param codiWifi el codi de la xarxa Wi-Fi.
     * (El resto de parámetros son iguales que `afegirBungalow`)
     */
    public void afegirBungalowPremium(String nom_, String idAllotjament_, String mida, int habitacions, int placesPersones, int placesParquing, boolean terrassa, boolean tv, boolean aireFred, boolean serveisExtra, String codiWifi) {
        BungalowPremium bp = new BungalowPremium(nom_, idAllotjament_, Casa.Mida.valueOf(mida.toUpperCase()), habitacions, placesPersones, placesParquing, terrassa, tv, aireFred, serveisExtra, codiWifi);
        llistaAllotjaments.add(bp);
    }

    /**
     * Crea un objeto de la clase Glamping y lo añade a la lista de alojamientos.
     * @param material el material del que está hecho.
     * @param casaMascota true si acepta mascotas.
     * (El resto de parámetros son iguales que `afegirBungalow`)
     */
    public void afegirGlamping(String nom_, String idAllotjament_, String mida, int habitacions, int placesPersones, String material, boolean casaMascota) {
        Glamping g = new Glamping(nom_, idAllotjament_, Casa.Mida.valueOf(mida.toUpperCase()), habitacions, placesPersones, Glamping.Material.valueOf(material.toUpperCase()), casaMascota);
        llistaAllotjaments.add(g);
    }

    /**
     * Crea un objeto de la clase MobilHome y lo añade a la lista de alojamientos.
     * @param terrassaBarbacoa true si dispone de terraza con barbacoa.
     * (El resto de parámetros son iguales que `afegirBungalow`)
     */
    public void afegirMobilHome(String nom_, String idAllotjament_, String mida, int habitacions, int placesPersones, boolean terrassaBarbacoa) {
        MobilHome mh = new MobilHome(nom_, idAllotjament_, Casa.Mida.valueOf(mida.toUpperCase()), habitacions, placesPersones, terrassaBarbacoa);
        llistaAllotjaments.add(mh);
    }

    /**
     * Busca dentro de la lista del alojamientos del camping el alojamiento que tenga el id indicado y lo devuelve
     * @param idAllotjament
     * @return alojamiento con el id indicado, null en caso de no encontrarlo
     */
    public Allotjament buscarAllotjament(String idAllotjament){
        Iterator<Allotjament> itAllotjament = llistaAllotjaments.iterator();
        Allotjament allotjament;
        while(itAllotjament.hasNext()){
            allotjament = itAllotjament.next();
            if(allotjament.getId().equals(idAllotjament)){
                return allotjament;
            }
        }
        return null;
    }

    /**
     * Busca dentro de la lista de clientes del cámping el que tenga el dni indicado y lo devuelve
     * @param dni
     * @return cliente con el dni indicado, null en caso de no encontrarlo
     */
    public Client buscarClient(String dni){
        Iterator<Client> itClient = llistaClients.iterator();
        Client client;
        while(itClient.hasNext()){
            client = itClient.next();
            if(client.getDni().equals(dni)){
                return client;
            }
        }
        return null;
    }

    /**
     * Crea una nueva resreva y la añade a la lista de reservas. Lo hace de la siguiente forma:
     * busca el cliente que quiere hacer la reserva y el servicio que se quiere reservar con la
     * información necesaria recibida como parámetros e invoca al método afegirReserva de la clase
     * LlistaReserves que creará la reserva, si se puede, y la añadirá a la lista de reservas.
     * @param id_ el identificador del alojamiento.
     * @param dni_ el DNI del cliente que hace la reserva.
     * @param dataEntrada la fecha de entrada.
     * @param dataSortida la fecha de salida.
     * @throws ExcepcioReserva si no se puede realizar la reserva.
     */
    public void afegirReserva(String id_, String dni_, LocalDate dataEntrada, LocalDate dataSortida) throws ExcepcioReserva {
        Allotjament allotjament = buscarAllotjament(id_);
        Client client = buscarClient(dni_);

        if(allotjament == null){
            throw new ExcepcioReserva("L'allotjament amb id " + id_ + " no existeix");
        }
        else if(client == null){
            throw new ExcepcioReserva("El client amb DNI " + dni_ + " no existeix");
        }
        else{
            llistaReserves.afegirReserva(allotjament, client, dataEntrada, dataSortida);
        }
    }

    /**
     * Devuelve la temporada en la que se encuentra el cámping según la fecha que sea.
     * @param data
     * @return temporada del cámping en esa fecha
     */
    public static InAllotjament.Temp getTemporada(LocalDate data){
        int dia = data.getDayOfMonth();
        int mes = data.getMonthValue();

        //Temporada alta: 21 marzo - 20 septiembre
        //Temporada baja: 21 septiembre - 20 marzo
        if((mes == 3 && dia >= 21) || (mes > 3 && mes < 9) || (mes == 9 && dia <= 20)){
            return InAllotjament.Temp.ALTA;
        }
        else{
            return InAllotjament.Temp.BAIXA;
        }
    }

    /**
     * Recorre la lista de servicios comprobando el correcto
     * funcionamento de cada uno de ellos para contar el número de servicios que están operativos.
     * @return el número de alojamientos operativos.
     */
    public int calculAllotjamentsOperatius() {
        Iterator<Allotjament> itAllotjament = llistaAllotjaments.iterator();
        Allotjament allotjament;
        int allotjamentsOperatius = 0;
        while(itAllotjament.hasNext()){
            allotjament = itAllotjament.next();
            if(allotjament.correcteFuncionament()){
                allotjamentsOperatius += 1;
            }
        }
        return allotjamentsOperatius;
    }

    /**
     * Busca y devuelve el alojamiento con estadía mínima más corta de la temporada.
     * @return el alojamiento con la estadía mínima más corta de la temporada.
     */
    public Allotjament getAllotjamentEstadaMesCurta(InAllotjament.Temp temp) {
        if(llistaAllotjaments.size() == 0){
            return null;
        }

        Iterator<Allotjament> itAllotjament = llistaAllotjaments.iterator();
        Allotjament allotjament;
        Allotjament allotjamentMesCurt = llistaAllotjaments.get(0);
        while(itAllotjament.hasNext()){
            allotjament = itAllotjament.next();
            if(allotjament.getEstadaMinima(temp) < allotjamentMesCurt.getEstadaMinima(temp)){
                allotjamentMesCurt = allotjament;
            }
        }
        return allotjamentMesCurt;
    }
}
