package reservation.administration;
import java.util.*;
public final class HistoriqueCommandes {
 private final Deque<Commande> historique=new ArrayDeque<>();
 public void executer(Commande commande){Objects.requireNonNull(commande);if(historique.contains(commande))throw new IllegalStateException("Commande deja dans historique");commande.executer();historique.push(commande);}
 public void annulerDerniere(){if(historique.isEmpty())throw new IllegalStateException("Historique vide");historique.peek().annuler();historique.pop();}
 public int taille(){return historique.size();}
}
