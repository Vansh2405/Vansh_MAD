
package com.example.lab14;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.activity.EdgeToEdge;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    CheckBox cboxCricket, cboxFootball, cboxTennis;
    TextView txtHobbyResult;

    RadioButton rbtnMale, rbtnFemale, rbtnOther;
    TextView txtGenderResult;

    RadioGroup rg;
    TextView resultrg;

    Button btnCbtnRes, btnRbtnRes, btnRGRe;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        cboxCricket = findViewById(R.id.cboxCricket);
        cboxFootball = findViewById(R.id.cboxFootball);
        cboxTennis = findViewById(R.id.cboxTennis);
        txtHobbyResult = findViewById(R.id.txtHobbyResult);

        rbtnMale = findViewById(R.id.rbtnMale);
        rbtnFemale = findViewById(R.id.rbtnFemale);
        rbtnOther = findViewById(R.id.rbtnOther);
        txtGenderResult = findViewById(R.id.txtGenderResult);

        btnCbtnRes = findViewById(R.id.btnCbtnRes);
        btnRbtnRes = findViewById(R.id.btnRbtnRes);

        rg = findViewById(R.id.rgroupbtn);
        resultrg = findViewById(R.id.rgRes);
        btnRGRe = findViewById(R.id.rgbtnRes);

        btnCbtnRes.setOnClickListener(v -> {

            StringBuilder result = new StringBuilder("Selected Hobby: ");

            if (cboxCricket.isChecked()) {
                result.append("Cricket ");
            }

            if (cboxFootball.isChecked()) {
                result.append("Football ");
            }

            if (cboxTennis.isChecked()) {
                result.append("Tennis ");
            }

            if (!cboxCricket.isChecked()
                    && !cboxFootball.isChecked()
                    && !cboxTennis.isChecked()) {
                result.append("No Hobby Selected");
            }

            txtHobbyResult.setText(result.toString());
        });

        btnRbtnRes.setOnClickListener(v -> {
            String gender = "";

            if (rbtnMale.isChecked()) {
                gender = "Male";
            } else if (rbtnFemale.isChecked()) {
                gender = "Female";
            } else if (rbtnOther.isChecked()) {
                gender = "Other";
            }

            if (gender.isEmpty()) {
                txtGenderResult.setText("Please Select Gender");
            } else {
                txtGenderResult.setText("Selected Gender: " + gender);
            }
        });

        btnRGRe.setOnClickListener(v -> {

            int selectedRG = rg.getCheckedRadioButtonId();

            if (selectedRG == -1) {
                resultrg.setText("Select Radio Button");
            } else {
                RadioButton selected = findViewById(selectedRG);
                resultrg.setText("Selected Gender: " + selected.getText().toString());
            }
        });

        ViewCompat.setOnApplyWindowInsetsListener(
                findViewById(R.id.main), (v, insets) ->
                {Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
                    v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
                    return insets;
                });
    }
}
