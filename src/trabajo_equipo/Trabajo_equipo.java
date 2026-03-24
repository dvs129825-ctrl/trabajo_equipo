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
        operacion = scan.next();
        operacion.trim();
        
        switch (operacion){
            case "+":  System.out.println("La suma de "+a+" + "+b+" es: "+ basica.Suma(a,b)); break;
            case "-":  System.out.println("La resta de "+a+" - "+b+" es: "+ basica.Resta(a,b));break;
            case "*":  System.out.println("La multiplicación de "+a+" * "+b+" es: "+ avanzada.Multi(a,b));break;
            case "/":  System.out.println("La división de "+a+" / "+b+" es: "+ avanzada.Div(a,b));break;
            
            default: System.out.println("Valor incorrecto");
        }
    }
    
}