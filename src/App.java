public class App {
    public static void main(String[] args) throws Exception {
        long numCompleto = Long
                .parseLong(System.console().readLine("Por favor, introduzca un número entero positivo: "));
        int partir = Integer.parseInt(
                System.console().readLine("Introduzca la posición a partir de la cual quiere partir el número: "));
        int longitud = 0;
        int longitud1 = 0;
        int longitud2 = 0;
        long aux = numCompleto;

        while (aux != 0) {
            longitud++;
            aux /= 10;
        }

        long divisor = (long) (Math.pow(10, longitud - partir + 1));

        long num1 = numCompleto / divisor;
        long num2 = numCompleto % divisor;

        long aux1 = num1;
        long aux2 = num2;
        while (aux1 != 0) {
            longitud1++;
            aux1 /= 10;
        }
        while (aux2 != 0) {
            longitud2++;
            aux2 /= 10;
        }

        int ceros = longitud - (longitud1 + longitud2 - 1);

        System.out.printf("Los números partidos son el %d y el %0" + ceros + "d", num1, num2);

    }
}
