package inf461.decorator.modifie;
public final class DecorateurDiminuerLuminosite extends DecorateurFenetre {
    private final int niveau;
    public DecorateurDiminuerLuminosite(Fenetre fenetre, int niveau) {
        super(fenetre);
        if (niveau <= 0 || niveau > 100) throw new IllegalArgumentException("Le niveau doit être compris entre 1 et 100.");
        this.niveau = niveau;
    }
    @Override public String dessiner() { return super.dessiner() + " | Luminosité diminuée de " + niveau + "%"; }
    @Override public String decrire() { return super.decrire() + " + luminosité -" + niveau + "%"; }
}
