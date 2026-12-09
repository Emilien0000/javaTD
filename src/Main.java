public class Main {

    static int tarif(int age, boolean etudiant) {
        if (age < 12) {
            return 5;
        } else if (etudiant) {
            return 7;
        } else if (age > 35) {
            return 10;
        } else {
            return 12; // tarif par défaut (à adapter)
        }
    }

    public static void main(String[] args) {
        int age = 15;
        boolean etudiant = true;
        int prix = tarif(age, etudiant);
        System.out.println(age + " ans, " + (etudiant ? "étudiant" : "non étudiant") + " : " + prix + " euros");
    }
}