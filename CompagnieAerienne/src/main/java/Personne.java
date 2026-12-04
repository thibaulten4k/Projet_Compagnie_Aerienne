import java.util.ArrayList;

public class Personne {

    private int identifiant;
    private String nom;
    private String adresse;
    private String contact;

    private static ArrayList<Personne> personnes = new ArrayList<>();

    public Personne(int identifiant, String nom, String adresse, String contact) {
        this.identifiant = identifiant;
        this.nom = nom;
        this.adresse = adresse;
        this.contact = contact;
    }

    public int getIdentifiant() {
        return identifiant;
    }

    public void setIdentifiant(int identifiant) {
        this.identifiant = identifiant;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getAdresse() {
        return adresse;
    }

    public void setAdresse(String adresse) {
        this.adresse = adresse;
    }

    public String getContact() {
        return contact;
    }

    public void setContact(String contact) {
        this.contact = contact;
    }

    public String obtenirInfos() {
        return "Identifiant : " + identifiant + ", Nom : " + nom + ", Adresse : " + adresse + ", Contact : " + contact;
    }

    public static void ajouterPersonne(Personne personne) {
        if (chercherPersonne(personne.getIdentifiant()) == null) {
            personnes.add(personne);
        }
    }

    public static Personne chercherPersonne(int identifiant) {
        for (Personne personne : personnes) {
            if (personne.getIdentifiant() == identifiant) {
                return personne;
            }
        }
        return null;
    }

    public static void modifierPersonne(int identifiant, String nom, String adresse, String contact) {
        Personne personne = chercherPersonne(identifiant);

        if (personne != null) {
            personne.setNom(nom);
            personne.setAdresse(adresse);
            personne.setContact(contact);
        }
    }

    public static void supprimerPersonne(int identifiant) {
        Personne personne = chercherPersonne(identifiant);

        if (personne != null) {
            personnes.remove(personne);
        }
    }

    public static ArrayList<Personne> getPersonnes() {
        return new ArrayList<>(personnes);
    }

    @Override
    public String toString() {
        return obtenirInfos();
    }
}