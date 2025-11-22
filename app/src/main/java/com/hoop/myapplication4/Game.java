package com.hoop.myapplication4;

public class Game {

    char[][] state = {{'-', '-', '-'}, {'-', '-', '-'}, {'-', '-', '-'}};
    char turn = 'x';
    public Game(){

    }

    public void move(int x, int y){

        state[x][y] = turn;
        turn = turn == 'x' ? 'o':'x';
    }

    public boolean checkIfAnyoneWon(){

        for (int i = 0; i < 3; i++){
            if (state[i][0] != '-' && state[i][0] == state[i][1] && state[i][2] == state[i][0])
                return true;
            if (state[0][i] != '-' && state[0][i] == state[1][i] && state[2][i] == state[0][i])
                return true;
        }

        if (state[1][1] != '-' && state[0][0] == state[2][2] && state[1][1] == state[2][2])
            return true;
        if (state[1][1] != '-' && state[0][2] == state[2][0] && state[1][1] == state[0][2])
            return true;

        return false;
    }

    public boolean checkIfTie(){
        boolean tie = true;
        for (int i = 0; i < 3; i++){
            for (int j = 0; j < 3; j++){
                if (state[i][j] == '-')
                    tie = false;
            }
        }
        return tie;
    }
}


