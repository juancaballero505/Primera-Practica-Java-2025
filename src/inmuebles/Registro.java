package inmuebles;

import java.util.ArrayList;

public class Registro {
    private final float coefAvaluoEdificio;
    private String municipio;
    private float tasa;

    //Relacion con uno o más lotes(inmuebles)
    private ArrayList<Lote> inmueble=new ArrayList<>();

    //Relación con una o más escrituras
    private ArrayList<Escritura> escrituras=new ArrayList<>();


    //Constructor normal
    public Registro(float coefAvaluoEdificio, String municipio, float tasa) {
        this.coefAvaluoEdificio = coefAvaluoEdificio;
        this.municipio = municipio;
        this.tasa = tasa;
    }

    //gets y sets
    public float getCoefAvaluoEdificio() {
        return coefAvaluoEdificio;
    }

    public String getMunicipio() {
        return municipio;
    }

    public void setMunicipio(String municipio) {
        this.municipio = municipio;
    }

    public float getTasa() {
        return tasa;
    }

    public void setTasa(float tasa) {
        this.tasa = tasa;
    }

    //metodos apartes
    public void valuar(Lote lote){
        lote.valuar();
    }

    //metodo para los lotes
    public void registrar(Lote lote,Escritura e){
// agregar lote
        this.inmueble.add(lote);
        //crear una escritura
        this.escrituras.add(e);
        for(Escritura i : escrituras){
            System.out.println("Escritura numero : \n");
            System.out.println(i.getNumero());
            System.out.println("Escrituras creada: ");
            System.out.println(i.getDomicilio());
        }


    }



    //metodo para mostrar los lotes/inmuebles
    public void emitirBoletos(){
        for (Lote i:inmueble ) {
            System.out.println("Padron :"+i.getIdPadron());
            System.out.println("Superficie :"+i.getSuperficie());
            System.out.println("Avaluo "+ i.getAvaluoXmetro());
        }
    }


}
