package reservation.administration;
import reservation.domaine.*; import java.math.BigDecimal;
public final class SupprimerEntite extends CommandeCatalogue { private final String id;
 public SupprimerEntite(Catalogue catalogue,String id){super(catalogue);this.id=id;}
 protected void appliquer(){catalogue.supprimer(id);}
}
