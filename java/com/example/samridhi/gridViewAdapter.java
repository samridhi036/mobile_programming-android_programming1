package com.example.samridhi;

import android.content.Context;
import android.view.*;
import android.widget.*;

public class gridViewAdapter extends BaseAdapter {

    private final Context context;
    private final String[] names;
    private final int[] images;

    public gridViewAdapter(Context context, String[] names, int[] images) {
        this.context = context;
        this.names = names;
        this.images = images;
    }

    @Override
    public int getCount() {
        return names.length;
    }

    @Override
    public Object getItem(int position) {
        return names[position];
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        View view;
        LayoutInflater inflater = LayoutInflater.from(context);
        view = inflater.inflate(R.layout.gridviewitem, parent, false);

        ImageView image = view.findViewById(R.id.gvImage);
        TextView name = view.findViewById(R.id.gvText);

        image.setImageResource(images[position]);
        name.setText(names[position]);

        return view;
    }
}
