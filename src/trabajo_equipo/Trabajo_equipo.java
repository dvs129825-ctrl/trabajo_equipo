package trabajo_equipo;

import java.util.Scanner;

public class Trabajo_equipo {

    public static void main(String[] args) {
        Basica basica = new Basica();
        Avanzada avanzada= new Avanzada();
        
        Scanner scan = new Scanner(System.in);
        int a,b;
        String operacion;
        
        System.out.println("Ingrese el primer dato");
        a = scan.nextInt();
        System.out.println("Ingrese el segundo dato");
        b = scan.nextInt();
        
        System.out.println("¿Que operación deseas hacer? (+ - * /)");
        operacion = scan.nextLine();
        
        switch (operacion){
            case "+":  System.out.print("La suma de "+a+" + "+b+" es: "+ basica.Suma(a,b));
            case "-":  System.out.print("La resta de "+a+" - "+b+" es: "+ basica.Resta(a,b));
            case "*":  System.out.print("La multiplicación de "+a+" * "+b+" es: "+ avanzada.Multi(a,b));
            case "/":  System.out.print("La división de "+a+" / "+b+" es: "+ avanzada.Div(a,b));
        }
    }
    
}
