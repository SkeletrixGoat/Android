public class Main {

    public static int Ignacy(String tekst) {
        char[] litery = {
                'a', 'ą', 'e', 'ę', 'i', 'o', 'u', 'ó', 'y',
                'A', 'Ą', 'E', 'Ę', 'I', 'O', 'U', 'Ó', 'Y'

        };
        int wynik1 = 0;
        for (int i = 0; i < tekst.length(); i++) {
            char znak = tekst.charAt(i);

            for (char x : litery) {
                if (znak == x) {
                    wynik1++;
                }
            }
        }
        return wynik1;
    }

    public static StringBuilder Usuń(String tekst) {
        StringBuilder wynik = new StringBuilder();

        for (int i = 0; i < tekst.length(); i++) {
            char znak = tekst.charAt(i);
            char nastepnyZnak = 0;

            if(i<tekst.length()-1) nastepnyZnak = tekst.charAt(i+1);

            if(znak == nastepnyZnak) {
                wynik.append("");
            } else {
                wynik.append(znak);
            }

        }

        return wynik;
    }





    public static void main(String[] args) {
        String tekst = "ala ma kota";
        String tekst2 = "IGGGGGNACCCCCCCy ";

        System.out.println(Ignacy(tekst));
        System.out.println(Usuń(tekst2));


    }
}