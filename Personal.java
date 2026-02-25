public class Personal {

    protected String nombre;
    protected float salario;



    public Personal(String nombre,float salario){
        this.nombre=nombre;
        this.salario=salario;

    }
    public void calcularSalario(){
        System.out.println("Salario base: "+this.salario);
    }
    public void nombre(){
        System.out.println("Nombre: "+this.nombre);
    }



    
}
