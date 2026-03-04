package prog2.model;

public class Client implements InClient{
    private String nom, dni;

    //Constructor:
    public Client(String nom, String dni){
        this.nom = nom;

        //Asignamos por defecto "00000000A" si el dni no tiene 9 caracteres
        if(dni.length() != 9){
            this.dni = "00000000A";
        }
        else {
            this.dni = dni;
        }
    }

    /*
    Getter del atributo nom
    @return nom
     */
    public String getNom() {
        return nom;
    }

    /*
    Getter del atributo dni
    @return dni
     */
    public String getDni() {
        return dni;
    }

    /*
    Setter del atributo nom
    @param nom
     */
    public void setNom(String nom) {
        this.nom = nom;
    }

    /*
    Setter del atributo dni
    @param dni
     */
    public void setDni(String dni) {
        //Asignamos por defecto el valor original si el dni nuevo no tiene 9 caracteres
        if(dni.length() == 9){
            this.dni = dni;
        }
    }

    /*
    Este método devuelve los datos del cliente
    @return String con los datos del cliente
     */
    @Override
    public String toString(){
        return  getNom() + " amb DNI: " + getDni() + ". ";
    }
}
