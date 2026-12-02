package com.example.mavunolinkdemo.activities;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.mavunolinkdemo.R;
import com.example.mavunolinkdemo.utils.Validation;

public class VisitActivity extends AppCompatActivity {

    private EditText farmIdInput, batchIdInput, cycleWeekInput;
    private EditText visitDateInput, harvestInput;
    private EditText deliveredInput, returnedInput, observationInput;

    private Button saveButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_visit);

        farmIdInput = findViewById(R.id.farmIdInput);
        batchIdInput = findViewById(R.id.batchIdInput);
        cycleWeekInput = findViewById(R.id.cycleWeekInput);
        visitDateInput = findViewById(R.id.visitDateInput);
        harvestInput = findViewById(R.id.harvestInput);
        deliveredInput = findViewById(R.id.deliveredInput);
        returnedInput = findViewById(R.id.returnedInput);
        observationInput = findViewById(R.id.observationInput);

        saveButton = findViewById(R.id.saveButton);

        saveButton.setOnClickListener(v -> validateForm());
    }

    private void validateForm() {

        String farmId = farmIdInput.getText().toString().trim();
        String batchId = batchIdInput.getText().toString().trim();
        String cycleWeek = cycleWeekInput.getText().toString().trim();
        String visitDate = visitDateInput.getText().toString().trim();
        String harvest = harvestInput.getText().toString().trim();
        String delivered = deliveredInput.getText().toString().trim();
        String returned = returnedInput.getText().toString().trim();

        String error = Validation.validateVisit(
                farmId, batchId, cycleWeek, visitDate,
                harvest, delivered, returned
        );

        if (error != null) {
            Toast.makeText(this, error, Toast.LENGTH_LONG).show();
            return;
        }

        Toast.makeText(
                this,
                "Visit details are valid!",
                Toast.LENGTH_SHORT
        ).show();
    }
}