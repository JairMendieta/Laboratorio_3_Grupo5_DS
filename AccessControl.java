import java.util.Scanner;

public class AccessControl {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        String Email = "j@gmail.com";
        String Password = "jair2300";

        int attempts = 3;
        boolean access = false;

        try {
            System.out.print("Ingresa tu email: ");
            String user = sc.nextLine();
            if (user.isEmpty()) {
                throw new Exception("El correo electrónico no puede estar vacío.");
            }
            if (!Email.equals(user)) {
                System.out.println("Correo electrónico incorrecto.");
                System.out.println("Acceso bloqueado.");
                sc.close();
                return;
            }
            while (attempts > 0 && !access) {
                System.out.print("Ingresa tu contraseña: ");
                String pass = sc.nextLine();

                try {
                    if (pass.isEmpty()) {
                        throw new Exception("La contraseña no puede estar vacía");
                    }

                    if (Password.equals(pass)) {
                        access = true;
                        System.out.println("Acceso concedido");
                    } else {
                        attempts--;
                        System.out.println("Contraseña incorrecta. Intentos restantes: " + attempts);
                    }

                } catch (Exception e) {
                    attempts--;
                    System.out.println("Error: " + e.getMessage());
                    System.out.println("Intentos restantes: " + attempts);
                }
            }

            if (!access) {
                System.out.println("Acceso bloqueado.");
            }

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }

        sc.close();
    }
}