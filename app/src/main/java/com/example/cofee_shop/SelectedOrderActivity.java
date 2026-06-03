package com.example.cofee_shop;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

import java.util.ArrayList;

public class SelectedOrderActivity extends AppCompatActivity {

    TextView customerNameTv, tableNoTv, platesTv, foodsTv;
    Button placeOrderBtn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_selected_foods);

        customerNameTv = findViewById(R.id.customerNameTv);
        tableNoTv = findViewById(R.id.tableNoTv);
        platesTv = findViewById(R.id.platesTv);
        foodsTv = findViewById(R.id.foodsTv);
        placeOrderBtn = findViewById(R.id.placeOrderBtn);

        displayOrder();
        placeOrder();
    }

    private void displayOrder() {

        String customerName = getIntent().getStringExtra("CUSTOMER_NAME");
        String tableNumber = getIntent().getStringExtra("TABLE_NUMBER");
        int plates = getIntent().getIntExtra("PLATES", 0);
        ArrayList<String> foods = getIntent().getStringArrayListExtra("FOODS");

        customerNameTv.setText("Customer: " + (customerName != null ? customerName : "Unknown"));
        tableNoTv.setText("Table: " + (tableNumber != null ? tableNumber : "Unknown"));
        platesTv.setText("Plates: " + plates);

        StringBuilder builder = new StringBuilder();

        if (foods != null && !foods.isEmpty()) {
            for (String food : foods) {
                builder.append("• ").append(food).append("\n");
            }
        } else {
            builder.append("No food selected");
        }

        foodsTv.setText(builder.toString());
    }

    private void placeOrder() {

        placeOrderBtn.setOnClickListener(v -> {

            String customerName = getIntent().getStringExtra("CUSTOMER_NAME");
            String tableNumber = getIntent().getStringExtra("TABLE_NUMBER");
            int plates = getIntent().getIntExtra("PLATES", 0);
            ArrayList<String> foods = getIntent().getStringArrayListExtra("FOODS");

            if (customerName == null) customerName = "Unknown";
            if (tableNumber == null) tableNumber = "Unknown";
            if (foods == null) foods = new ArrayList<>();

            Order order = new Order(customerName, tableNumber, plates, foods);

            DatabaseReference orderRef =
                    FirebaseDatabase.getInstance().getReference("Orders");

            String orderId = orderRef.push().getKey();

            if (orderId != null) {

                orderRef.child(orderId).setValue(order)
                        .addOnSuccessListener(unused -> {

                            Toast.makeText(this,
                                    "Order placed successfully",
                                    Toast.LENGTH_SHORT).show();

                            Intent intent = new Intent(this, MainActivity.class);
                            intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                            startActivity(intent);

                            finishAffinity(); // closes Menu + SelectedOrder + previous screens
                        })

                        .addOnFailureListener(e -> {

                            Toast.makeText(this,
                                    "Failed: " + e.getMessage(),
                                    Toast.LENGTH_SHORT).show();
                        });
            }
        });
    }
}