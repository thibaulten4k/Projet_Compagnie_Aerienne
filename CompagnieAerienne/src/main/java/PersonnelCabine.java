import java.util.ArrayList;
import java.time.LocalDate;

public class PersonnelCabine extends Employe {

    private String qualification;

    private ArrayList<Vol> vols = new ArrayList<>();

    private static ArrayList<PersonnelCabine> personnels =
            new ArrayList<>();

    public PersonnelCabine(int identifiant, String nom, String adresse, String contact, int numeroEmploye, LocalDate dateEmbauche, String qualification) {

        super(identifiant, nom, adresse, contact, numeroEmploye, dateEmbauche);

        this.qualification = qualification;
    }

    public String getQualification() {
        return qualification;
    }

    public void setQualification(String qualification) {
        this.qualification = qualification;
    }

    public ArrayList<Vol> getVolsAffectes() {
        return new ArrayList<>(vols);
    }

    public void affecterVol(Vol vol) {
        if (vol != null && !vol.getEtat().equals("Annule")) {
            if (!vols.contains(vol)) {
                vols.add(vol);
            }
            vol.ajouterPersonnelCabine(this);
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

    public static void ajouterPersonnel(PersonnelCabine personnel) {
        if (chercherEmploye(personnel.getNumeroEmploye()) == null && chercherPersonne(personnel.getIdentifiant()) == null) {
            personnels.add(personnel);
            ajouterEmploye(personnel);
        }
    }

    public static PersonnelCabine chercherPersonnel(int numeroEmploye) {
        for (PersonnelCabine personnel : personnels) {
            if (personnel.getNumeroEmploye() == numeroEmploye) {
                return personnel;
            }
        }
        return null;
    }

    public static void modifierPersonnel(int numeroEmploye, String qualification) {
        PersonnelCabine personnel = chercherPersonnel(numeroEmploye);

        if (personnel != null) {
            personnel.setQualification(qualification);
        }
    }

    public static void supprimerPersonnel(int numeroEmploye) {
        PersonnelCabine personnel = chercherPersonnel(numeroEmploye);

        if (personnel != null) {
            personnels.remove(personnel);
            supprimerEmploye(numeroEmploye);
        }
    }

    public static ArrayList<PersonnelCabine> getPersonnels() {
        return new ArrayList<>(personnels);
    }

    @Override
    public String obtenirInfos() {
        return super.obtenirInfos() + ", Qualification : " + qualification;
    }
}