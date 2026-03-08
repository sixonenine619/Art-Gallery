package com.example.secondround;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;

public class GridAdapter extends BaseAdapter {
  private  Context context;
    String[] artName;
    int[] image;

    LayoutInflater inflater;

    public GridAdapter(Context context, String[] artName, int[] image) {
        this.context = context;
        this.artName = artName;
        this.image = image;
    }

    @Override
    public int getCount() {
        return artName.length;
    }

    @Override
    public Object getItem(int position) {
        return artName[position];
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    static class ViewHolder {
        ImageView imageView;
        TextView textView;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        ViewHolder holder;

        if (convertView == null) {
            inflater = (LayoutInflater) context.getSystemService(Context.LAYOUT_INFLATER_SERVICE);
            convertView = inflater.inflate(R.layout.grid_item, null);

            holder = new ViewHolder();
            holder.imageView = convertView.findViewById(R.id.grid_image);
            holder.textView = convertView.findViewById(R.id.item_name);

            convertView.setTag(holder);
        } else {
            holder = (ViewHolder) convertView.getTag();
        }

        holder.imageView.setImageResource(image[position]);
        holder.textView.setText(artName[position]);

        return convertView;
    }


}
