package com.example.joytec;

import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;

import androidx.annotation.NonNull;
import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.view.GravityCompat;
import com.google.android.material.navigation.NavigationView.OnNavigationItemSelectedListener;

import com.example.joytec.DetallesProducto;
import com.example.joytec.R;
import com.example.joytec.RegistroProductoActivity;
import com.google.android.material.navigation.NavigationView;
import androidx.drawerlayout.widget.DrawerLayout;

public class ItemListProductos extends AppCompatActivity implements NavigationView.OnNavigationItemSelectedListener {

    private DrawerLayout drawerLayout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.item_list_productos);

        // Configura Toolbar
        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        // Drawer y NavigationView
        drawerLayout = findViewById(R.id.drawer_layout);
        NavigationView navView = findViewById(R.id.nav_view);
        navView.setNavigationItemSelectedListener(this);

        // Ícono de hamburguesa
        ActionBarDrawerToggle toggle = new ActionBarDrawerToggle(
                this, drawerLayout, toolbar,
                R.string.navigation_drawer_open,
                R.string.navigation_drawer_close);
        drawerLayout.addDrawerListener(toggle);
        toggle.syncState();

        toggle.getDrawerArrowDrawable().setColor(getResources().getColor(R.color.morado_josselyn));


        // Botones
        Button btnAgregarProducto = findViewById(R.id.btnAgregarProducto);
        btnAgregarProducto.setOnClickListener(v -> {
            Intent intent = new Intent(ItemListProductos.this, RegistroProductoActivity.class);
            startActivity(intent);
        });

        Button btnDetallesProducto = findViewById(R.id.btnDetallesProducto);
        btnDetallesProducto.setOnClickListener(v -> {
            Intent intent = new Intent(ItemListProductos.this, DetallesProducto.class);
            startActivity(intent);
        });
    }

    @Override
    public boolean onNavigationItemSelected(@NonNull MenuItem item) {
        int id = item.getItemId();

        if (id == R.id.nav_empleados) {
            startActivity(new Intent(this, ItemListEmpleados.class));
        } else if (id == R.id.nav_productos) {
            startActivity(new Intent(this, ItemListProductos.class)); // ya estás aquí, se puede omitir o refrescar
        }

        drawerLayout.closeDrawer(GravityCompat.START);
        return true;
    }
}
