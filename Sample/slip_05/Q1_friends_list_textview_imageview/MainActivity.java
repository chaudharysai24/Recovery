package com.example.practicals;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    String[] names = {"Amit", "Neha", "Rahul", "Sneha", "Vikas", "Pooja"};
    // Built-in icons so the project runs without adding image files.
    // To use your own photos: put them in res/drawable and replace these ids (R.drawable.xxx).
    int[] images = {
            android.R.drawable.ic_menu_camera,
            android.R.drawable.ic_menu_gallery,
            android.R.drawable.ic_menu_call,
            android.R.drawable.ic_menu_myplaces,
            android.R.drawable.ic_menu_compass,
            android.R.drawable.ic_menu_agenda
    };

    @Override protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        ListView listView = findViewById(R.id.listView);
        listView.setAdapter(new FriendAdapter(this));
    }

    class FriendAdapter extends BaseAdapter {
        Context ctx;
        FriendAdapter(Context ctx) { this.ctx = ctx; }

        @Override public int getCount() { return names.length; }
        @Override public Object getItem(int i) { return names[i]; }
        @Override public long getItemId(int i) { return i; }

        @Override public View getView(int i, View convertView, ViewGroup parent) {
            if (convertView == null) {
                convertView = LayoutInflater.from(ctx).inflate(R.layout.list_item, parent, false);
            }
            ImageView img = convertView.findViewById(R.id.imgFriend);
            TextView tv = convertView.findViewById(R.id.tvFriend);
            img.setImageResource(images[i]);
            tv.setText(names[i]);
            return convertView;
        }
    }
}
