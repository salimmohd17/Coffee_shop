package com.example.cofee_shop;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.PopupMenu;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

import java.util.ArrayList;

public class OrdersActivity extends AppCompatActivity {

    RecyclerView ordersRecycler;
    ImageView menuBtn;
    ImageView homeicon;

    ArrayList<Order> orderList;
    OrderAdapter adapter;

    DatabaseReference orderRef;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_orders);

        ordersRecycler = findViewById(R.id.ordersRecycler);
        menuBtn = findViewById(R.id.menubtn);
        homeicon = findViewById(R.id.homeicon);

        ordersRecycler.setLayoutManager(new LinearLayoutManager(this));

        orderList = new ArrayList<>();
        adapter = new OrderAdapter(orderList);
        ordersRecycler.setAdapter(adapter);

        // FIREBASE
        orderRef = FirebaseDatabase.getInstance().getReference("Orders");

        loadOrdersFromFirebase();

        setupPopupMenu();
        home();
    }

    private void loadOrdersFromFirebase() {

        orderRef.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(DataSnapshot snapshot) {

                orderList.clear();

                for (DataSnapshot ds : snapshot.getChildren()) {

                    Order order = ds.getValue(Order.class);

                    if (order != null) {
                        orderList.add(order);
                    }
                }

                adapter.notifyDataSetChanged();
            }

            @Override
            public void onCancelled(DatabaseError error) {
                Toast.makeText(OrdersActivity.this,
                        error.getMessage(),
                        Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void home() {

        homeicon.setOnClickListener(view -> {

            Intent intent = new Intent(
                    OrdersActivity.this,
                    MainActivity.class
            );

            intent.addFlags(
                    Intent.FLAG_ACTIVITY_NEW_TASK |
                            Intent.FLAG_ACTIVITY_CLEAR_TASK
            );

            startActivity(intent);
            finish();
        });
    }

    private void setupPopupMenu() {

        menuBtn.setOnClickListener(v -> {

            PopupMenu popupMenu =
                    new PopupMenu(OrdersActivity.this, menuBtn);

            popupMenu.getMenuInflater()
                    .inflate(R.menu.main_menu, popupMenu.getMenu());

            popupMenu.setOnMenuItemClickListener(item -> {

                int id = item.getItemId();

                if (id == R.id.helpMenu) {
                    startActivity(new Intent(this, HelpActivity.class));
                    return true;
                }

                if (id == R.id.ordersMenu) {
                    Toast.makeText(this,
                            "Already in orders",
                            Toast.LENGTH_SHORT).show();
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

        android.app.AlertDialog.Builder builder =
                new android.app.AlertDialog.Builder(this);

        View view = getLayoutInflater()
                .inflate(R.layout.dialog_faqs, null);

        builder.setView(view);

        android.app.AlertDialog dialog = builder.create();
        dialog.show();
    }
}