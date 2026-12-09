package reservation.administration;
import reservation.domaine.*; import java.math.BigDecimal;
public final class CreerEntite extends CommandeCatalogue { private final Entite entite;
 public CreerEntite(Catalogue catalogue,Entite entite){super(catalogue);this.entite=entite;}
 protected void appliquer(){catalogue.creer(entite);}
}
