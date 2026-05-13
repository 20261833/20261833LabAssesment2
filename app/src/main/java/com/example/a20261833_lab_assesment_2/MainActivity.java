package com.example.a20261833_lab_assesment_2;

import android.content.Intent;
import android.os.Bundle;
import android.util.Patterns;
import android.view.View;
import android.widget.Button;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        TextView CName = findViewById(R.id.Name);
        TextView CPhone = findViewById(R.id.Phone);
        TextView CEmail = findViewById(R.id.EmailAddress);
        Spinner Order = findViewById(R.id.spinner);
        Button OrderButton = findViewById(R.id.order_button);

        OrderButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                String nameInput = CName.getText().toString();
                String emailInput = CEmail.getText().toString();
                String phoneInput = CPhone.getText().toString();
                String orderInput = Order.getSelectedItem().toString();

                if (emailInput.isEmpty()) {
                    Toast.makeText(MainActivity.this, "Email field cannot be empty", Toast.LENGTH_SHORT).show();
                } else if (!Patterns.EMAIL_ADDRESS.matcher(emailInput).matches()) {
                    Toast.makeText(MainActivity.this, "Invalid Email Address", Toast.LENGTH_SHORT).show();
                } else {
                    Intent Order_Placed = new Intent(MainActivity.this, Success_Order.class);

                    Order_Placed.putExtra("Customer-Name", nameInput);
                    Order_Placed.putExtra("Customer-Email", emailInput);
                    Order_Placed.putExtra("Customer-Phone", phoneInput);
                    Order_Placed.putExtra("Customer-Order", orderInput);

                    startActivity(Order_Placed);
                }
            }
        });

    }
}