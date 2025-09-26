package exercice1;

import sun.reflect.generics.reflectiveObjects.NotImplementedException;

import java.util.Scanner;

public class ListeNotes {
    private double[] notes;
    private boolean trie = false;
    /**
     * Crée une ListeNotes contenant un tableau de notes par défaut.
     */
    public ListeNotes() {
        notes = new double[]{85.0,59.4,78.3,48.6,77.5,92.1,64.8,55.25,36.75,90.25};
    }
    /**
     * Crée une ListeNotes contenant le tableau reçu en paramètre.
     * @param valeurs tableau servant à initialiser le tableau de notes
     */
    public ListeNotes(double[] valeurs) {
        throw new NotImplementedException();
    }
    /**
     * Retourne chaine contenant les notes du tableau séparées par un point-virgule. La chaine est délimitée par des
     * crochets.
     * @return chaine contenant les notes du tableau de notes
     */
    @Override
    public String toString() {
        String str = "[";
        for(int i=0;i< notes.length;i++){
            if (i < notes.length -1 ) {
                str = str + notes[i] + ";";
            }
            else {
                str = str + notes[i];
            }

        }

        str = str +  "]";
        return str;
    }

    /**
     * Retourne la moyenne des notes du tableau de notes.
     * @return la moyenne des notes du tableau de notes
     */
    public double getMoyenne() {
      double moyenne = 0;
      double total = 0;

      for (int i=0;i< notes.length;i++) {
          total += notes[i];
      }
        moyenne= total/notes.length;
        return moyenne;
    }
    /**
     * Retourne la plus petite valeur du tableau de notes
     * @return la plus petite valeur du tableau de notes
     */
    public double getMinimum() {
        double minimum = Double.POSITIVE_INFINITY;

        for (int i=0;i< notes.length;i++) {
            if (minimum>notes[i]){
                minimum=notes[i];
            }
        }
        return minimum;
    }
    /**
     * Retourne un tableau contenant toutes les notes entre un minimum et un maximum. Le tableau retourné ne doit pas
     * contenir des cases vides.
     * @param min la note minimale
     * @param max la note maximale
     * @return tableau contenant toutes les notes du tableau comprises entre min et max, inclusivement
     */


    private Scanner sc1;



    public String getNotesParIntervalle() {
        double  minimale;
        double  maximale;
        String  intervalleResultat="";


        sc1 =new Scanner(System.in);

        System.out.println("Quelle est la note minimale ?");
        minimale = sc1.nextDouble();
        System.out.println("Quelle est la note maximale ?");
        maximale = sc1.nextDouble();
        System.out.println("valeur minimal: " + minimale+"%" + " valeur maximal: " + maximale+"%");



        for(int i=0;i< notes.length;i++){
            if (notes[i] > minimale && notes[i] < maximale ) {

                intervalleResultat += notes[i] + " "+"%  ";
            }
        }
        return intervalleResultat;



    }
    /**
     * Trie le tableau des notes par ordre croissant
     */
    public void trier() {
        double temp;
        int i, j, positionPlusPetit;
        for (i = 0; i < notes.length - 1; ++i) {
            positionPlusPetit = i;
            for (j = i + 1; j < notes.length; j++) {
                if (notes[j] < notes[positionPlusPetit])
                    positionPlusPetit = j;
            }
            temp = notes[positionPlusPetit];
            notes[positionPlusPetit] = notes[i];
            notes[i] = temp;
        }

        System.out.print("Tableau trié: ");
        for (int k = 0; k < notes.length; k++) {
            System.out.print(notes[k] + " ");

        }

        trie = true;

    }

    /**
     * Recherche une note dans le tableau de notes et retourne le plus petit indice de case la contenant. Cette méthode
     * vérifie si le tableau est trié, elle effectue une recherche binaire. Sinon, elle effectue une recherche séquentielle.
     * @param note  la note à chercher
     * @return le plus petit indice de case contenant la note, si la note existe dans le tableau de notes. Retourne -1,
     *          si la note n'existe pas dans le tableau
     */

//85.0,59.4,78.3,48.6,77.5,92.1,64.8,55.25,36.75,90.25
    private Scanner sc2;

    public void getIndice() {
        sc2 = new Scanner(System.in);
        System.out.println("Quelle est la note recherchée ?");
        String saisie = sc2.next().trim();
        saisie = saisie.replace(",", "."); // accepte 48,6 ou 48.6

        double note;
           note = Double.parseDouble(saisie);
        final double EPSILON = 1e-6;
        int position = -1;

        // pas triee (sequentielle)
        if (!trie) {
            for (int i = 0; i < notes.length; i++) {
                if (Math.abs(notes[i] - note) < EPSILON) {
                    position = i + 1;
                    break;
                }
            }
        } else {
            // triee (binaire)
            int debut = 0;
            int fin = notes.length - 1;
            int milieu = -1; //pourquoi on set la valeur a -1 si 2 lignes plus bas on la change?
            while (debut <= fin) {
                milieu = (debut + fin) / 2;
                if (Math.abs(notes[milieu] - note) < EPSILON) {
                    position = milieu + 1;
                    break;
                } else if (notes[milieu] > note) {
                    debut= milieu - 1;
                } else {
                    fin = milieu + 1;
                }
            }
        }
        // Print
        if (position == -1) {
            System.out.println("La note: " + note + " ne fait pas partie de la base de donnees ");
        } else {
            System.out.println("La note: " + note + " est à la position: " + position);
        }
    }
    /**
     * Insère une nouvelle note à une position spécifique. La dernière note est retirée du tableau et retournée.
     * @param v la nouvelle note à insérer
     * @param position indice à partir de laquelle seront insérées les notes
     * @return la note retirée du tableau
     */
    public double inserer(double v, int position) {
        throw new NotImplementedException();
    }
    /**
     * Insère une liste de notes à une position spécifique.
     * @param t tableau contenant les notes à insérer
     * @param position indice à partir de laquelle seront insérées les notes
     * @return tableau contenant toutes les notes retirées du tableau
     */
    public double[] inserer(double[] t, int position) {
        //Cette méthode doit utiliser la méthode inserer() précédente.
        throw new NotImplementedException();
    }
}