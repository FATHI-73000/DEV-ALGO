package controller;

import model.Game;
import model.Player;
import view.InteractionUtilisateur;
import view.View;
/**
 * Contrôleur générique abstrait pour gérer une partie de jeu avec machine à états.
 */
public abstract class GameController {
    // "public" : accessible partout dans le projet.
    // "abstract" : cette classe ne peut pas être instanciée seule, elle sert de base.
    // "class" : mot-clé pour créer une classe nommée GameController.

    protected Game game;
    // "protected" : accessible dans cette classe et ses sous-classes.
    // Contient la logique du jeu (plateau, règles, etc.).

    protected Player player1, player2;
    // Joueur 1 et Joueur 2.

    protected InteractionUtilisateur interaction;
    // Sert à demander les coups aux joueurs humains.

    protected enum GameState {
        // "enum" : type énuméré, liste de constantes pour représenter les états du jeu.
        START,          // État initial, début du jeu
        PLAYER1_TURN,   // Tour du joueur 1
        PLAYER2_TURN,   // Tour du joueur 2
        GAME_OVER       // Partie terminée
    }

    protected GameState state;
    // Variable qui stocke l'état actuel du jeu.

    public GameController(Game game, Player player1, Player player2,
                          InteractionUtilisateur interaction) {
        // Constructeur de GameController.
        // "public" : accessible depuis l'extérieur.
        // Il initialise les joueurs, le jeu et l'objet interaction.
        this.game = game;
        this.player1 = player1;
        this.player2 = player2;
        this.interaction = interaction;
        this.state = GameState.START;
        // Au départ, le jeu commence à l'état START.
    }

    public void play() {
        // Méthode publique pour lancer la partie.
        while (state != GameState.GAME_OVER) {
            // Boucle tant que la partie n’est pas finie.
            switch (state) {
                // "switch" : exécute un bloc de code selon la valeur de state.
                case START:
                    displayBoard();
                    // Affiche le plateau initial.
                    state = GameState.PLAYER1_TURN;
                    // Passe au tour du joueur 1
                    break;  // Sort du switch

                case PLAYER1_TURN:
                    playTurn(player1);
                    // Fait jouer le joueur 1
                    state = game.isOver() ? GameState.GAME_OVER : GameState.PLAYER2_TURN;
                    // Si le jeu est terminé, passe à GAME_OVER, sinon joueur 2
                    break;

                case PLAYER2_TURN:
                    playTurn(player2);
                    // Fait jouer le joueur 2
                    state = game.isOver() ? GameState.GAME_OVER : GameState.PLAYER1_TURN;
                    break;

                case GAME_OVER:
                    View.afficherFinPartie(determineWinner());
                    // Affiche le résultat final avec le gagnant
                    break;
            }
        }
    }

    private void playTurn(Player currentPlayer) {
        // Méthode privée qui fait jouer un joueur (humain ou IA)
        int[] move;  // Tableaux pour stocker les coordonnées du coup
        int rows = getRows();  // Nombre de lignes du plateau
        int cols = getCols();  // Nombre de colonnes du plateau

        if (currentPlayer instanceof player.HumanPlayer) {
            // Vérifie si le joueur est humain
            move = interaction.demanderCoup(currentPlayer, rows, cols);
            // Demande le coup à l’utilisateur
            ((player.HumanPlayer) currentPlayer).setLastMove(move[0], move[1]);
            // Sauvegarde le dernier coup joué par le joueur humain
        } else {
            move = currentPlayer.getMoveFromPlayer();
            // Sinon, c'est une IA ou autre : récupère le coup automatiquement
        }

        applyMove(currentPlayer, move);
        // Applique le coup sur le plateau
        displayBoard();
        // Affiche le plateau après le coup
    }

    // Méthodes abstraites : doivent être implémentées dans les classes filles
    protected abstract int getRows();
    // Retourne le nombre de lignes du plateau

    protected abstract int getCols();
    // Retourne le nombre de colonnes du plateau

    protected abstract Player getCurrentPlayer();
    // Retourne le joueur courant (utile pour certaines logiques)

    protected abstract void displayBoard();
    // Affiche le plateau à l’écran

    protected abstract String determineWinner();
    // Détermine et retourne le gagnant sous forme de texte

    protected abstract void applyMove(Player player, int[] move);
    // Applique le coup d’un joueur sur le plateau
}