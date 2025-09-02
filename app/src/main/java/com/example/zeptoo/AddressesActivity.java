package com.example.zeptoo;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.zeptoo.Adapter.SavedadrAdapter;
import com.example.zeptoo.ModelClass.SavedaddrModel;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;

public class AddressesActivity extends AppCompatActivity {

    private RecyclerView rvAddresses;
    private LinearLayout layoutAddNew;
    private SavedadrAdapter adapter;
    private List<SavedaddrModel> addressList = new ArrayList<>();
    private TextView savedAddressesTitle;
    private static final int REQUEST_ADD_ADDRESS = 100;

    private SharedPreferences prefs;
    private Gson gson = new Gson();

    ImageView addressback;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_addresses);

        rvAddresses = findViewById(R.id.rvAddresses);
        layoutAddNew = findViewById(R.id.layoutadd1);
        savedAddressesTitle = findViewById(R.id.textsettingadd);
        addressback = findViewById(R.id.addimageback);

        addressback.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(AddressesActivity.this,SettingActivity.class);
                intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                startActivity(intent);
            }
        });

        prefs = getSharedPreferences("AddressPrefs", MODE_PRIVATE);

        loadAddresses();

        adapter = new SavedadrAdapter(addressList, (position, view) -> showBottomSheet(position));
        rvAddresses.setLayoutManager(new LinearLayoutManager(this));
        rvAddresses.setAdapter(adapter);

        layoutAddNew.setOnClickListener(v -> {
            Intent intent = new Intent(this, AddressDialog.class);
            startActivityForResult(intent, REQUEST_ADD_ADDRESS);
        });

        updateVisibility();
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == REQUEST_ADD_ADDRESS && resultCode == RESULT_OK && data != null) {
            String label = data.getStringExtra("label");
            String details = data.getStringExtra("details");
            String house = data.getStringExtra("house");
            String building = data.getStringExtra("building");
            String landmark = data.getStringExtra("landmark");
            int position = data.getIntExtra("position", -1);

            if (position == -1) {
                // ADD NEW
                SavedaddrModel model = new SavedaddrModel(label, details, house, building, landmark);
                addressList.add(model);
                adapter.notifyItemInserted(addressList.size() - 1);
                rvAddresses.scrollToPosition(addressList.size() - 1);
            } else {
                SavedaddrModel updated = new SavedaddrModel(label, details, house, building, landmark);
                addressList.set(position, updated);
                adapter.notifyItemChanged(position);
            }

            saveAddresses();
            updateVisibility();
        }
    }

    private void showBottomSheet(int position) {
        BottomSheetDialog bottomSheetDialog = new BottomSheetDialog(this);
        View sheetView = getLayoutInflater().inflate(R.layout.bottom_sheet_address, null);
        bottomSheetDialog.setContentView(sheetView);

        sheetView.findViewById(R.id.linearEdit).setOnClickListener(v -> {
            Intent intent = new Intent(this, AddressDialog.class);
            SavedaddrModel model = addressList.get(position);

            intent.putExtra("label", model.getLabel());
            intent.putExtra("details", model.getDetails());
            intent.putExtra("house", model.getHouse());
            intent.putExtra("building", model.getBuilding());
            intent.putExtra("landmark", model.getLandmark());
            intent.putExtra("position", position);

            startActivityForResult(intent, REQUEST_ADD_ADDRESS);
            bottomSheetDialog.dismiss();
        });

        sheetView.findViewById(R.id.linearDelete).setOnClickListener(v -> {
            addressList.remove(position);
            adapter.notifyItemRemoved(position);

            saveAddresses();
            updateVisibility();
            bottomSheetDialog.dismiss();
        });

        bottomSheetDialog.show();
    }

    private void updateVisibility() {
        if (addressList.isEmpty()) {
            rvAddresses.setVisibility(View.GONE);
            savedAddressesTitle.setVisibility(View.GONE);
        } else {
            rvAddresses.setVisibility(View.VISIBLE);
            savedAddressesTitle.setVisibility(View.VISIBLE);
        }
    }

    private void saveAddresses() {
        String json = gson.toJson(addressList);
        prefs.edit().putString("addresses", json).apply();
    }

    private void loadAddresses() {
        String json = prefs.getString("addresses", null);
        if (json != null) {
            Type type = new TypeToken<ArrayList<SavedaddrModel>>() {}.getType();
            addressList = gson.fromJson(json, type);
        }
    }
}
