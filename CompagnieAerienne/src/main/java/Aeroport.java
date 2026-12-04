import java.util.ArrayList;

public class Aeroport {

    private String nom;
    private String ville;
    private String description;
    private ArrayList<Vol> vols = new ArrayList<>();
    private static ArrayList<Aeroport> aeroports = new ArrayList<>();

    public Aeroport(String nomAeroport, String ville, String description) {
        this.nom = nomAeroport;
        this.ville = ville;
        this.description = description;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getVille() {
        return ville;
    }

    public void setVille(String ville) {
        this.ville = ville;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public ArrayList<Vol> getVols() {
        return new ArrayList<>(vols);
    }

    public void affecterVol(Vol vol) {
        if (vol != null && !vols.contains(vol)) {
            if (vol.getOrigine() == this || vol.getDestination() == this) {
                vols.add(vol);
            }
        }
    }

    public static void ajouterAeroport(Aeroport aeroport) {
        if (chercherAeroport(aeroport.getNom()) == null) {
            aeroports.add(aeroport);
        }
    }

    public static Aeroport chercherAeroport(String nom) {
        for (Aeroport aeroport : aeroports) {
            if (aeroport.getNom().equalsIgnoreCase(nom)) {
                return aeroport;
            }
        }
        return null;
    }

    public static void modifierAeroport(String nom, String ville, String description) {

        Aeroport newAeroport = chercherAeroport(nom);

        if (newAeroport != null) {
            newAeroport.setVille(ville);
            newAeroport.setDescription(description);
        }
    }

    public static void supprimerAeroport(String nom) {
        Aeroport aeroport = chercherAeroport(nom);

        if (aeroport != null) {
            aeroports.remove(aeroport);
        }
    }

    public static ArrayList<Aeroport> getAeroports() {
        return new ArrayList<>(aeroports);
    }

    @Override
    public String toString() {
        return "Aeroport : " + nom + ", Ville : " + ville + ", Description : " + description;
    }
}