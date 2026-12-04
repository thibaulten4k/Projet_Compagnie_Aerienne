import java.util.ArrayList;
import java.time.LocalDate;

public class Passager extends Personne {

    private String passeport;

    private ArrayList<Reservation> reservations = new ArrayList<>();

    private static ArrayList<Passager> passagers = new ArrayList<>();

    public Passager(int identifiant, String nom, String adresse, String contact, String passeport) {

        super(identifiant, nom, adresse, contact);
        this.passeport = passeport;
    }

    public String getPasseport() {
        return passeport;
    }

    public void setPasseport(String passeport) {
        this.passeport = passeport;
    }

    public ArrayList<Reservation> getReservations() {
        return new ArrayList<>(reservations);
    }

    public Reservation reserverVol(int numeroReservation, Vol vol) {

        if (vol == null || vol.getEtat().equals("Annule")) {
            return null;
        }
        Reservation reservation = Reservation.chercherReservation(numeroReservation);

        if (reservation == null) {
            reservation = new Reservation(numeroReservation, LocalDate.now(), "En attente", this);
            Reservation.ajouterReservation(reservation);
            reservations.add(reservation);

        } else if (reservation.getPassager() != this || reservation.getStatut().equals("Annulee")) {
            return null;
        }
        reservation.ajouterVol(vol);
        return reservation;
    }

    public void annulerReservation(int numeroReservation) {
        Reservation reservation = obtenirReservations(numeroReservation);

        if (reservation != null) {
            Reservation.annulerReservation(numeroReservation);
        }
    }

    public Reservation obtenirReservations(int numeroReservation) {
        for (Reservation reservation : reservations) {
            if (reservation.getNumeroReservation() == numeroReservation) {
                return reservation;
            }
        }
        return null;
    }

    public static void ajouterPassager(Passager passager) {
        if (chercherPersonne(passager.getIdentifiant()) == null) {
            passagers.add(passager);
            ajouterPersonne(passager);
        }
    }

    public static Passager chercherPassager(int identifiant) {
        for (Passager passager : passagers) {
            if (passager.getIdentifiant() == identifiant) {
                return passager;
            }
        }
        return null;
    }

    public static void modifierPassager(int identifiant, String nom, String adresse, String contact, String passeport) {
        Passager passager = chercherPassager(identifiant);

        if (passager != null) {
            passager.setNom(nom);
            passager.setAdresse(adresse);
            passager.setContact(contact);
            passager.setPasseport(passeport);
        }
    }

    public static void supprimerPassager(int identifiant) {
        Passager passager = chercherPassager(identifiant);

        if (passager != null) {
            passagers.remove(passager);
            supprimerPersonne(identifiant);
        }
    }

    public static ArrayList<Passager> getPassagers() {
        return new ArrayList<>(passagers);
    }

    @Override
    public String obtenirInfos() {
        return super.obtenirInfos() + ", Passeport : " + passeport;
    }
}