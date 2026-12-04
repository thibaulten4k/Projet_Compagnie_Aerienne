import java.util.ArrayList;
import java.time.LocalDate;
import java.time.LocalDateTime;

public class Vol {

    private String numeroVol;
    private Aeroport origine;
    private Aeroport destination;
    private LocalDateTime dateHeureDepart;
    private LocalDateTime dateHeureArrivee;
    private String etat;
    private Avion avion;
    private Pilote pilote;
    private ArrayList<PersonnelCabine> equipage = new ArrayList<>();
    private ArrayList<Reservation> reservations = new ArrayList<>();
    private static ArrayList<Vol> vols = new ArrayList<>();

    public Vol(String numeroVol, Aeroport origine, Aeroport destination, LocalDateTime dateHeureDepart, LocalDateTime dateHeureArrivee, String etat) {

        this.numeroVol = numeroVol;
        this.origine = origine;
        this.destination = destination;
        this.dateHeureDepart = dateHeureDepart;
        this.dateHeureArrivee = dateHeureArrivee;
        this.etat = etat;
    }

    public String getNumeroVol() {
        return numeroVol;
    }

    public void setNumeroVol(String numeroVol) {
        this.numeroVol = numeroVol;
    }

    public Aeroport getOrigine() {
        return origine;
    }

    public void setOrigine(Aeroport origine) {
        this.origine = origine;
    }

    public Aeroport getDestination() {
        return destination;
    }

    public void setDestination(Aeroport destination) {
        this.destination = destination;
    }

    public LocalDateTime getDateHeureDepart() {
        return dateHeureDepart;
    }

    public void setDateHeureDepart(LocalDateTime dateHeureDepart) {
        this.dateHeureDepart = dateHeureDepart;
    }

    public LocalDateTime getDateHeureArrivee() {
        return dateHeureArrivee;
    }

    public void setDateHeureArrivee(LocalDateTime dateHeureArrivee) {
        this.dateHeureArrivee = dateHeureArrivee;
    }

    public String getEtat() {
        return etat;
    }

    public void setEtat(String etat) {
        this.etat = etat;
    }

    public Avion getAvion() {
        return avion;
    }

    public void setAvion(Avion avion) {
        this.avion = avion;
    }

    public Pilote getPilote() {
        return pilote;
    }

    public void setPilote(Pilote pilote) {
        this.pilote = pilote;
    }

    public ArrayList<PersonnelCabine> getEquipage() {
        return new ArrayList<>(equipage);
    }

    public ArrayList<Reservation> getReservations() {
        return new ArrayList<>(reservations);
    }

    public void ajouterPersonnelCabine(PersonnelCabine personnel) {
        if (!equipage.contains(personnel)) {
            equipage.add(personnel);
        }
    }

    public void ajouterReservationAuVol(Reservation reservation) {
        if (!reservations.contains(reservation)) {
            reservations.add(reservation);
        }
    }

    public static boolean planifierVol(Vol vol) {

        if (vol.getOrigine() == null || vol.getDestination() == null || vol.getOrigine() == vol.getDestination() || vol.getDateHeureDepart() == null || vol.getDateHeureArrivee() == null || !vol.getDateHeureDepart().isBefore(vol.getDateHeureArrivee())) {
            return false;
        }

        if (chercherVol(vol.getNumeroVol()) != null) {
            return false;
        }

        ajouterVol(vol);

        return true;
    }

    public static ArrayList<Vol> obtenirPlanning(LocalDate date) {
        ArrayList<Vol> planning = new ArrayList<>();

        for (Vol vol : vols) {
            if (vol.getDateHeureDepart().toLocalDate().equals(date) && !vol.getEtat().equals("Annule")) {
                planning.add(vol);
            }
        }

        return planning;
    }

    public static void ajouterVol(Vol vol) {
        if (chercherVol(vol.getNumeroVol()) == null) {
            vols.add(vol);

            vol.getOrigine().affecterVol(vol);
            vol.getDestination().affecterVol(vol);
        }
    }

    public static Vol chercherVol(String numeroVol) {
        for (Vol vol : vols) {
            if (vol.getNumeroVol().equals(numeroVol)) {
                return vol;
            }
        }
        return null;
    }

    public static Vol obtenirVol(String numeroVol) {
        return chercherVol(numeroVol);
    }

    public static void modifierVol(String numeroVol, String etat) {
        Vol vol = chercherVol(numeroVol);

        if (vol != null) {
            if (etat.equals("Annule")) {
                annulerVol(numeroVol);
            } else {
                vol.setEtat(etat);
            }
        }
    }

    public static void supprimerVol(String numeroVol) {
        Vol vol = chercherVol(numeroVol);

        if (vol != null) {
            annulerVol(numeroVol);
            vols.remove(vol);
        }
    }

    public static void annulerVol(String numeroVol) {
        Vol vol = chercherVol(numeroVol);

        if (vol != null) {
            vol.setEtat("Annule");

            for (Reservation r : vol.reservations) {
                r.setStatut("Annulee");
            }

            System.out.println("Le vol " + numeroVol + " a ete annule.");
        }
    }

    public ArrayList<Passager> listingPassager() {
        ArrayList<Passager> passagers = new ArrayList<>();

        for (Reservation reservation : reservations) {
            if (!reservation.getStatut().equals("Annulee")) {
                if (!passagers.contains(reservation.getPassager())) {
                    passagers.add(reservation.getPassager());
                }
            }
        }

        return passagers;
    }

    public static ArrayList<Vol> getVols() {
        return new ArrayList<>(vols);
    }

    @Override
    public String toString() {
        return "Vol : " + numeroVol + ", Origine : " + origine.getNom() + ", Destination : " + destination.getNom() + ", Depart : " + dateHeureDepart + ", Arrivee : " + dateHeureArrivee + ", Etat : " + etat;
    }
}