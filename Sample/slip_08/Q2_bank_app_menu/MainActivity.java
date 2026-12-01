package com.example.practicals;

import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;

/** Simple bank app: options menu with Deposit, Withdraw, Check Balance, Exit. */
public class MainActivity extends AppCompatActivity {
    EditText etAmount;
    TextView tvBalance, tvMessage;
    double balance = 5000;      // opening balance

    @Override protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etAmount = findViewById(R.id.etAmount);
        tvBalance = findViewById(R.id.tvBalance);
        tvMessage = findViewById(R.id.tvMessage);
        updateBalance();
    }

    @Override public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_main, menu);
        return true;
    }

    @Override public boolean onOptionsItemSelected(MenuItem item) {
        int id = item.getItemId();

        if (id == R.id.menu_exit) {
            finish();
            return true;
        }
        if (id == R.id.menu_balance) {
            tvMessage.setText("Your current balance is " + balance);
            return true;
        }

        // Deposit / Withdraw need a valid amount
        String s = etAmount.getText().toString().trim();
        if (s.isEmpty()) {
            Toast.makeText(this, "Enter amount", Toast.LENGTH_SHORT).show();
            return true;
        }
        double amount = Double.parseDouble(s);
        if (amount <= 0) {
            Toast.makeText(this, "Amount must be greater than 0", Toast.LENGTH_SHORT).show();
            return true;
        }

        if (id == R.id.menu_deposit) {
            balance += amount;
            tvMessage.setText(amount + " deposited successfully");
        } else if (id == R.id.menu_withdraw) {
            if (amount > balance) {
                tvMessage.setText("Insufficient balance");
            } else {
                balance -= amount;
                tvMessage.setText(amount + " withdrawn successfully");
            }
        }
        etAmount.setText("");
        updateBalance();
        return true;
    }

    private void updateBalance() {
        tvBalance.setText("Balance: " + balance);
    }
}
