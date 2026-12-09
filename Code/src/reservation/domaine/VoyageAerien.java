package reservation.domaine;
import java.time.LocalDateTime;
import java.util.*;

public final class VoyageAerien extends Voyage {
    public VoyageAerien(String id, CompagnieAerienne t, List<PointDeService> escales,
                         LocalDateTime dep, LocalDateTime arr) {
        super(id, t, escales, dep, arr);
        for (PointDeService lieu : getEscales()) if (!(lieu instanceof Aeroport)) throw new IllegalArgumentException("Escale de famille incompatible");
        if (!getId().matches(t.getCode() + "[0-9]{4}")) throw new IllegalArgumentException("Identifiant de vol invalide");
        if (getOrigine().getId().equals(getDestination().getId())) throw new IllegalArgumentException("Aeroports de depart et arrivee identiques");
    }
    public Voyage avecReferences(Transporteur t, List<PointDeService> escales) {
        if (!(t instanceof CompagnieAerienne)) throw new IllegalArgumentException("Transporteur incompatible");
        return new VoyageAerien(getId(), (CompagnieAerienne)t, escales, getDepart(), getArrivee());
    }
}
