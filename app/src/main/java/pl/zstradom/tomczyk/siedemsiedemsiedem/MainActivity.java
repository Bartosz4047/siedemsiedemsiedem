package pl.zstradom.tomczyk.siedemsiedemsiedem;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    TextView licznik, komunikat, trafienia;
    Button start, stop;

    Handler handler = new Handler(Looper.getMainLooper());

    int cyfra = 0;
    int wynik = 0;
    int czas = 500;

    boolean dziala = false;

    Runnable zmianaCyfry = new Runnable() {
        @Override
        public void run() {

            if (!dziala) {
                return;
            }

            cyfra = (cyfra + 1) % 10;

            licznik.setText(String.valueOf(cyfra));

            handler.postDelayed(this, czas);
        }
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        licznik = findViewById(R.id.licznik);
        komunikat = findViewById(R.id.komunikat);
        trafienia = findViewById(R.id.trafienia);

        start = findViewById(R.id.start);
        stop = findViewById(R.id.stop);

        stop.setEnabled(false);

        start.setOnClickListener(v -> {

            handler.removeCallbacks(zmianaCyfry);

            cyfra = 0;
            licznik.setText("0");

            komunikat.setText("");

            dziala = true;

            start.setEnabled(false);
            stop.setEnabled(true);

            handler.postDelayed(zmianaCyfry, czas);
        });

        stop.setOnClickListener(v -> {

            dziala = false;

            handler.removeCallbacks(zmianaCyfry);

            start.setEnabled(true);
            stop.setEnabled(false);

            if (cyfra == 7) {

                wynik++;

                komunikat.setText("Trafienie!");
                komunikat.setTextColor(0xFF008000);

                czas = Math.max(200, czas - 50);

            } else {

                komunikat.setText("Pudło! Zatrzymano na " + cyfra);
                komunikat.setTextColor(0xFFFF0000);
            }

            trafienia.setText("Trafienia: " + wynik);
        });
    }

    @Override
    protected void onDestroy() {
        dziala = false;
        handler.removeCallbacks(zmianaCyfry);
        super.onDestroy();
    }
}
