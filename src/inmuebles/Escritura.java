package inmuebles;

public class Escritura {
    private Integer numero;
    private int superficie;
    private String domicilio;
    public Lote lote;
    public Registro registro;
    //Constructor

    public Escritura(Integer numero, int superficie, String domicilio) {
        this.numero = numero;
        this.superficie = superficie;
        this.domicilio = domicilio;
    }


    //Gets y sets

    public Integer getNumero() {
        return numero;
    }

    public void setNumero(Integer numero) {
        this.numero = numero;
    }

    public int getSuperficie() {
        return superficie;
    }

    public void setSuperficie(int superficie) {
        this.superficie = superficie;
    }

    public String getDomicilio() {
        return domicilio;
    }

    public void setDomicilio(String domicilio) {
        this.domicilio = domicilio;
    }
}
