import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);


        System.out.print("Podaj ciąg znaków: ");
        String ciag = scanner.nextLine();


        int liczbaZnakowInterpunkcyjnych = 0;
        for (int i = 0; i < ciag.length(); i++) {
            char znak = ciag.charAt(i);
            if (Character.isLetterOrDigit(znak)) {
                continue; 
            }

            if (znak == '!' || znak == '"' || znak == '#') {
                liczbaZnakowInterpunkcyjnych++;
            }
        }


        System.out.println("Liczba znaków interpunkcyjnych w podanym ciągu: " + liczbaZnakowInterpunkcyjnych);

        scanner.close();
    }
}