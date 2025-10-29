package controller;

import model.TicTacToe;
import model.Player;
import view.InteractionUtilisateur;
import view.View;

// Contrôleur du jeu Tic Tac Toe : gère les tours, les coups et la fin de partie
public class TicTacToeController {

    private TicTacToe game;             // Contient la grille et la logique du jeu
    private Player player1;             // Joueur 1
    private Player player2;             // Joueur 2
    private InteractionUtilisateur interaction; // Sert à interagir avec l’utilisateur

    private Player lastPlayer;          // Mémorise le dernier joueur qui a joué
    private int[] lastMove;             // Mémorise les coordonnées du dernier coup

    // État actuel du jeu, commence à START
    // 'state' permet de savoir à quel moment on est dans le déroulement de la partie
    // Exemple :
    // - START : début du jeu
    // - PLAYER1_TURN : c’est le tour du joueur 1
    // - PLAYER2_TURN : c’est le tour du joueur 2
    // - GAME_OVER : la partie est terminée
    private GameState state = GameState.START;

    // Différents états possibles du jeu
    private enum GameState {
        START,          // Début du jeu
        PLAYER1_TURN,   // Tour du joueur 1
        PLAYER2_TURN,   // Tour du joueur 2
        GAME_OVER       // Fin de la partie
    }

    // Constructeur : initialise le jeu avec les joueurs et l’interaction utilisateur
    public TicTacToeController(TicTacToe game, Player player1, Player player2, InteractionUtilisateur interaction) {
        this.game = game;
        this.player1 = player1;
        this.player2 = player2;
        this.interaction = interaction;
    }

    // Retourne le joueur dont c’est le tour en fonction de l’état actuel
    private Player getCurrentPlayer() {
        if (state == GameState.PLAYER1_TURN) return player1;
        else if (state == GameState.PLAYER2_TURN) return player2;
        else return null; // START ou GAME_OVER : aucun joueur ne joue
    }

    // Affiche le plateau actuel du jeu
    private void displayBoard() {
        game.display(); // Appelle la méthode display() de TicTacToe
    }

    // Fait jouer un tour au joueur donné
    private void playTurn(Player current) {
        // 1️⃣ Demande au joueur son coup (ligne et colonne)
        int[] move = game.getMoveFromPlayer(current);

        // 2️⃣ Applique le coup sur la grille
        game.setOwner(move[0], move[1], current);

        // 3️⃣ Mémorise le joueur et son coup pour vérifier l’état après
        lastPlayer = current;
        lastMove = move;

        // 4️⃣ Affiche la grille mise à jour
        displayBoard();
    }

    // ==================== BOUCLE PRINCIPALE DU JEU ====================
    public void play() {
        View.afficherMessage("=== Début du jeu Tic Tac Toe ===");

        // Tant que la partie n’est pas terminée
        while (state != GameState.GAME_OVER) {

            if (state == GameState.START) {
                // Début du jeu : on affiche la grille vide et on passe au joueur 1
                displayBoard();
                state = GameState.PLAYER1_TURN;
            }
            else if (state == GameState.PLAYER1_TURN) {
                // Tour du joueur 1
                playTurn(player1);

                // Vérifie si la partie est terminée après ce coup
                if (game.isOver(lastMove[0], lastMove[1], player1)) {
                    state = GameState.GAME_OVER; // Fin de la partie
                } else {
                    state = GameState.PLAYER2_TURN; // Sinon, tour du joueur 2
                }
            }
            else if (state == GameState.PLAYER2_TURN) {
                // Tour du joueur 2
                playTurn(player2);

                // Vérifie si la partie est terminée après ce coup
                if (game.isOver(lastMove[0], lastMove[1], player2)) {
                    state = GameState.GAME_OVER; // Fin de la partie
                } else {
                    state = GameState.PLAYER1_TURN; // Sinon, retour au joueur 1
                }
            }
            else if (state == GameState.GAME_OVER) {
                // La partie est terminée : afficher le résultat
                if (lastPlayer != null && game.isOver(lastMove[0], lastMove[1], lastPlayer)) {
                    // Le dernier joueur a gagné
                    View.afficherMessage("Fin du jeu ! Le joueur " + lastPlayer.getRepresentation() + " a gagné !");
                } else {
                    // Match nul
                    View.afficherMessage("Fin du jeu ! Match nul !");
                }
                return; // Quitte la méthode, la partie est terminée
            }
        }
    }
}
