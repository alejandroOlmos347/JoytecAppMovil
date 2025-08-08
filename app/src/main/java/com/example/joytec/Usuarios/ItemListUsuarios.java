package com.example.joytec;

import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import android.widget.Button;

import androidx.annotation.NonNull;
import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.view.GravityCompat;

import com.example.joytec.Empleados.ItemListEmpleados;
import com.example.joytec.Clientes.ItemListClientes;
import com.example.joytec.Productos.ItemListProductos;
import com.example.joytec.Proveedores.ItemListProveedores;
import com.example.joytec.R;
import com.example.joytec.RegistroComprasActivity;
import com.example.joytec.RegistroVentasActivity;
import com.google.android.material.navigation.NavigationView;
import androidx.drawerlayout.widget.DrawerLayout;

public class ItemListUsuarios extends AppCompatActivity implements NavigationView.OnNavigationItemSelectedListener {

    private DrawerLayout drawerLayout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.item_list_usuarios);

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
        Button btnAgregarUsuario = findViewById(R.id.btnAgregarUsuario);
        btnAgregarUsuario.setOnClickListener(v -> {
            Intent intent = new Intent(ItemListUsuarios.this, RegistroActivity.class);
            startActivity(intent);
        });

        Button btnDetallesUsuario = findViewById(R.id.btnDetallesUsuario);
        btnDetallesUsuario.setOnClickListener(v -> {
            Intent intent = new Intent(ItemListUsuarios.this, DetallesUsuario.class);
            startActivity(intent);
        });
    }

    @Override
    public boolean onNavigationItemSelected(@NonNull MenuItem item) {
        int id = item.getItemId();

        if (id == R.id.nav_empleados) {
            startActivity(new Intent(this, ItemListEmpleados.class));
        }  else if (id == R.id.nav_productos) {
            startActivity(new Intent(this, ItemListProductos.class)); // y // ya estás aquí, se puede omitir o refrescar
        } else if (id == R.id.nav_clientes) {
            startActivity(new Intent(this, ItemListClientes.class));
        } else if (id == R.id.nav_compras) {
            startActivity(new Intent(this, RegistroComprasActivity.class));
        } else if (id == R.id.nav_ventas) {
            startActivity(new Intent(this, RegistroVentasActivity.class));
        } else if (id == R.id.nav_proveedores) {
            startActivity(new Intent(this, ItemListProveedores.class)); // ya estás aquí, se puede omitir o refrescar
        }

        drawerLayout.closeDrawer(GravityCompat.START);
        return true;
    }
}
