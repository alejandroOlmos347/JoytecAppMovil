package com.example.joytec;

import android.app.AlertDialog;
import android.os.Bundle;
import android.widget.ArrayAdapter;

import androidx.appcompat.app.AppCompatActivity;

import com.example.joytec.R;

public class RegistroProveedorActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_registrar_proveedor);

        String[] tipoPersona = {"Persona moral", "Persona física"};
        ArrayAdapter<String> adapterTipoPersona = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, tipoPersona);
        adapterTipoPersona.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        AlertDialog.Builder spinnerTipoPersona = null;
        spinnerTipoPersona.setAdapter(adapterTipoPersona);


    }
}