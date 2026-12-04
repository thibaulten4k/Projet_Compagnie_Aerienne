import java.util.ArrayList;
import java.time.LocalDateTime;

public class Avion {

    private String immatriculation;
    private String modele;
    private int capacite;

    private ArrayList<Vol> vols = new ArrayList<>();

    private static ArrayList<Avion> avions = new ArrayList<>();

    public Avion(String immatriculation, String modele, int capacite) {
        this.immatriculation = immatriculation;
        this.modele = modele;
        this.capacite = capacite;
    }

    public String getImmatriculation() {
        return immatriculation;
    }

    public void setImmatriculation(String immatriculation) {
        this.immatriculation = immatriculation;
    }

    public String getModele() {
        return modele;
    }

    public void setModele(String modele) {
        this.modele = modele;
    }

    public int getCapacite() {
        return capacite;
    }

    public void setCapacite(int capacite) {
        this.capacite = capacite;
    }

    public ArrayList<Vol> getVols() {
        return new ArrayList<>(vols);
    }

    public boolean verifierDisponibilite(LocalDateTime depart, LocalDateTime arrivee) {

        if (depart == null || arrivee == null || !depart.isBefore(arrivee)) {
            return false;
        }

        for (Vol vol : vols) {
            if (!vol.getEtat().equals("Annule")) {

                if (depart.isBefore(vol.getDateHeureArrivee()) && arrivee.isAfter(vol.getDateHeureDepart())) {
                    return false;
                }
            }
        }
        return true;
    }

    public boolean affecterVol(Vol vol) {

        if (vol == null || vol.getEtat().equals("Annule")) {
            return false;
        }

        if (vols.contains(vol)) {

            return true;
        }

        if (vol.getAvion() != null) {

            return false;
        }

        if (verifierDisponibilite(vol.getDateHeureDepart(), vol.getDateHeureArrivee()) && vol.listingPassager().size() <= capacite) {

            vols.add(vol);
            vol.setAvion(this);
            return true;
        }

        return false;
    }

    public static void ajouterAvion(Avion avion) {
        if (chercherAvion(avion.getImmatriculation()) == null) {
            avions.add(avion);
        }
    }

    public static Avion chercherAvion(String immatriculation) {
        for (Avion avion : avions) {
            if (avion.getImmatriculation().equals(immatriculation)) {
                return avion;
            }
        }
        return null;
    }

    public static void modifierAvion(String immatriculation, String modele, int capacite) {
        Avion avion = chercherAvion(immatriculation);

        if (avion != null && capacite > 0) {
            avion.setModele(modele);
            avion.setCapacite(capacite);
        }
    }

    public static void supprimerAvion(String immatriculation) {
        Avion avion = chercherAvion(immatriculation);

        if (avion != null) {
            avions.remove(avion);
        }
    }

    public static ArrayList<Avion> getAvions() {
        return new ArrayList<>(avions);
    }

    @Override
    public String toString() {
        return "Immatriculation : " + immatriculation + ", Modele : " + modele + ", Capacite : " + capacite;
    }
}