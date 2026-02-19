package su.ioplock.toasts;

import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    private Toast lastToast;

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

        Button btnBottomShort = findViewById(R.id.btnBottomShort);
        Button btnCenterLong = findViewById(R.id.btnCenterLong);
        Button btnTopShort = findViewById(R.id.btnTopShort);
        Button btnOffsetBottomLong = findViewById(R.id.btnOffsetBottomLong);

        btnBottomShort.setOnClickListener(v ->
                showToast("Ура! Toast внизу работает!", Toast.LENGTH_SHORT, Gravity.BOTTOM, 0, 0)
        );

        btnCenterLong.setOnClickListener(v ->
                showToast("Toast по центру экрана (длинный).", Toast.LENGTH_LONG, Gravity.CENTER, 0, 0)
        );

        btnTopShort.setOnClickListener(v ->
                showToast("Toast сверху (короткий).", Toast.LENGTH_SHORT, Gravity.TOP, 0, 0)
        );

        btnOffsetBottomLong.setOnClickListener(v ->
                showToast("Toast снизу с отступом (длинный).", Toast.LENGTH_LONG, Gravity.BOTTOM, 0, 120)
        );
    }

    private void showToast(String text, int duration, int gravity, int xOffset, int yOffset) {
        // Чтобы Toast не наслаивались друг на друга
        if (lastToast != null) {
            lastToast.cancel();
        }

        Toast toast = Toast.makeText(this, text, duration);
        toast.setGravity(gravity, xOffset, yOffset);
        toast.show();

        lastToast = toast;
    }
}
