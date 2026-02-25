public class Main {

    public static void main(String[]adrs){
        Personal per=new Personal("Andres",1200);
        per.calcularSalario();
        per.nombre();

        Personal_Erencia per2=new Personal_Erencia("Angel",1400,200);
        per2.calcularSalario();
        per2.nombre();

    }
    
}
