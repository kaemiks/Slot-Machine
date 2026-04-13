package com.example.slot_machine;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import java.util.Random;
import java.util.Timer;
import java.util.TimerTask;

public class MainActivity extends AppCompatActivity {

    private TextView slot1, slot2, slot3;
    private TextView creditText, betText, winText;
    private Button spinButton, betButton, resetButton;

    private int credits = 1000;
    private int currentBet = 10;
    private int jackpotAmount = 5000;

    private Random random = new Random();
    private Timer spinTimer;
    private int spinCount = 0;
    private final int MAX_SPIN_CYCLES = 20;

    // Symbole slota jako tekst (emojis)
    private String[] symbols = {"🔔", "🍒", "📊", "7️⃣", "💎"};
    private String[] symbolNames = {"BELL", "CHERRY", "BAR", "SEVEN", "DIAMOND"};

    private String[] currentSymbols = new String[3];
    private boolean isSpinning = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        initializeViews();
        updateUI();
        setupClickListeners();
    }

    private void initializeViews() {
        slot1 = findViewById(R.id.slot1);
        slot2 = findViewById(R.id.slot2);
        slot3 = findViewById(R.id.slot3);

        creditText = findViewById(R.id.creditText);
        betText = findViewById(R.id.betText);
        winText = findViewById(R.id.winText);

        spinButton = findViewById(R.id.spinButton);
        betButton = findViewById(R.id.betButton);
        resetButton = findViewById(R.id.resetButton);

        // Ustaw początkowe symbole
        for (int i = 0; i < 3; i++) {
            currentSymbols[i] = symbols[0];
        }
        updateSlotDisplay();
    }

    private void setupClickListeners() {
        spinButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (!isSpinning && credits >= currentBet) {
                    startSpin();
                } else if (credits < currentBet) {
                    Toast.makeText(MainActivity.this, "Nie masz wystarczających środków!", Toast.LENGTH_SHORT).show();
                }
            }
        });

        betButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (!isSpinning) {
                    changeBet();
                }
            }
        });

        resetButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (!isSpinning) {
                    resetGame();
                }
            }
        });
    }

    private void startSpin() {
        if (isSpinning) return;

        isSpinning = true;
        credits -= currentBet;
        winText.setText("🎰 Spinning... 🎰");
        spinButton.setEnabled(false);

        spinCount = 0;
        spinTimer = new Timer();
        spinTimer.scheduleAtFixedRate(new TimerTask() {
            @Override
            public void run() {
                runOnUiThread(new Runnable() {
                    @Override
                    public void run() {
                        animateSpin();
                    }
                });
            }
        }, 0, 100);
    }

    private void animateSpin() {
        // Losuj nowe symbole podczas animacji
        for (int i = 0; i < 3; i++) {
            currentSymbols[i] = symbols[random.nextInt(symbols.length)];
        }
        updateSlotDisplay();

        spinCount++;
        if (spinCount >= MAX_SPIN_CYCLES) {
            stopSpin();
        }
    }

    private void stopSpin() {
        if (spinTimer != null) {
            spinTimer.cancel();
        }

        // Losuj finalne symbole
        for (int i = 0; i < 3; i++) {
            currentSymbols[i] = symbols[random.nextInt(symbols.length)];
        }
        updateSlotDisplay();

        // Sprawdź wygraną
        int winAmount = calculateWin();
        credits += winAmount;

        // Sprawdź jackpot
        if (isJackpot()) {
            credits += jackpotAmount;
            winText.setText("🎉 JACKPOT BELLS! 🎉\nWygrałeś " + (winAmount + jackpotAmount) + " monet!");
            Toast.makeText(this, "🔔🔔🔔 JACKPOT! 🔔🔔🔔", Toast.LENGTH_LONG).show();
        } else if (winAmount > 0) {
            winText.setText("💰 Wygrałeś " + winAmount + " monet! 💰");
        } else {
            winText.setText("😔 Spróbuj ponownie! 😔");
        }

        isSpinning = false;
        spinButton.setEnabled(true);
        updateUI();
    }

    private int calculateWin() {
        // Sprawdź czy wszystkie symbole są takie same
        if (currentSymbols[0].equals(currentSymbols[1]) &&
                currentSymbols[1].equals(currentSymbols[2])) {

            // Różne wypłaty dla różnych symboli
            String symbol = currentSymbols[0];
            if (symbol.equals("🔔")) {
                return currentBet * 10; // Dzwonki - najwyższa wypłata
            } else if (symbol.equals("💎")) {
                return currentBet * 8;  // Diamenty
            } else if (symbol.equals("7️⃣")) {
                return currentBet * 6;  // Siódemki
            } else if (symbol.equals("📊")) {
                return currentBet * 4;  // Paski
            } else if (symbol.equals("🍒")) {
                return currentBet * 2;  // Wiśnie
            }
        }

        // Sprawdź czy są dwa takie same symbole
        if (currentSymbols[0].equals(currentSymbols[1]) ||
                currentSymbols[1].equals(currentSymbols[2]) ||
                currentSymbols[0].equals(currentSymbols[2])) {
            return currentBet / 2;
        }

        return 0;
    }

    private boolean isJackpot() {
        // Jackpot gdy wszystkie symbole to dzwonki
        return currentSymbols[0].equals("🔔") &&
                currentSymbols[1].equals("🔔") &&
                currentSymbols[2].equals("🔔");
    }

    private void changeBet() {
        if (currentBet == 10) {
            currentBet = 25;
        } else if (currentBet == 25) {
            currentBet = 50;
        } else if (currentBet == 50) {
            currentBet = 100;
        } else {
            currentBet = 10;
        }
        updateUI();
    }

    private void resetGame() {
        credits = 1000;
        currentBet = 10;
        winText.setText("🍀 Powodzenia! 🍀");
        updateUI();
        Toast.makeText(this, "Gra została zresetowana!", Toast.LENGTH_SHORT).show();
    }

    private void updateSlotDisplay() {
        slot1.setText(currentSymbols[0]);
        slot2.setText(currentSymbols[1]);
        slot3.setText(currentSymbols[2]);
    }

    private void updateUI() {
        creditText.setText("💰 Środki: " + credits);
        betText.setText("🎲 Zakład: " + currentBet);

        // Wyłącz przycisk spin jeśli nie ma środków
        spinButton.setEnabled(credits >= currentBet && !isSpinning);
    }
}