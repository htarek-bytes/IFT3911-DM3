package reservation.domaine;
import java.time.LocalDateTime;
import java.util.*;

public final class VoyageFerroviaire extends Voyage {
    public VoyageFerroviaire(String id, LigneTrain t, List<PointDeService> escales,
                         LocalDateTime dep, LocalDateTime arr) {
        super(id, t, escales, dep, arr);
        for (PointDeService lieu : getEscales()) if (!(lieu instanceof Gare)) throw new IllegalArgumentException("Escale de famille incompatible");
        Set<String> gares = new HashSet<>();
        for (PointDeService lieu : getEscales()) if (!gares.add(lieu.getId())) throw new IllegalArgumentException("Gare repetee");
    }
    public Voyage avecReferences(Transporteur t, List<PointDeService> escales) {
        if (!(t instanceof LigneTrain)) throw new IllegalArgumentException("Transporteur incompatible");
        return new VoyageFerroviaire(getId(), (LigneTrain)t, escales, getDepart(), getArrivee());
    }
}
