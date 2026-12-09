package reservation.administration;
public abstract class CommandeCatalogue implements Commande {
 protected final Catalogue catalogue; private Catalogue.Etat avant,apres; private boolean executee;
 protected CommandeCatalogue(Catalogue catalogue){this.catalogue=java.util.Objects.requireNonNull(catalogue);}
 protected abstract void appliquer();
 public final void executer(){if(executee)throw new IllegalStateException("Commande deja executee");Catalogue.Etat copie=catalogue.instantane();appliquer();avant=copie;apres=catalogue.instantane();executee=true;}
 public final void annuler(){if(!executee)throw new IllegalStateException("Commande non executee");catalogue.restaurer(apres,avant);executee=false;}
}
