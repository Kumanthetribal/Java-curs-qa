public class EmailProcessor {
    public static void main(String[] args) {
        String email = "GeORGe.DatCU@test.com";
        char caracter = 'a';

        //Standard declarat variabilele in Java --> camelCase
        // alte limbaje --> snake_case
        String firstNameLastName;
        String first_name_last_name;

        // Verifică dacă conține "@"
        System.out.println("Este un email valid? " + email.contains("@"));

        // Găsește indexul lui "@"
        int atIndex = email.indexOf("@");
        int atIndexCorrection = atIndex + 1;
        System.out.println("Afiseaza indexul/pozitia caracterului @: " + atIndexCorrection);

        // Extrage username-ul
        String username = email.substring(0, atIndex);

        // Afișează cu majuscule
        System.out.println("Username: " + username.toUpperCase()); // Output: NUME.PRENUME
        System.out.println("Username: " + username.toLowerCase()); // Output: NUME.PRENUME
    }

}
