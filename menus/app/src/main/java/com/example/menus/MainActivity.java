package com.example.menus;

import android.os.Bundle;
import android.view.ContextMenu;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.appbar.MaterialToolbar;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    private ListView listView;
    private ArrayList<String> itemList;
    private ArrayAdapter<String> adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        TextView etiqueta = findViewById(R.id.textview);
        registerForContextMenu(etiqueta);
        listView = findViewById(R.id.listView);
        itemList = new ArrayList<>();
        itemList.add("Elemento 1");
        itemList.add("Elemento 2");
        itemList.add("Elemento 3");
        adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, itemList);
        listView.setAdapter(adapter);
        registerForContextMenu(listView);
    }


        @Override
        public void onCreateContextMenu(ContextMenu menu, View v, ContextMenu.ContextMenuInfo menuInfo){
        super.onCreateContextMenu(menu, v, menuInfo);
            MenuInflater inflater = getMenuInflater();
            inflater.inflate(R.menu.context_menu,menu);
        }

        @Override
    public boolean onContextItemSelected(MenuItem item){
            AdapterView.AdapterContextMenuInfo info = (AdapterView.AdapterContextMenuInfo) item.getMenuInfo();
            int position = info.position;
            String selectedItem = itemList.get(position);

            if(item.getItemId() == R.id.action_edit) {
                Toast.makeText(this, "Editar " + selectedItem, Toast.LENGTH_SHORT).show();
                return true;
            } else if ( item.getItemId() == R.id.action_delete) {
                itemList.remove(position);
                adapter.notifyDataSetChanged();
                Toast.makeText(this, "Elemento eliminado", Toast.LENGTH_SHORT).show();
                return true;
            } else {
                return super.onContextItemSelected(item);
            }
    }
}