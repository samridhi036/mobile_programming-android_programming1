package com.example.samridhi;

import android.content.Context;
import android.view.*;
import android.widget.*;

public class listAdapter extends BaseAdapter {

    Context context;
    String[] names;
    String[] phones;
    int[] images;

    public listAdapter(Context context, String[] names, String[] phones, int[] images) {
        this.context = context;
        this.names = names;
        this.phones = phones;
        this.images = images;
    }

    @Override
    public int getCount() {
        return names.length;
    }

    @Override
    public Object getItem(int i) {
        return names[i];
    }

    @Override
    public long getItemId(int i) {
        return i;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        View view = LayoutInflater.from(context).inflate(R.layout.listviewitem, parent, false);

        TextView nameView = view.findViewById(R.id.tvName);
        TextView phoneView = view.findViewById(R.id.tvPhone);
        ImageView imageView = view.findViewById(R.id.lvImage);

        nameView.setText(names[position]);
        phoneView.setText(phones[position]);
        imageView.setImageResource(images[position]);

        return view;
    }
}
