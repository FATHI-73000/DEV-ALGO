package controller;

// Enumération qui définit tous les états possibles du jeu Tic Tac Toe
// Une enum est une liste de valeurs fixes qu'on peut utiliser pour représenter des états.
public enum GameState {

    // Le jeu vient de démarrer, le plateau est vide
    START,

    // C'est le tour du joueur 1 de jouer
    PLAYER1_TURN,

    // C'est le tour du joueur 2 de jouer
    PLAYER2_TURN,

    // La partie est terminée (victoire ou match nul)
    GAME_OVER
}
