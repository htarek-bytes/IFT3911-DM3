package reservation.application;
import reservation.domaine.*;
import reservation.creation.*;
import java.time.LocalDateTime;
import java.util.*;
import java.math.BigDecimal;

public final class Demo {
    public static SystemeReservation donneesInitiales() {
        SystemeReservation s = new SystemeReservation();
        for (String mode : new String[]{"avion", "train", "bateau"}) {
            FabriqueTransport f = s.fabrique(mode);
            PointDeService o = f.creerPointDeService(mode.equals("avion") ? "YUL" : "DEP", "Depart");
            PointDeService d = f.creerPointDeService(mode.equals("avion") ? "YYZ" : "ARR", "Arrivee");
            Transporteur t = f.creerTransporteur(mode.equals("avion") ? "AC" : "TR", "Transporteur");
            s.creer(o); s.creer(d); s.creer(t);
            List<PointDeService> escales = Arrays.asList(o, d);
            if (mode.equals("bateau")) {
                PointDeService e = f.creerPointDeService("ESC", "Troisieme port");
                s.creer(e);
                escales = Arrays.asList(o, d, e, o);
            }
            for (int i = 1; i <= 3; i++) {
                String id = mode.equals("avion") ? String.format("AC%04d", i) : mode + "-" + i;
                LocalDateTime dep = LocalDateTime.of(2026, 12, 10 + i, 10, 0);
                s.creer(f.creerVoyage(id, t, escales, dep, dep.plusHours(2)));
            }
        }
        return s;
    }
    public static void main(String[] args) {
        SystemeReservation s = donneesInitiales();
        for (Entite e : s.consulter()) System.out.println(e.getClass().getSimpleName() + " " + e.getId());
        s.affecterPrix("AC0001", "Economie", new BigDecimal("237.00"));
        System.out.println("Prix ajoute : " + s.consulterPrix("AC0001", "Economie"));
        s.annuler();
        System.out.println("Prix apres annulation : " + s.consulterPrix("AC0001", "Economie"));
    }
}
