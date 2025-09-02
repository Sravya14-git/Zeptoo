package com.example.zeptoo;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatButton;

public class AddressDialog extends AppCompatActivity {

    private EditText etHouse, etBuilding, etLandmark, etLabel;
    private AppCompatButton btnHome, btnWork, btnOther, btnchange;
    private String selectedLabel = "label";
    private int editPosition = -1;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.dialogadd_address);

        etHouse = findViewById(R.id.etHouseFloor);
        etBuilding = findViewById(R.id.etBuilding);
        etLandmark = findViewById(R.id.etLandmark);
        etLabel = findViewById(R.id.etLabel);

        btnHome = findViewById(R.id.btnHome);
        btnWork = findViewById(R.id.btnWork);
        btnOther = findViewById(R.id.btnOther);
        btnchange = findViewById(R.id.btnchangeadd);

        selectedLabel("Home", btnHome);
        btnHome.setOnClickListener(v -> selectedLabel = "Home");
        btnWork.setOnClickListener(v -> selectedLabel = "Work");
        btnOther.setOnClickListener(v -> selectedLabel = "Other");

        Intent intent = getIntent();
        if (intent.hasExtra("position")) {
            editPosition = intent.getIntExtra("position", -1);
            etHouse.setText(intent.getStringExtra("house"));
            etBuilding.setText(intent.getStringExtra("building"));
            etLandmark.setText(intent.getStringExtra("landmark"));
            etLabel.setText(intent.getStringExtra("label"));

            selectedLabel = intent.getStringExtra("label");
            btnchange.setText("Save Changes");
        }

        btnchange.setOnClickListener(v -> saveAddress());
    }

    private void selectedLabel(String label, AppCompatButton btnHome) {
        btnHome.setBackgroundColor(Color.GRAY);
        btnWork.setBackgroundColor(Color.WHITE);
        btnOther.setBackgroundColor(Color.WHITE);

        btnHome.setBackgroundColor(Color.parseColor("#E91E63"));

        selectedLabel = label;
        etLabel.setText(label);
    }

    private void saveAddress() {
        String house = etHouse.getText().toString().trim();
        String building = etBuilding.getText().toString().trim();
        String landmark = etLandmark.getText().toString().trim();
        String customLabel = etLabel.getText().toString().trim();

        String finalLabel = !customLabel.isEmpty() ? customLabel : selectedLabel;
        String details = house + (building.isEmpty() ? "" : ", " + building) +
                (landmark.isEmpty() ? "" : ", " + landmark);

        Intent result = new Intent();
        result.putExtra("label", finalLabel);
        result.putExtra("details", details);
        result.putExtra("house", house);
        result.putExtra("building", building);
        result.putExtra("landmark", landmark);
        result.putExtra("position", editPosition);

        setResult(RESULT_OK, result);

        if (editPosition == -1) {
            Toast.makeText(this, "Address Saved", Toast.LENGTH_SHORT).show();
        } else {
            Toast.makeText(this, "Address Changed", Toast.LENGTH_SHORT).show();
        }
        finish();
    }
}
