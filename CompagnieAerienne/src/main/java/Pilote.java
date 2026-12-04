import java.util.ArrayList;
import java.time.LocalDate;

public class Pilote extends Employe {

    private String licence;
    private int heuresDeVol;

    private ArrayList<Vol> vols = new ArrayList<>();

    private static ArrayList<Pilote> pilotes = new ArrayList<>();

    public Pilote(int identifiant, String nom, String adresse, String contact, int numeroEmploye, LocalDate dateEmbauche, String licence, int heuresDeVol) {

        super(identifiant, nom, adresse, contact, numeroEmploye, dateEmbauche);

        this.licence = licence;
        this.heuresDeVol = heuresDeVol;
    }

    public String getLicence() {
        return licence;
    }

    public void setLicence(String licence) {
        this.licence = licence;
    }

    public int getHeuresDeVol() {
        return heuresDeVol;
    }

    public void setHeuresDeVol(int heuresDeVol) {
        this.heuresDeVol = heuresDeVol;
    }

    public ArrayList<Vol> getVolsAffectes() {
        return new ArrayList<>(vols);
    }

    public void affecterVol(Vol vol) {
        if (vol != null && !vol.getEtat().equals("Annule")) {
            if (vol.getPilote() == null || vol.getPilote() == this) {
                if (!vols.contains(vol)) {
                    vols.add(vol);
                }
                vol.setPilote(this);
            }
        }
    }

    public Vol obtenirVol(String numeroVol) {
        for (Vol vol : vols) {
            if (vol.getNumeroVol().equals(numeroVol)) {
                return vol;
            }
        }
        return null;
    }

    public static void ajouterPilote(Pilote pilote) {
        if (chercherEmploye(pilote.getNumeroEmploye()) == null
                && chercherPersonne(pilote.getIdentifiant()) == null) {
            pilotes.add(pilote);
            ajouterEmploye(pilote);
        }
    }

    public static Pilote chercherPilote(int numeroEmploye) {
        for (Pilote pilote : pilotes) {
            if (pilote.getNumeroEmploye() == numeroEmploye) {
                return pilote;
            }
        }
        return null;
    }

    public static void modifierPilote(int numeroEmploye, String licence, int heuresDeVol) {
        Pilote pilote = chercherPilote(numeroEmploye);

        if (pilote != null) {
            pilote.setLicence(licence);
            pilote.setHeuresDeVol(heuresDeVol);
        }
    }

    public static void supprimerPilote(int numeroEmploye) {
        Pilote pilote = chercherPilote(numeroEmploye);

        if (pilote != null) {
            pilotes.remove(pilote);
            supprimerEmploye(numeroEmploye);
        }
    }

    public static ArrayList<Pilote> getPilotes() {
        return new ArrayList<>(pilotes);
    }

    @Override
    public String obtenirInfos() {
        return super.obtenirInfos() + ", Licence : " + licence + ", Heures de vol : " + heuresDeVol;
    }
}