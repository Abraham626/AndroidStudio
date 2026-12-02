package com.example.listadelacompraabraham;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import java.util.List;

public class ShoppingListAdapter extends BaseAdapter {
    private Context context;
    private List<Item> items;

    public ShoppingListAdapter(Context context, List<Item> items) {
        this.context = context;
        this.items = items;
    }

    @Override
    public int getCount() {
        return items.size();
    }

    @Override
    public Object getItem(int position) {
        return items.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        if (convertView == null) {
            convertView = LayoutInflater.from(context).inflate(R.layout.item_shopping, parent, false);
        }

        ImageView imageView = convertView.findViewById(R.id.itemImage);
        TextView nombreTextView = convertView.findViewById(R.id.itemNombre);
        TextView cantidadTextView = convertView.findViewById(R.id.itemCantidad);
        Button eliminarButton = convertView.findViewById(R.id.itemEliminar);

        Item item = items.get(position);

        imageView.setImageResource(item.getImageResId());
        nombreTextView.setText(item.getNombre());
        cantidadTextView.setText(context.getString(R.string.cantidad) + ": " + item.getCantidad());

        // Gestionar el botón eliminar
        eliminarButton.setOnClickListener(v -> {
            items.remove(position);
            notifyDataSetChanged();
        });

        return convertView;
    }
}
