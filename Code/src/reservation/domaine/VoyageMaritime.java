package reservation.domaine;
import java.time.LocalDateTime;
import java.util.*;

public final class VoyageMaritime extends Voyage {
    public VoyageMaritime(String id, CompagnieCroisiere t, List<PointDeService> escales,
                         LocalDateTime dep, LocalDateTime arr) {
        super(id, t, escales, dep, arr);
        for (PointDeService lieu : getEscales()) if (!(lieu instanceof Port)) throw new IllegalArgumentException("Escale de famille incompatible");
        if (!getOrigine().getId().equals(getDestination().getId())) throw new IllegalArgumentException("La croisiere doit revenir au port de depart");
        Set<String> ports = new HashSet<>();
        for (PointDeService lieu : getEscales()) ports.add(lieu.getId());
        if (ports.size() < 3) throw new IllegalArgumentException("Trois ports distincts requis");
        if (arr.isAfter(dep.plusDays(14))) throw new IllegalArgumentException("Croisiere de plus de 14 jours");
    }
    public Voyage avecReferences(Transporteur t, List<PointDeService> escales) {
        if (!(t instanceof CompagnieCroisiere)) throw new IllegalArgumentException("Transporteur incompatible");
        return new VoyageMaritime(getId(), (CompagnieCroisiere)t, escales, getDepart(), getArrivee());
    }
}
