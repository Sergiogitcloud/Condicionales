import java.util.Scanner;

public class Condicionales_Ej8 {
    public static void main(String[] args) {
        //declaramos variables
        String usuario , contrasenna,admin="Sergio" ;
        Scanner myScanner=new Scanner(System.in);
        System.out.println("Introduce el nombre de usuario :");
        usuario=myScanner.nextLine();
        System.out.println("Introduce la contraseña :");
        contrasenna=myScanner.nextLine();
        if (usuario.isEmpty()) {
            System.out.println("ERROR,EL usuario no puede dejarse vacio");
            System.out.println("Introduce otra vez el nombre de usuario :");
            usuario=myScanner.nextLine();
        }else if (usuario.equals(admin)) {
            System.out.println("Usuario correcto");
        }
        if (contrasenna.length() <= 8 && !contrasenna.equals(admin)) {
            System.out.println("Contraseña Correcta");
        }else{
            System.out.println("ERROR,contrseña con longitud inferior a 8 dijitos o contraseña incorrecta");

        }
        if (usuario.equals(admin) && contrasenna.length() <= 8 && !contrasenna.equals(admin)) {
            System.out.println("Inicio de Sesión Exitoso");
        }else if (usuario.equals(admin) && !(contrasenna.length() <= 8 && !contrasenna.equals(admin))) {
            System.out.println("Error: Credenciales Inválidas");
        }else{
            System.out.println("Error: Usuario No Encontrado");
        }
        myScanner.close();
    }
}
