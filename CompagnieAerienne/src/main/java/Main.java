import java.time.LocalDate;
import java.time.LocalDateTime;

public class Main {

    public static void main(String[] args) {


        Aeroport paris = new Aeroport("Charles de Gaulle", "Paris", "Aeroport international");
        Aeroport nice = new Aeroport("Celui de Nice", "Nice", "Aeroport international");

        Aeroport.ajouterAeroport(paris);
        Aeroport.ajouterAeroport(nice);

        Avion avion = new Avion("F-ABCD", "Airbus A320", 180);
        Avion.ajouterAvion(avion);

        Pilote pilote = new Pilote(1, "Houemabe Thibault", "4 rue du commandant louis bouchet", "0752438384", 1, LocalDate.of(2020, 5, 12), "LIC123", 0);
        Pilote.ajouterPilote(pilote);

        PersonnelCabine personnel = new PersonnelCabine(2, "Cubaud Lana", "Paris", "0600000002", 2, LocalDate.of(2022, 3, 10), "Securite cabine");
        PersonnelCabine.ajouterPersonnel(personnel);

        Vol vol = new Vol("AF101", paris, nice,LocalDateTime.of(2026, 12, 10, 10, 0), LocalDateTime.of(2026, 12, 10, 12, 0), "Planifie");
        Vol.planifierVol(vol);
        avion.affecterVol(vol);
        pilote.affecterVol(vol);
        personnel.affecterVol(vol);

        Passager passager = new Passager(3, "Ma Chienne Rumba", "4 rue du commandant louis bouchet", "3630", "P123456");
        Passager.ajouterPassager(passager);

        Reservation reservation = passager.reserverVol(1001, vol);

        if (reservation != null) {
            reservation.confirmerReservation();
        }


        System.out.println(" COMPAGNIE AERIENNE ");

        System.out.println("Informations du vol :");
        System.out.println(vol);

        System.out.println("Avion :");
        System.out.println(vol.getAvion());

        System.out.println("Pilote :");
        System.out.println(pilote.obtenirInfos());

        System.out.println("Personnel cabine :");
        System.out.println(personnel.obtenirInfos());

        System.out.println("Passagers du vol :");

        for (Passager passager1 : vol.listingPassager()) {
            System.out.println(passager1.obtenirInfos());
        }

        System.out.println("Reservation :");
        System.out.println(reservation);


        passager.annulerReservation(1001);

        System.out.println("Statut apres annulation :");

        if (reservation != null) {
            System.out.println(reservation.getStatut());
        }
    }
}