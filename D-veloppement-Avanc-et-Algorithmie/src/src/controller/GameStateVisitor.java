package controller;

/**
 * Interface pour le pattern Visitor appliqué aux états du jeu.
 */
public interface GameStateVisitor {

    void visitStart();          // Logique à exécuter quand l'état est START
    void visitPlayer1Turn();    // Logique pour le tour du joueur 1
    void visitPlayer2Turn();    // Logique pour le tour du joueur 2
    void visitGameOver();       // Logique pour la fin de la partie
}
