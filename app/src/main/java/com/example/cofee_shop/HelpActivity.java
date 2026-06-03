package com.example.cofee_shop;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.PopupMenu;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class HelpActivity extends AppCompatActivity {

    ImageView menuBtn;
    ImageView homeicon;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_help);

        menuBtn = findViewById(R.id.menubtn);
        homeicon = findViewById(R.id.homeicon);

        setupPopupMenu();
        home();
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

    private void home() {

        homeicon.setOnClickListener(view -> {

            Intent intent = new Intent(
                    HelpActivity.this,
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
                    new PopupMenu(HelpActivity.this, menuBtn);

            popupMenu.getMenuInflater()
                    .inflate(R.menu.main_menu, popupMenu.getMenu());

            popupMenu.setOnMenuItemClickListener(item -> {

                int id = item.getItemId();

                if (id == R.id.helpMenu) {

                    Toast.makeText(
                            HelpActivity.this,
                            "Already on Help Page",
                            Toast.LENGTH_SHORT
                    ).show();

                    return true;
                }

                else if (id == R.id.ordersMenu) {

                    startActivity(new Intent(
                            HelpActivity.this,
                            OrdersActivity.class));

                    return true;
                }

                else if (id == R.id.faqMenu) {

                    showFaqDialog();

                    return true;
                }

                return false;
            });

            popupMenu.show();
        });
    }
}