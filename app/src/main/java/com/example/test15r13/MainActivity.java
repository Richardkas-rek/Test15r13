package com.example.test15r13;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioGroup;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    EditText etStart, etStep;
    RadioGroup rgBase;
    Button btnStart;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        etStart = findViewById(R.id.etStart);
        etStep = findViewById(R.id.etStep);
        rgBase = findViewById(R.id.rgBase);
        btnStart = findViewById(R.id.btnStart);

        btnStart.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {



                String startText = etStart.getText().toString().trim();
                String stepText = etStep.getText().toString().trim();

                if (startText.isEmpty() || stepText.isEmpty()) {
                    Toast.makeText(MainActivity.this,
                            "Please enter both numbers",
                            Toast.LENGTH_SHORT).show();
                    return;
                }

                int start, step;

                try {
                    start = Integer.parseInt(startText);
                    step = Integer.parseInt(stepText);
                } catch (NumberFormatException e) {
                    Toast.makeText(MainActivity.this,
                            "Invalid number",
                            Toast.LENGTH_SHORT).show();
                    return;
                }

                if (step == 0) {
                    Toast.makeText(MainActivity.this,
                            "Step cannot be zero",
                            Toast.LENGTH_SHORT).show();
                    return;
                }

                long lastNumber = (long) start + 19L * step;

                if (lastNumber > Integer.MAX_VALUE ||
                        lastNumber < Integer.MIN_VALUE) {
                    Toast.makeText(MainActivity.this,
                            "The sequence is too large",
                            Toast.LENGTH_SHORT).show();
                    return;
                }

                int selectedId = rgBase.getCheckedRadioButtonId();
                int base;

                if (selectedId == R.id.rbDecimal) {
                    base = 10;
                } else if (selectedId == R.id.rbBinary) {
                    base = 2;
                } else if (selectedId == R.id.rbHex) {
                    base = 16;
                } else {
                    Toast.makeText(MainActivity.this,
                            "Please select a base",
                            Toast.LENGTH_SHORT).show();
                    return;
                }

                Intent intent = new Intent(MainActivity.this,
                        ResultsActivity.class);

                intent.putExtra("start", start);
                intent.putExtra("step", step);
                intent.putExtra("base", base);

                startActivity(intent);
            }
        });
    }
}
