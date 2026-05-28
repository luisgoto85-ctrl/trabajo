public class app {
    public static void main(String[] args) {
        Empleado empleado = new Empleado("luis", 2.0000);
        empleado.getSalario();
    }
}

class Empleado{
   private String nombre;
   private double salario;

    Empleado(String nombre, double salario){
        this.nombre = nombre;
        this.salario = salario;

    }

        double getSalario(){
            System.out.println(this.salario);
        }

        void calcular(){

        }
    

}
