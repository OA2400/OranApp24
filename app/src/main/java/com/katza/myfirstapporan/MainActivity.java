package com.katza.myfirstapporan;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    private static final String TAG = "OranMainActivity";
    Button btnPlus, btnMinus, btnCheck, btnNewGame, btnPlus10, btnMinus10;
    TextView tvNumber, tvMessage, tvCounter;

    ImageView imgTrohphy;

    // Game variables
    int counter, randomNumber;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        initViews();

        initListeners();

        newGame();
    }

    private void newGame() {
        counter = 0;
        randomNumber = (int)(Math.random()*100)+1; //1-100
        tvNumber.setText(50+"");

        tvCounter.setText("מספר ניסיונות: " + counter);
        tvMessage.setText("האם תצליח לנחש?");
        tvMessage.setTextColor(Color.parseColor("#3730A3"));
        imgTrohphy.setVisibility(View.GONE);

        Log.d(TAG,randomNumber+"");

        btnPlus.setEnabled(true);
        btnMinus.setEnabled(true);
        btnCheck.setEnabled(true);
        btnPlus10.setEnabled(true);
        btnMinus10.setEnabled(true);
    }

    private void initViews() {
        btnPlus = findViewById(R.id.btnPlus);
        btnMinus = findViewById(R.id.btnMinus);
        btnCheck = findViewById(R.id.btnCheck);
        btnNewGame = findViewById(R.id.btnNewGame);
        btnPlus10 = findViewById(R.id.btnPlus10);
        btnMinus10 = findViewById(R.id.btnMinus10);
        imgTrohphy = findViewById(R.id.imgTrohphy);

        tvNumber = findViewById(R.id.tvNumber);
        tvMessage = findViewById(R.id.tvMessage);
        tvCounter = findViewById(R.id.tvCounter);
    }

    private void initListeners() {
        btnPlus.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String currentNumber = tvNumber.getText().toString();
                int currentIntNumber = Integer.parseInt(currentNumber);
                // לא לעלות מעל 100
                if (currentIntNumber < 100) {
                    currentIntNumber++;
                    tvNumber.setText(String.format("%d", currentIntNumber));
                }
            }
        });
        btnMinus.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String currentNumber = tvNumber.getText().toString();
                int currentIntNumber = Integer.parseInt(currentNumber);
                // לא לרדת מתחת ל 1
                if (currentIntNumber > 1) {
                    currentIntNumber--;
                    tvNumber.setText(String.format("%d", currentIntNumber));
                }
            }
        });
        btnPlus10.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String currentNumber = tvNumber.getText().toString();
                int currentIntNumber = Integer.parseInt(currentNumber);
                // לא לעלות מעל 100
                if (currentIntNumber < 91) {
                    currentIntNumber = currentIntNumber + 10;
                    tvNumber.setText(String.format("%d", currentIntNumber));
                }
            }
        });
        btnMinus10.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String currentNumber = tvNumber.getText().toString();
                int currentIntNumber = Integer.parseInt(currentNumber);
                // לא לרדת מתחת ל 1
                if (currentIntNumber > 10) {
                    currentIntNumber = currentIntNumber - 10;
                    tvNumber.setText(String.format("%d", currentIntNumber));
                }
            }
        });
        btnCheck.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                counter++;
                tvCounter.setText("מספר ניסיונות: " + counter);
                String currentNumber = tvNumber.getText().toString();
                int currentIntNumber = Integer.parseInt(currentNumber);
                if (currentIntNumber == randomNumber){
                    tvMessage.setText("כל הכבוד! הצלחת!");
                    tvMessage.setTextColor(Color.parseColor("#16A34A"));
                    btnPlus.setEnabled(false);
                    btnMinus.setEnabled(false);
                    btnCheck.setEnabled(false);
                    btnPlus10.setEnabled(false);
                    btnMinus10.setEnabled(false);
                    imgTrohphy.setVisibility(View.VISIBLE);
                }
                else if (counter >= 10) {
                    tvMessage.setText("הפסדת! ניצלת את כל הניסיונות, המספר הוא " + randomNumber);
                    tvMessage.setTextColor(Color.parseColor("#DC2626"));
                    btnPlus.setEnabled(false);
                    btnMinus.setEnabled(false);
                    btnCheck.setEnabled(false);
                    btnPlus10.setEnabled(false);
                    btnMinus10.setEnabled(false);
                }
                else if (currentIntNumber > randomNumber) {
                    int diff = Math.abs(currentIntNumber - randomNumber);
                    String temp;
                    if(diff <= 5)
                        temp =("רותח" + "🔥");
                    else if (diff <= 10)
                        temp =("חם" + "☀️");
                    else if (diff <= 20)
                        temp =("קר" + "💧");
                    else
                        temp =("קפוא" +"❄️");
                    tvMessage.setText("המספר גדול מדי!" + temp);
                    tvMessage.setTextColor(Color.parseColor("#DC2626"));
                }
                else if (currentIntNumber < randomNumber) {
                    int diff = Math.abs(randomNumber - currentIntNumber);
                    String temp;
                    if(diff <= 5)
                        temp =("רותח" + "🔥");
                    else if (diff <= 10)
                        temp =("חם" + "☀️");
                    else if (diff <= 20)
                        temp =("קר" + "💧");
                    else
                        temp =("קפוא" +"❄️");
                    tvMessage.setText("המספר קטן מדי!" + temp);
                    tvMessage.setTextColor(Color.parseColor("#DC2626"));
                }
            }
        });
        btnNewGame.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                newGame();
            }
        });

    }
}
