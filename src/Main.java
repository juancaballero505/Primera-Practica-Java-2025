import inmuebles.Edificio;
import inmuebles.Escritura;
import inmuebles.Lote;
import inmuebles.Registro;

public class Main {
    public static void main(String[] args) {
        Lote lote1 = new Lote(150,20000.0f);
        Escritura escritura1= new Escritura(1,150,"Suipacha 350");
        Registro registro1 = new Registro(10.5f,"Mendoza",15.3f);
        registro1.registrar(lote1,escritura1);
        registro1.emitirBoletos();
        Lote lote2 = new Lote(250,40000.0f);
        Escritura escritura2= new Escritura(2,350,"Rioja 350");
        Edificio edificio1=new Edificio(100);
        Registro registro2 = new Registro(20.5f,"Mendoza",45.3f);
        registro2.registrar(lote2,escritura2);
        registro2.emitirBoletos();



    }
}