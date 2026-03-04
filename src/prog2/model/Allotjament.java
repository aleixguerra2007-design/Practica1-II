package prog2.model;

public abstract class Allotjament implements InAllotjament{
    private String nom;
    private String identificador;
    private long estadaMinimaALTA;
    private long estadaMinimaBAIXA;

    //Constructor de la clase Allotjament:
    public Allotjament(String nom, String identificador, long estadaMinimaALTA, long estadaMinimaBAIXA){
        this.nom = nom;
        this.identificador = identificador;
        this.estadaMinimaALTA = estadaMinimaALTA;
        this.estadaMinimaBAIXA = estadaMinimaBAIXA;
    }

    /*
    Getter del atributo nom
    @return nom
    */
    public String getNom() {
        return nom;
    }

    /*
    Setter del atributo nom
    @param nom
    */
    public void setNom(String nom) {
        this.nom = nom;
    }

    /*
    Getter del atributo id
    @return id
     */
    public String getId() {
        return identificador;
    }

    /*
    Setter del atributo id
    @param id
     */
    public void setId(String id) {
        this.identificador = id;
    }

    /*
    Setter de los atributos estadaMinimaBAIXA y estadaMinimaALTA
    @param estadaMinimaALTA_
    @param estadaMinimaBAIXA_
    */
    public void setEstadaMinima(long estadaMinimaALTA_, long estadaMinimaBAIXA_){
        this.estadaMinimaBAIXA = estadaMinimaBAIXA_;
        this.estadaMinimaALTA = estadaMinimaALTA_;
    }

    /*
    Getter de los atributos estadaMinimaBAIXA y estadaMinimaALTA dependiendo de la temporada
    @param temp (temporada alta o baja)
    @return estadaMinimaALTA (case temp==ALTA) // estadaMinimaBAIXA (case temp==BAIXA)
    */
    public long getEstadaMinima(Temp temp){
        switch(temp){
            case ALTA: return estadaMinimaALTA;
            case BAIXA: return estadaMinimaBAIXA;
            default:
                return 0;
        }
    }

    /*
    Este método devuelve los datos relacionados con el alojamiento
    @return resultado: datos del alojamientos
     */
    @Override
    public String toString(){
        String resultado = "Nom=" + getNom() + ", Id=" + getId() + ", estada mínima en temp ALTA: " + getEstadaMinima(InAllotjament.Temp.ALTA) +
                ", estada mínima en temp BAIXA: " + getEstadaMinima(InAllotjament.Temp.BAIXA) + ".";
        return resultado;
    }

    //Este método indica si el alojamiento está operativo
    //@return true si está operativo, false en caso contrario.
    public abstract boolean correcteFuncionament();
}
