public class App {
    public static void main(String[] args) throws Exception {
        System.out.println("Este programa adivinar tu número");
        int min = 0;
        int max = 0;
        boolean correcto = false;
        do {
            try {
                max = Integer.parseInt(System.console().readLine("Introduzca el número máximo: "));
                correcto = true;
            } catch (NumberFormatException e) {
                System.out.println("Debes introducir un numero entero");
                correcto = false;
            } catch (Exception e) {
                System.out.println("Se a prodicido un Error Inesperado, Intentelo de nuevo");
                correcto = false;
            }
        } while (!correcto);

        boolean acertado = false;
        int centro;
        String menorMayor = "";
        String acertadoString = "";

        do {
            centro = min + (max - min) / 2;

            System.out.println(centro);
            try {
                acertadoString = System.console().readLine("Es este el Numero: ").toLowerCase();
            } catch (Exception e) {
                System.out.println("Se a prodicido un Error Inesperado, Intentelo de nuevo");
                return;
            }

            if (acertadoString.equals("si")) {
                System.out.println("Bien, acerte el numero");
                acertado = true;

            } else if (acertadoString.equals("no"))  {
                menorMayor = System.console().readLine("Es Mayor o Menor: ").toLowerCase();

                if (menorMayor.equals("mayor")) {
                    min = centro;
                } else if (menorMayor.equals("menor")) {
                    max = centro;
                }
            }else {
            }

        } while (!acertado);
    }
}
