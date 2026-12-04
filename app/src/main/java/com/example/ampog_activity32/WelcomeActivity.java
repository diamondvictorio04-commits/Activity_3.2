package com.example.ampog_activity32;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class WelcomeActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_welcome);
        TextView txtWelcome = findViewById(R.id.txtWelcome);
        Button btnViewOrder = findViewById(R.id.btnViewOrder);
        CheckBox[] boxes = {
                findViewById(R.id.cbAlfonso),
                findViewById(R.id.cbSisig),
                findViewById(R.id.cbCoke),
                findViewById(R.id.cbNegroni),
                findViewById(R.id.cbCLVB),
                findViewById(R.id.cbLemonade),
                findViewById(R.id.cbGinbilog),
                findViewById(R.id.cbSoda)
        };
        String[] foods = {"Fries", "Footlong", "Pancake", "Clubhouse",
                "Cheese Stick", "Lemonade", "Shake", "Soda"};
        double[] prices = {300, 120, 100, 200, 40, 35, 70, 30};
        String username = getIntent().getStringExtra("username");
        txtWelcome.setText("Welcome, " + username + "!");
        btnViewOrder.setOnClickListener(view -> {
            StringBuilder items = new StringBuilder();
            double total = 0;
            int count = 0;
            for (int i = 0; i < boxes.length; i++) {
                if (boxes[i].isChecked()) {
                    items.append(foods[i])
                            .append("  -  ₱")
                            .append(String.format("%.2f", prices[i]))
                            .append("\n");
                    total += prices[i];
                    count++;
                }
            }
            if (count == 0) {
                Toast.makeText(this, "Please select at least one food", Toast.LENGTH_SHORT).show();
                return;
            }
            Intent intent = new Intent(WelcomeActivity.this, SummaryActivity.class);
            intent.putExtra("items", items.toString().trim());
            intent.putExtra("total", total);
            intent.putExtra("username", username);
            startActivity(intent);

        });

    }

}
