package battleship.modele.player;
import battleship.modele.grid.*;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Random;
import java.util.Set;
/**
 * Classe SmartBot est une version améliorée du bot initial qui tire des coups de manière stratégique en se basant sur l'algorithme de Nick Berry.
 * @param lastShoot les coordonnées du dernier tir.
 * @param huntMode  booléen vérifiant si l'algorithme est en mode chasse.
 * @param alreadyShoot ensemble représentant les coordonnées des cellules déjà tirées.
 * @param potentialTargets ensemble représentant les coordonnées des voisins de la dernière cellule touchée.
 */
public class SmartBot extends Computer {
    private Coordinate lastShoot;
    private boolean huntMode; 
    private Set<Coordinate> alreadyShoot;  // Suivre les tirs déjà effectués
    private List<Coordinate> potentialTargets;

    public SmartBot(String name, Board myBoard, Board enemyBoard) {
        super(name, myBoard, enemyBoard);
        this.lastShoot = null;
        this.huntMode = true;
        this.alreadyShoot = new HashSet<>();
        this.potentialTargets = new ArrayList<>();
    }
    /**
     * Methode coup permettant de récupérer les coordonnées de tire du bot;
     */
    @Override
    public Coordinate coup() {
        Coordinate target;
        if(lastShoot != null){
            Cell t = this.getEnnemyBoard().getCell(lastShoot);
            if(t.getHasShip() != null && t.getIsShoot()){
                updateStrategy(true);
            } else {
                updateStrategy(false);
            }
        }
        
        if (huntMode) {
            target = hunt();  // En mode chasse
        } else {
            target = destroy();  // En mode destruction/acharnement
        }

        // Vérifie que la case n'a pas déjà été visée
        while (alreadyShoot.contains(target)) {
            if (huntMode) {
                target = hunt();  // Chercher une nouvelle case en mode chasse
            } else {
                // Si les cibles potentielles sont épuisées, repasser en mode chasse
                if (potentialTargets.isEmpty()) {
                    huntMode = true;
                    target = hunt();
                } else {
                    target = potentialTargets.remove(0);  // Prendre la première cible ce qui est bien remove supprime en renvoyant la valeur
                }
            }
        }
        
        alreadyShoot.add(target);  // Marquer cette case comme déjà tiré
        lastShoot = target;  // Mettre à jour le dernier tir
        return target;
    }

    /**
     * Méthode hunt permettant de renvoyer une coordonée de tir choisit de manière aléatoire.
     */
    private Coordinate hunt() {
        Random rand = new Random();
        int ligne = rand.nextInt(10) + 1;
        int c = rand.nextInt(10);
        String colonne = String.valueOf((char) ('A' + c));
        return new Coordinate(ligne, colonne);
    }

    /**
     * Méthode destroy permettant de retourner une coordonée de tire choisit en fonction des coordonnées du dernier tir réussit.
     */
    private Coordinate destroy() {
        if (lastShoot != null && !potentialTargets.isEmpty()) {
            return potentialTargets.remove(0);  // Retourner la première cible potentielle
        } else {
            huntMode = true;  // Si aucune cible disponible, revenir en mode chasse
            return hunt();
        }
    }

    /**
     * Méthode addPotentialTargets permettant d'ajouter les voisins du tir réussit.
     * @param hit coorrdonnée du dernier tir réussit.
     */
    private void addPotentialTargets(Coordinate hit) {
        int ligne = hit.getX();
        String colonne = hit.getY();
        int colIndex = colonne.charAt(0) - 'A';

        // Ajoutez les cases adjacents
        if (ligne > 1) {
            potentialTargets.add(new Coordinate(ligne - 1, colonne));
        }
        if (ligne < 10){
            potentialTargets.add(new Coordinate(ligne + 1, colonne));
        }
        if (colIndex > 0){
            potentialTargets.add(new Coordinate(ligne, String.valueOf((char) ('A' + colIndex - 1))));
        }
        if (colIndex < 9){
            potentialTargets.add(new Coordinate(ligne, String.valueOf((char) ('A' + colIndex + 1))));
        }
    }

    /**
     * Méthode updateStrategy permettant de swith de mode : hunt et destroy en fonction du dernier tir.
     *  @param wasHit coorrdonnée du dernier tir.
     */
    public void updateStrategy(boolean wasHit) {
        if (wasHit) {
            huntMode = false;  // Passer en mode destruction si le tir a été un succès
            if (lastShoot != null) {
                addPotentialTargets(lastShoot);  // Ajouter les cibles adjacentes
            }
        } else if (potentialTargets.isEmpty()) {
            huntMode = true;  // Si aucune cible, revenir en mode chasse
        }
    }
}
