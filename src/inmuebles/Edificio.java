package inmuebles;

public class Edificio {
    private float avaluoXmtr;

    //constructor
    public Edificio(float avaluoXmtr) {
        this.avaluoXmtr = avaluoXmtr;
    }

    //gets y sets
    public float getAvaluoXmtr() {
        return avaluoXmtr;
    }

    public void setAvaluoXmtr(float avaluoXmtr) {
        this.avaluoXmtr = avaluoXmtr;
    }

    //metodos apartes
    public void valuar(){
        System.out.println("Estoy valuado");
    }

    public void demoler(){
        System.out.println("Demolido");
    }
}
