package com.hoop.myapplication4;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;

import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;


public class MainActivity extends AppCompatActivity {
    Game game = new Game();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
    }

    public void btnClick(View view){
        Button button = (Button) view;
        button.setText(String.format("%s", game.turn));
        button.setTextColor((game.turn == 'x') ? getResources().getColor(R.color.red):getResources().getColor(R.color.blue));
        String idOfButton = getResources().getResourceEntryName(button.getId());
        int x = (int)idOfButton.charAt(6) - 48;
        int y = (int)idOfButton.charAt(7) - 48;
        game.move(x, y);
        if (game.checkIfAnyoneWon())
            gameOver(true);
        else if (game.checkIfTie())
            gameOver(false);

        button.setEnabled(false);

    }

    private void gameOver(boolean isAnyoneWon){
        String title, message;
        if (isAnyoneWon){
            char winner = game.turn == 'x' ? 'o':'x';
            title = winner + " won!";
            message = "The winner is " + winner + ". Do you want to play again?";
        }
        else {
            title = "Game is tie.";
            message = "Do you want to play again?";
        }

        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle(title);
        builder.setMessage(message);
        builder.setPositiveButton("Yes", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                resetButtonClick(findViewById(R.id.resetButton));
            }
        });
        builder.setNegativeButton("No", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                ConstraintLayout boardLayout = findViewById(R.id.boardLayout);

                for (int i = 0; i < boardLayout.getChildCount(); i++) {

                    View widget = boardLayout.getChildAt(i);
                    if (widget instanceof Button) {
                        ((Button) widget).setEnabled(false);
                    }
                }
            }
        });
        builder.show();


    }

    public void resetButtonClick(View view){

        ConstraintLayout boardLayout = findViewById(R.id.boardLayout);

        for (int i = 0; i < boardLayout.getChildCount(); i++) {

            View widget = boardLayout.getChildAt(i);
            if (widget instanceof Button) {
                ((Button) widget).setText("");
                widget.setEnabled(true);
            }
        }
        game = new Game();
    }
}