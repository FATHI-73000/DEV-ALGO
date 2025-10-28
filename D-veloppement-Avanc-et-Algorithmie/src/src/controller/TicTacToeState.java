package controller;

public enum TicTacToeState {
    START {
        @Override
        public void accept(GameStateVisitor visitor) { visitor.visitStart(); }
    },
    PLAYER1_TURN {
        @Override
        public void accept(GameStateVisitor visitor) { visitor.visitPlayer1Turn(); }
    },
    PLAYER2_TURN {
        @Override
        public void accept(GameStateVisitor visitor) { visitor.visitPlayer2Turn(); }
    },
    GAME_OVER {
        @Override
        public void accept(GameStateVisitor visitor) { visitor.visitGameOver(); }
    };

    public abstract void accept(GameStateVisitor visitor);
}
