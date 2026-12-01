package com.example.practicals;

import android.os.Bundle;
import android.util.Log;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    private static final String TAG = "LIFECYCLE";

    private void show(String msg) {
        Log.d(TAG, msg);
        Toast.makeText(this, msg, Toast.LENGTH_SHORT).show();
    }

    @Override protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        show("onCreate");
    }
    @Override protected void onStart()   { super.onStart();   show("onStart"); }
    @Override protected void onResume()  { super.onResume();  show("onResume"); }
    @Override protected void onPause()   { super.onPause();   show("onPause"); }
    @Override protected void onStop()    { super.onStop();    show("onStop"); }
    @Override protected void onRestart() { super.onRestart(); show("onRestart"); }
    @Override protected void onDestroy() { super.onDestroy(); show("onDestroy"); }
}
