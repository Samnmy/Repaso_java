import java.util.HashMap;
import java.util.Map;
import java.util.Random;
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        //For

        System.out.println("Dame el numero de filas que quieres que tenga la piramide: ");
        int filas = sc.nextInt();
        int estrellas = 1;
        int espacios = (filas-1);

        for (int i = 0; i < filas ; i++) {
            System.out.println(" ".repeat(espacios) + "*".repeat(estrellas) + " ".repeat(espacios));
            espacios --;
            estrellas += 2;
        }

        //While

        System.out.println("Dame el numero de filas que quieres que tenga la piramide: ");
        int sFilas = sc.nextInt();
        int sEstrellas = 1;
        int sEspacios = (filas-1);

        while (sFilas != 0){
            System.out.println(" ".repeat(sEspacios) + "*".repeat(sEstrellas) + " ".repeat(sEspacios));
            sEspacios --;
            sEstrellas += 2;
            sFilas --;
        }

        //Capicúa

        System.out.println("Dame un numero: ");
        int num = sc.nextInt();
        int numOriginal = num;
        int numInvertido = 0;

        while (num != 0){
            int digito = num % 10;
            numInvertido = numInvertido * 10 + digito;
            num = num / 10;
        }

        System.out.println("Número original: " + numOriginal);
        System.out.println("Número invertido: " + numInvertido);

        if (numOriginal == numInvertido) {
            System.out.println("El número ES capicúa");
        } else {
            System.out.println("El número NO es capicúa");
        }

        // Adivina
        Random rand = new Random();
        int randomNumber = rand.nextInt(101);
        System.out.println("Numero Random: " + randomNumber);

        int Resp=0;

        do{
            System.out.println("Adivina el numero: ");
            Resp = sc.nextInt();

            if (Resp != randomNumber){
                System.out.println("Respuesta incorrecta");
            }

            if (Resp >= (randomNumber-5) && Resp <= (randomNumber+5) && Resp != randomNumber){
                System.out.println("¡Muy cerca!");
            }

            if (Resp == randomNumber){
                System.out.println("Adivinaste el numero GANASTE");
            }
        }while (Resp != 0 && Resp != randomNumber);

        //Conteo de palabras
        System.out.println("Cuantas palabras deseas ingresar?");
        int cPalabras = sc.nextInt();
        sc.nextLine();

        String[] Words = new String[cPalabras];

        System.out.println("Ingresa la palabra: ");
        for (int i = 0; i < cPalabras; i++) {
            System.out.println("palabra " + (i+1) + ": ");
            Words[i] = sc.nextLine();
        }

        Map<String, Integer> cont = new HashMap<>();

        for (String Word : Words){
            String palabraMinuscula = Word.toLowerCase();

            if (cont.containsKey(palabraMinuscula)) {
                int cActual = cont.get(palabraMinuscula);
                cont.put(palabraMinuscula, cActual + 1);
            } else {
                cont.put(palabraMinuscula, 1);
            }
        }

        System.out.println("Resultados ");
        for (Map.Entry<String, Integer> entrada : cont.entrySet()) {
            System.out.println(entrada.getKey() + " = " + entrada.getValue());
        }
    }
}