package com.example.practicals;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.*;
import java.util.List;

public class CustomAdapter extends ArrayAdapter<ItemModel> {
    private final Context context;
    private final List<ItemModel> items;

    public CustomAdapter(Context context, List<ItemModel> items) {
        super(context, 0, items);
        this.context = context;
        this.items = items;
    }

    @Override public View getView(int position, View convertView, ViewGroup parent) {
        if (convertView == null) {
            convertView = LayoutInflater.from(context).inflate(R.layout.list_item, parent, false);
        }
        ItemModel item = items.get(position);
        TextView title = convertView.findViewById(R.id.tvTitle);
        TextView sub = convertView.findViewById(R.id.tvSubTitle);
        title.setText(item.getTitle());
        sub.setText(item.getSubTitle());
        return convertView;
    }
}
