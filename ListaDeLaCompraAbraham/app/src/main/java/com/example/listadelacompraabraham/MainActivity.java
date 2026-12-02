package com.example.listadelacompraabraham;

import android.os.Bundle;
import android.view.ContextMenu;
import android.view.MenuItem;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Spinner;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private List<Item> items = new ArrayList<>();
    private ShoppingListAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        ListView listView = findViewById(R.id.listView);
        Spinner spinner = findViewById(R.id.spinner);
        EditText etCantidad = findViewById(R.id.etCantidad);
        Button btnAgregar = findViewById(R.id.btnAgregar);

        // Productos del spinner con su imagen
        List<Item> productos = new ArrayList<>();
        productos.add(new Item(R.drawable.leche, getString(R.string.leche), 0));
        productos.add(new Item(R.drawable.pan, getString(R.string.pan), 0));
        productos.add(new Item(R.drawable.huevos, getString(R.string.huevos), 0));
        productos.add(new Item(R.drawable.manzana, getString(R.string.manzana), 0));
        productos.add(new Item(R.drawable.platano, getString(R.string.platano), 0));
        productos.add(new Item(R.drawable.tomate, getString(R.string.tomate), 0));
        productos.add(new Item(R.drawable.queso, getString(R.string.queso), 0));
        productos.add(new Item(R.drawable.agua, getString(R.string.agua), 0));
        spinner.setAdapter(new ProductoAdapter(this, productos));

        adapter = new ShoppingListAdapter(this, items);
        listView.setAdapter(adapter);
        registerForContextMenu(listView);

        btnAgregar.setOnClickListener(v -> {
            String cantidad = etCantidad.getText().toString();

            if (!cantidad.isEmpty()) {
                Item producto = (Item) spinner.getSelectedItem();
                items.add(new Item(producto.getImageResId(), producto.getNombre(), Integer.parseInt(cantidad)));
                adapter.notifyDataSetChanged();
            }
        });
    }

    @Override
    public void onCreateContextMenu(ContextMenu menu, View v, ContextMenu.ContextMenuInfo menuInfo) {
        super.onCreateContextMenu(menu, v, menuInfo);
        getMenuInflater().inflate(R.menu.context_menu, menu);
    }

    @Override
    public boolean onContextItemSelected(MenuItem item) {
        AdapterView.AdapterContextMenuInfo info = (AdapterView.AdapterContextMenuInfo) item.getMenuInfo();

        if (item.getItemId() == R.id.action_add) {
            items.add(new Item(R.drawable.leche, getString(R.string.leche), 1));
        } else if (item.getItemId() == R.id.action_delete) {
            items.remove(info.position);
        }
        adapter.notifyDataSetChanged();
        return true;
    }
}
