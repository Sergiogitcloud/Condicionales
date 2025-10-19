import java.util.Scanner;

public class Condicionales_Ej4 {
    public static void main(String[] args) {
        //Declaramos las variables
        double KilosPorAnimal,Alimento,ComidaDiaria;
        int NumAnimales;
        //Iniciamos el escaner y le pedimos los valores al usuario
        Scanner myScanner= new Scanner(System.in);
        System.out.println("Introduce la comida diaria");
        ComidaDiaria = myScanner.nextInt();
        System.out.println("Introduce el numero de animales");
        NumAnimales = myScanner .nextInt();
        System.out.println("Introduce los kilos por animal");
        KilosPorAnimal = myScanner .nextInt();
        if (NumAnimales <=0) {//Iniciamos un if para si el num de animales es 0 da error
            System.out.println("ERROR,no puedes tener 0 animales");
            NumAnimales = myScanner .nextInt();
            System.out.println("Introduce los kilos por animal");
        }
        //calculamos el alimento que necesitamos 
        Alimento = NumAnimales*KilosPorAnimal;
        //iniciamos un if para determinar si hay suficiente almento para cada animal
        if (ComidaDiaria >= Alimento) {
            System.out.println("Hay alimento suficiente para cada animal");
        }else{
            System.out.println("No hay alimento suficiente para cada animal");
        }
        //Inicimos un if para el caso de que sea negativo
        if (ComidaDiaria < Alimento) {
            Alimento = ComidaDiaria/NumAnimales;//calculamos cuanto alimento hay para cada animal
            System.out.println("Hay " + Alimento+" kg por animal");
        }
        myScanner.close();
    }
}
