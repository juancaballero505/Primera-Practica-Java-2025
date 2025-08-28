package inmuebles;

public class Lote {
    private static Integer idPadron=0;
   // private String lote;
    private float avaluoXmetro;
    private int superficie;
    private float resultado;
    private Edificio construccion;

    //Constructor
    public Lote(int superficie, float avaluoXmetro) {
        this.superficie = superficie;
        this.avaluoXmetro = avaluoXmetro;
        ++idPadron;
    }


    //gets y sets
    public Integer getIdPadron() {
        return idPadron;
    }

    public void setIdPadron(Integer idPadron) {
        this.idPadron = idPadron;
    }


    public float getAvaluoXmetro() {
        return avaluoXmetro;
    }

    public void setAvaluoXmetro(float avaluoXmetro) {
        this.avaluoXmetro = avaluoXmetro;
    }

    public int getSuperficie() {
        return superficie;
    }

    public void setSuperficie(int superficie) {
        this.superficie = superficie;
    }

    //metodos apartes
    public float valuar(){
        resultado = avaluoXmetro * superficie;
        return resultado;
    }

    public void mostrarInfo(){
        System.out.println("tengo una superficie de: "+superficie);
        System.out.println("Mi avalúo es de: "+ resultado);
    }
}
