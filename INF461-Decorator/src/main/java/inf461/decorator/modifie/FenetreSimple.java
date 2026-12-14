package inf461.decorator.modifie;
public final class FenetreSimple implements Fenetre {
    private final String texte;
    public FenetreSimple(String texte) {
        if (texte == null || texte.isBlank()) throw new IllegalArgumentException("Le texte ne peut pas être vide.");
        this.texte = texte;
    }
    @Override public String dessiner() { return "Affichage dans la fenêtre : " + texte; }
    @Override public String decrire() { return "Fenêtre simple"; }
}
