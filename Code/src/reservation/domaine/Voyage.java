package reservation.domaine;
import java.time.LocalDateTime;
import java.util.*;

/** Les objets du domaine sont immuables pour conserver des annulations fiables. */
public abstract class Voyage implements Entite {
    private final String id;
    private final Transporteur transporteur;
    private final List<PointDeService> escales;
    private final LocalDateTime depart, arrivee;

    protected Voyage(String id, Transporteur transporteur, List<PointDeService> escales,
                     LocalDateTime depart, LocalDateTime arrivee) {
        if (id == null || id.trim().isEmpty() || transporteur == null || escales == null
                || escales.size() < 2 || depart == null || arrivee == null || !arrivee.isAfter(depart)) {
            throw new IllegalArgumentException("Voyage incomplet ou horaire invalide");
        }
        for (PointDeService lieu : escales) Objects.requireNonNull(lieu, "Escale absente");
        this.id = id.trim().toUpperCase(Locale.ROOT);
        this.transporteur = transporteur;
        this.escales = Collections.unmodifiableList(new ArrayList<>(escales));
        this.depart = depart;
        this.arrivee = arrivee;
    }

    public final String getId() { return id; }
    public final Transporteur getTransporteur() { return transporteur; }
    public final List<PointDeService> getEscales() { return escales; }
    public final PointDeService getOrigine() { return escales.get(0); }
    public final PointDeService getDestination() { return escales.get(escales.size() - 1); }
    public final LocalDateTime getDepart() { return depart; }
    public final LocalDateTime getArrivee() { return arrivee; }

    /** Remplace les references lors de la modification d'un lieu ou transporteur. */
    public abstract Voyage avecReferences(Transporteur transporteur, List<PointDeService> escales);
}
