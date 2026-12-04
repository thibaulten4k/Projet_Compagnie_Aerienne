import java.util.ArrayList;
import java.time.LocalDate;

public class Reservation {

    private int numeroReservation;
    private LocalDate dateReservation;
    private String statut;
    private Passager passager;
    private ArrayList<Vol> volsReserves = new ArrayList<>();
    private static ArrayList<Reservation> reservations = new ArrayList<>();

    public Reservation(int numeroReservation, LocalDate dateReservation, String statut, Passager passager) {

        this.numeroReservation = numeroReservation;
        this.dateReservation = dateReservation;
        this.statut = statut;
        this.passager = passager;
    }

    public int getNumeroReservation() {
        return numeroReservation;
    }

    public void setNumeroReservation(int numeroReservation) {
        this.numeroReservation = numeroReservation;
    }

    public LocalDate getDateReservation() {
        return dateReservation;
    }

    public void setDateReservation(LocalDate dateReservation) {
        this.dateReservation = dateReservation;
    }

    public String getStatut() {
        return statut;
    }

    public void setStatut(String statut) {
        this.statut = statut;
    }

    public Passager getPassager() {
        return passager;
    }

    public void setPassager(Passager passager) {
        this.passager = passager;
    }

    public ArrayList<Vol> getVolsReserves() {
        return new ArrayList<>(volsReserves);
    }

    public boolean ajouterVol(Vol vol) {

        if (vol == null || vol.getEtat().equals("Annule")
                || statut.equals("Annulee")) {
            return false;
        }

        if (volsReserves.contains(vol)) {
            return true;
        }

        if (vol.getAvion() != null && !vol.listingPassager().contains(passager) && vol.listingPassager().size() >= vol.getAvion().getCapacite()) {
            return false;
        }

        volsReserves.add(vol);
        vol.ajouterReservationAuVol(this);

        return true;
    }

    public void confirmerReservation() {
        if (!statut.equals("Annulee") && !volsReserves.isEmpty()) {
            statut = "Confirmee";
        }
    }

    public void annulerReservation() {
        statut = "Annulee";
    }

    public static void ajouterReservation(Reservation reservation) {
        if (chercherReservation(reservation.getNumeroReservation()) == null) {

            reservations.add(reservation);
        }
    }

    public static Reservation chercherReservation(int numeroReservation) {
        for (Reservation reservation : reservations) {
            if (reservation.getNumeroReservation() == numeroReservation) {
                return reservation;
            }
        }
        return null;
    }

    public static Reservation obtenirReservations(int numeroReservation) {
        return chercherReservation(numeroReservation);
    }

    public static void modifierReservation(int numeroReservation, LocalDate dateReservation) {
        Reservation reservation = chercherReservation(numeroReservation);

        if (reservation != null) {
            reservation.setDateReservation(dateReservation);
        }
    }

    public static void supprimerReservation(int numeroReservation) {
        Reservation reservation = chercherReservation(numeroReservation);

        if (reservation != null) {
            reservation.annulerReservation();
            reservations.remove(reservation);
        }
    }

    public static void annulerReservation(int numeroReservation) {
        Reservation reservation = chercherReservation(numeroReservation);

        if (reservation != null) {
            reservation.annulerReservation();
            System.out.println("Reservation annulee.");
        }
    }

    public static ArrayList<Reservation> getReservations() {
        return new ArrayList<>(reservations);
    }

    @Override
    public String toString() {
        return "Reservation : " + numeroReservation + ", Date : " + dateReservation + ", Statut : " + statut + ", Passager : " + passager.getNom() + ", Vols reserves : " + volsReserves;
    }
}