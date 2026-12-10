
package com.example.p1011;

import android.os.Bundle;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.ImageButton;
import android.widget.TextView;
import android.widget.Toast;
import android.widget.ToggleButton;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    ToggleButton tb;
    TextView tbResult;
    ImageButton imgBtn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_main);

        // Initialize views
        tb = findViewById(R.id.txtTBResult);
        tbResult = findViewById(R.id.result);
        imgBtn = findViewById(R.id.imgBtn);

        // ToggleButton click listener
        tb.setOnCheckedChangeListener(
                new CompoundButton.OnCheckedChangeListener() {
                    @Override
                    public void onCheckedChanged(
                            CompoundButton buttonView,
                            boolean isChecked) {

                        if (isChecked) {
                            tbResult.setText("Result : ON");
                        } else {
                            tbResult.setText("Result : OFF");
                        }
                    }
                }
        );

        // ImageButton click listener
        imgBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Toast.makeText(
                        MainActivity.this,
                        "Image button clicked",
                        Toast.LENGTH_SHORT
                ).show();

            }
        });
    }
}
