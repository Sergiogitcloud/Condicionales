import java.util.Scanner;

public class Condicionales_Ej7 {
    public static void main(String[] args) {
        //declaramos las variables
        double SalarioAnual;
        int AnnosAntigüedad;
        //iniciamos el scanner y pedimos el valor
        Scanner myScanner = new Scanner(System.in);
        System.out.println("Introduce tu salario anual : ");
        SalarioAnual =myScanner.nextDouble();
        System.out.println("Introduce cuntos años llevas en la empresa : ");
        AnnosAntigüedad = myScanner.nextInt();
        //iniciamos el if para ver si es legible
        if (SalarioAnual>=30_000 && AnnosAntigüedad>=5) {
            System.out.println("Prestamo aprobado");
        }else if (SalarioAnual<30_000 && AnnosAntigüedad>=10) {//iniciamos un if para ver si tienes que hacerse una revision especial
            System.out.println("Revisión Especial Requerida");
        }else{//si no es ninguna de las dos cosas el prestamo es denegado
            System.out.println("Préstamo Denegado");
        }
        myScanner.close();
    }
}
