package programa02;

import java.util.Scanner;

public class Programa02 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese nombre del empleado: ");
        String nombre = sc.nextLine();

        System.out.print("Ingrese horas trabajadas: ");
        double horas = sc.nextDouble();

        System.out.print("Ingrese tarifa por hora: ");
        double tarifa = sc.nextDouble();

        double sueldoBruto = horas * tarifa;
        double descuento = sueldoBruto * 0.13;
        double sueldoNeto = sueldoBruto - descuento;

        System.out.println("\nEmpleado: " + nombre);
        System.out.println("Sueldo bruto: " + sueldoBruto);
        System.out.println("Descuento ONP: " + descuento);
        System.out.println("Sueldo neto: " + sueldoNeto);
        System.out.println("Calculo realizado correctamente");
    }
}
