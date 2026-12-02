package com.example.listadelacompraabraham;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import java.util.List;

public class ProductoAdapter extends BaseAdapter {
    private Context context;
    private List<Item> productos;

    public ProductoAdapter(Context context, List<Item> productos) {
        this.context = context;
        this.productos = productos;
    }

    @Override
    public int getCount() {
        return productos.size();
    }

    @Override
    public Object getItem(int position) {
        return productos.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        if (convertView == null) {
            convertView = LayoutInflater.from(context).inflate(R.layout.item_spinner, parent, false);
        }

        ImageView imageView = convertView.findViewById(R.id.spinnerImage);
        TextView nombreTextView = convertView.findViewById(R.id.spinnerNombre);

        Item producto = productos.get(position);

        imageView.setImageResource(producto.getImageResId());
        nombreTextView.setText(producto.getNombre());

        return convertView;
    }

    // Vista de cada opción del desplegable (dropdown)
    @Override
    public View getDropDownView(int position, View convertView, ViewGroup parent) {
        return getView(position, convertView, parent);
    }
}
