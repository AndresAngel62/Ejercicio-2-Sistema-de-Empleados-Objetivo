public class Personal_Erencia extends Personal{

    protected float bono;


    public Personal_Erencia(String nombre,float salario,float bono){
        super(nombre,salario);
        this.bono=bono;

    }
    @Override
       public void calcularSalario(){
        System.out.println("Salario base: "+this.salario);
        System.out.println("Bono: "+this.bono);
        System.out.println("Total: "+(this.salario+this.bono));
    }
    public void nombre(){
        System.out.println("Nombre: "+this.nombre);
    }




    
}
