package com.example.cofee_shop;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.PopupMenu;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

import java.util.ArrayList;

public class FoodMenuActivity extends AppCompatActivity {

    RecyclerView foodRecycler;
    ArrayList<Food> foodList;
    FoodAdapter adapter;

    ImageView menuBtn, homeicon, addfood;
    Button confirmBtn;

    DatabaseReference foodRef;

    String customerName;
    String tableNumber;
    int plates;
    ArrayList<String> mainSelectedFoods;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_food_menu);

        foodRecycler = findViewById(R.id.foodRecycler);
        menuBtn = findViewById(R.id.menubtn);
        homeicon = findViewById(R.id.homeicon);
        addfood = findViewById(R.id.addfood);
        confirmBtn = findViewById(R.id.confirmbtn);

        foodRecycler.setLayoutManager(new GridLayoutManager(this, 2));

        foodList = new ArrayList<>();
        adapter = new FoodAdapter(foodList);
        foodRecycler.setAdapter(adapter);

        // RECEIVE DATA FROM MAIN
        customerName = getIntent().getStringExtra("CUSTOMER_NAME");
        tableNumber = getIntent().getStringExtra("TABLE_NUMBER");
        plates = getIntent().getIntExtra("PLATES", 0);
        mainSelectedFoods = getIntent().getStringArrayListExtra("FOODS");

        if (mainSelectedFoods == null) {
            mainSelectedFoods = new ArrayList<>();
        }

        foodRef = FirebaseDatabase.getInstance().getReference("Foods");

        loadFoods();

        setupPopupMenu();
        home();
        addFoodDialog();
        confirmOrder();
    }

    // LOAD FOODS
    private void loadFoods() {
        foodRef.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(DataSnapshot snapshot) {

                foodList.clear();

                for (DataSnapshot ds : snapshot.getChildren()) {
                    Food food = ds.getValue(Food.class);
                    if (food != null) foodList.add(food);
                }

                adapter.notifyDataSetChanged();
            }

            @Override
            public void onCancelled(DatabaseError error) {
                Toast.makeText(FoodMenuActivity.this,
                        error.getMessage(),
                        Toast.LENGTH_SHORT).show();
            }
        });
    }

    // ADD FOOD
    private void addFoodDialog() {

        addfood.setOnClickListener(v -> {

            AlertDialog.Builder builder = new AlertDialog.Builder(this);
            View view = getLayoutInflater().inflate(R.layout.dialog_add_food, null);

            EditText foodInput = view.findViewById(R.id.foodNameInput);
            Button addBtn = view.findViewById(R.id.addFoodBtn);

            builder.setView(view);
            AlertDialog dialog = builder.create();
            dialog.show();

            addBtn.setOnClickListener(v1 -> {

                String foodName = foodInput.getText().toString().trim();

                if (foodName.isEmpty()) {
                    Toast.makeText(this, "Enter food name", Toast.LENGTH_SHORT).show();
                    return;
                }

                String id = foodRef.push().getKey();

                if (id != null) {
                    foodRef.child(id).setValue(new Food(foodName));
                }

                Toast.makeText(this, "Food added", Toast.LENGTH_SHORT).show();
                dialog.dismiss();
            });
        });
    }

    // CONFIRM ORDER (MERGE MAIN + MENU)
    private void confirmOrder() {

        confirmBtn.setOnClickListener(v -> {

            ArrayList<String> menuFoods = adapter.getSelectedFoods();
            ArrayList<String> allFoods = new ArrayList<>();

            if (mainSelectedFoods != null) allFoods.addAll(mainSelectedFoods);
            if (menuFoods != null) allFoods.addAll(menuFoods);

            if (allFoods.isEmpty()) {
                Toast.makeText(this, "Select at least one food", Toast.LENGTH_SHORT).show();
                return;
            }

            Intent intent = new Intent(this, SelectedOrderActivity.class);

            intent.putExtra("CUSTOMER_NAME", customerName);
            intent.putExtra("TABLE_NUMBER", tableNumber);
            intent.putExtra("PLATES", plates);
            intent.putStringArrayListExtra("FOODS", allFoods);

            startActivity(intent);
        });
    }

    // RESET WHEN COMING BACK FROM ORDER
    @Override
    protected void onResume() {
        super.onResume();

        if (adapter != null) {
            adapter.clearSelection();
        }
    }

    // HOME
    private void home() {
        homeicon.setOnClickListener(view -> {
            Intent intent = new Intent(this, MainActivity.class);
            intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intent);
            finish();
        });
    }

    // MENU
    private void setupPopupMenu() {

        menuBtn.setOnClickListener(v -> {

            PopupMenu popupMenu = new PopupMenu(this, menuBtn);
            popupMenu.getMenuInflater().inflate(R.menu.main_menu, popupMenu.getMenu());

            popupMenu.setOnMenuItemClickListener(item -> {

                int id = item.getItemId();

                if (id == R.id.helpMenu) {
                    startActivity(new Intent(this, HelpActivity.class));
                    return true;
                }

                if (id == R.id.ordersMenu) {
                    startActivity(new Intent(this, OrdersActivity.class));
                    return true;
                }

                if (id == R.id.faqMenu) {
                    showFaqDialog();
                    return true;
                }

                return false;
            });

            popupMenu.show();
        });
    }

    private void showFaqDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        View view = getLayoutInflater().inflate(R.layout.dialog_faqs, null);
        builder.setView(view);
        builder.create().show();
    }
}