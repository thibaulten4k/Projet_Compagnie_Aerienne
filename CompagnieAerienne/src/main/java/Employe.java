import java.util.ArrayList;
import java.time.LocalDate;

public class Employe extends Personne {

    private int numeroEmploye;
    private LocalDate dateEmbauche;

    private static ArrayList<Employe> employes = new ArrayList<>();

    public Employe(int identifiant, String nom, String adresse, String contact, int numeroEmploye, LocalDate dateEmbauche) {

        super(identifiant, nom, adresse, contact);
        this.numeroEmploye = numeroEmploye;
        this.dateEmbauche = dateEmbauche;
    }

    public int getNumeroEmploye() {
        return numeroEmploye;
    }

    public void setNumeroEmploye(int numeroEmploye) {
        this.numeroEmploye = numeroEmploye;
    }

    public LocalDate getDateEmbauche() {
        return dateEmbauche;
    }

    public void setDateEmbauche(LocalDate dateEmbauche) {
        this.dateEmbauche = dateEmbauche;
    }

    public String obtenirRole() {
        if (this instanceof Pilote) {
            return "Pilote";
        }

        if (this instanceof PersonnelCabine) {
            return "Personnel cabine";
        }

        return "Employe";
    }

    public static String obtenirRole(int identifiant) {
        for (Employe employe : employes) {
            if (employe.getIdentifiant() == identifiant) {
                return employe.obtenirRole();
            }
        }
        return "Employe introuvable";
    }

    public static void ajouterEmploye(Employe newEmploye) {
        if (chercherEmploye(newEmploye.getNumeroEmploye()) == null && chercherPersonne(newEmploye.getIdentifiant()) == null) {
            employes.add(newEmploye);
            ajouterPersonne(newEmploye);
        }
    }

    public static Employe chercherEmploye(int numeroEmploye) {
        for (Employe employe : employes) {
            if (employe.getNumeroEmploye() == numeroEmploye) {
                return employe;
            }
        }
        return null;
    }

    public static void modifierEmploye(int numeroEmploye, String nom, String adresse, String contact, LocalDate dateEmbauche) {
        Employe employe = chercherEmploye(numeroEmploye);

        if (employe != null) {
            employe.setNom(nom);
            employe.setAdresse(adresse);
            employe.setContact(contact);
            employe.setDateEmbauche(dateEmbauche);
        }
    }

    public static void supprimerEmploye(int numeroEmploye) {
        Employe employe = chercherEmploye(numeroEmploye);

        if (employe != null) {
            employes.remove(employe);
            supprimerPersonne(employe.getIdentifiant());
        }
    }

    public static ArrayList<Employe> getEmployes() {
        return new ArrayList<>(employes);
    }

    @Override
    public String obtenirInfos() {
        return super.obtenirInfos() + ", Numero employe : " + numeroEmploye + ", Date embauche : " + dateEmbauche + ", Role : " + obtenirRole();
    }
}