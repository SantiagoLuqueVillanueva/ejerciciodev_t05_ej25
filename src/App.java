public class App {
    public static void main(String[] args) throws Exception {
        int numeroIntroducido = Integer.parseInt(System.console().readLine("Introduzca un número entero: "));
        
        int numero = numeroIntroducido;
        int volteado = 0;

        while (numero > 0){
            volteado = (volteado * 10) + (numero % 10);
            numero /= 10;
        }
        System.out.printf("Si le damos la vuelta al %d tenemos el %d.", numeroIntroducido, volteado);
    }
}
