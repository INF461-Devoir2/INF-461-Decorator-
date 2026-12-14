package inf461.decorator.modifie;
import java.util.Objects;
public abstract class DecorateurFenetre implements Fenetre {
    protected final Fenetre fenetre;
    protected DecorateurFenetre(Fenetre fenetre) { this.fenetre = Objects.requireNonNull(fenetre); }
    @Override public String dessiner() { return fenetre.dessiner(); }
    @Override public String decrire() { return fenetre.decrire(); }
}
