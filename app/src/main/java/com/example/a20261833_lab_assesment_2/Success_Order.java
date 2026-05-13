package com.example.a20261833_lab_assesment_2;

import android.os.Bundle;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class Success_Order extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_success_order);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        TextView CustomerName = findViewById(R.id.DisplayCustomer);
        TextView CustomerPhone = findViewById(R.id.DisplayPhone);
        TextView CustomerEmail = findViewById(R.id.DisplayEmail);
        TextView CustomerOrder = findViewById(R.id.DisplayOrder);

        String CName =getIntent().getStringExtra("Customer-Name");
        String CPhone = getIntent().getStringExtra("Customer-Phone");
        String CEmail = getIntent().getStringExtra("Customer-Email");
        String COrder = getIntent().getStringExtra("Customer-Order");

        CustomerName.setText("Customer Name is: " + CName);
        CustomerPhone.setText("Customer Phone is: " + CPhone);
        CustomerEmail.setText("Customer Email is: " + CEmail);
        CustomerOrder.setText("Customer Order is: " + COrder);

        Toast.makeText(Success_Order.this, "Order Placed Successfully", Toast.LENGTH_SHORT).show();
    }
}