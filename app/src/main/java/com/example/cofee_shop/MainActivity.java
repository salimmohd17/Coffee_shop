package com.example.cofee_shop;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.PopupMenu;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    EditText nameEt, tableEt;
    TextView counterTv;

    Button plusBtn, minusBtn;
    Button moreMenuBtn, confirmBtn;

    ImageView menuBtn;
    ImageView homeicon;

    CheckBox cbChapati, cbMaandazi, cbDoughnuts, cbSambusa, cbSwissRolls, cbEggChop;

    int plateCount = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        initializeViews();
        setupCounter();
        openFullMenu();
        confirmOrder();
        setupPopupMenu();
    }

    private void initializeViews() {

        nameEt = findViewById(R.id.name1);
        tableEt = findViewById(R.id.tableno);

        counterTv = findViewById(R.id.counter);

        plusBtn = findViewById(R.id.plusbtn);
        minusBtn = findViewById(R.id.minusbtn);

        moreMenuBtn = findViewById(R.id.moremenubtn);
        confirmBtn = findViewById(R.id.confirmbtn);

        menuBtn = findViewById(R.id.menubtn);

        cbChapati = findViewById(R.id.cbChapati);
        cbMaandazi = findViewById(R.id.cbMaandazi);
        cbDoughnuts = findViewById(R.id.cbDoughnuts);
        cbSambusa = findViewById(R.id.cbSambusa);
        cbSwissRolls = findViewById(R.id.cbSwissRolls);
        cbEggChop = findViewById(R.id.cbEggChop);
    }

    private void setupCounter() {

        plusBtn.setOnClickListener(v -> {
            plateCount++;
            counterTv.setText(String.valueOf(plateCount));
        });

        minusBtn.setOnClickListener(v -> {
            if (plateCount > 0) {
                plateCount--;
                counterTv.setText(String.valueOf(plateCount));
            }
        });
    }

    // OPEN MENU (NO RESET HERE)
    private void openFullMenu() {

        moreMenuBtn.setOnClickListener(v -> {

            String customerName = nameEt.getText().toString().trim();
            String tableNumber = tableEt.getText().toString().trim();

            if (customerName.isEmpty() || tableNumber.isEmpty()) {
                Toast.makeText(this, "Enter name and table first", Toast.LENGTH_SHORT).show();
                return;
            }

            ArrayList<String> selectedFoods = new ArrayList<>();

            if (cbChapati.isChecked()) selectedFoods.add("Chapati");
            if (cbMaandazi.isChecked()) selectedFoods.add("Maandazi");
            if (cbDoughnuts.isChecked()) selectedFoods.add("Doughnuts");
            if (cbSambusa.isChecked()) selectedFoods.add("Sambusa");
            if (cbSwissRolls.isChecked()) selectedFoods.add("Swiss Rolls");
            if (cbEggChop.isChecked()) selectedFoods.add("Egg Chop");

            Intent intent = new Intent(MainActivity.this, FoodMenuActivity.class);

            intent.putExtra("CUSTOMER_NAME", customerName);
            intent.putExtra("TABLE_NUMBER", tableNumber);
            intent.putExtra("PLATES", plateCount);
            intent.putStringArrayListExtra("FOODS", selectedFoods);

            startActivity(intent);
        });
    }

    // CONFIRM (goes directly to final order page)
    private void confirmOrder() {

        confirmBtn.setOnClickListener(v -> {

            String customerName = nameEt.getText().toString().trim();
            String tableNumber = tableEt.getText().toString().trim();

            if (customerName.isEmpty()) {
                Toast.makeText(this, "Enter customer name", Toast.LENGTH_SHORT).show();
                return;
            }

            if (tableNumber.isEmpty()) {
                Toast.makeText(this, "Enter table number", Toast.LENGTH_SHORT).show();
                return;
            }

            ArrayList<String> selectedFoods = new ArrayList<>();

            if (cbChapati.isChecked()) selectedFoods.add("Chapati");
            if (cbMaandazi.isChecked()) selectedFoods.add("Maandazi");
            if (cbDoughnuts.isChecked()) selectedFoods.add("Doughnuts");
            if (cbSambusa.isChecked()) selectedFoods.add("Sambusa");
            if (cbSwissRolls.isChecked()) selectedFoods.add("Swiss Rolls");
            if (cbEggChop.isChecked()) selectedFoods.add("Egg Chop");

            if (selectedFoods.isEmpty()) {
                Toast.makeText(this, "Select at least one food", Toast.LENGTH_SHORT).show();
                return;
            }

            Intent intent = new Intent(MainActivity.this, SelectedOrderActivity.class);

            intent.putExtra("CUSTOMER_NAME", customerName);
            intent.putExtra("TABLE_NUMBER", tableNumber);
            intent.putExtra("PLATES", plateCount);
            intent.putStringArrayListExtra("FOODS", selectedFoods);

            startActivity(intent);
        });
    }

    // RESET FUNCTION (CALL FROM SelectedOrderActivity via finish result)
    public void resetForm() {

        nameEt.setText("");
        tableEt.setText("");

        plateCount = 0;
        counterTv.setText("0");

        cbChapati.setChecked(false);
        cbMaandazi.setChecked(false);
        cbDoughnuts.setChecked(false);
        cbSambusa.setChecked(false);
        cbSwissRolls.setChecked(false);
        cbEggChop.setChecked(false);
    }

    private void showFaqDialog() {

        android.app.AlertDialog.Builder builder =
                new android.app.AlertDialog.Builder(this);

        View view = getLayoutInflater()
                .inflate(R.layout.dialog_faqs, null);

        builder.setView(view);

        android.app.AlertDialog dialog = builder.create();
        dialog.show();
    }

    private void setupPopupMenu() {

        menuBtn.setOnClickListener(v -> {

            PopupMenu popupMenu =
                    new PopupMenu(MainActivity.this, menuBtn);

            popupMenu.getMenuInflater()
                    .inflate(R.menu.main_menu, popupMenu.getMenu());

            popupMenu.setOnMenuItemClickListener(item -> {

                int id = item.getItemId();

                if (id == R.id.helpMenu) {
                    startActivity(new Intent(MainActivity.this, HelpActivity.class));
                    return true;
                } else if (id == R.id.ordersMenu) {
                    startActivity(new Intent(MainActivity.this, OrdersActivity.class));
                    return true;
                } else if (id == R.id.faqMenu) {
                    showFaqDialog();
                    return true;
                }

                return false;
            });

            popupMenu.show();
        });
    }
}