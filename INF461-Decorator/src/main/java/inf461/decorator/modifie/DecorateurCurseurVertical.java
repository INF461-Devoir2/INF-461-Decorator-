package inf461.decorator.modifie;
public final class DecorateurCurseurVertical extends DecorateurFenetre {
    public DecorateurCurseurVertical(Fenetre fenetre) { super(fenetre); }
    @Override public String dessiner() { return super.dessiner() + " | Défilement vertical activé"; }
    @Override public String decrire() { return super.decrire() + " + curseur vertical"; }
}
