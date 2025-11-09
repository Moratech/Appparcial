package com.example.appparcial;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity2 extends AppCompatActivity {

    EditText etTexto;
    Button btnGuardar;
    TextView tvRegistros, tvBienvenida;
    DBHelper dbHelper;
    String usuarioActivo;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main2);

        etTexto = findViewById(R.id.etTexto);
        btnGuardar = findViewById(R.id.btnGuardar);
        tvRegistros = findViewById(R.id.tvRegistros);
        tvBienvenida = findViewById(R.id.tvBienvenida);
        dbHelper = new DBHelper(this);

        // ✅ Recuperar el usuario desde el login
        usuarioActivo = getIntent().getStringExtra("usuario");
        if (usuarioActivo == null) usuarioActivo = "Invitado";
        tvBienvenida.setText("Bienvenida, " + usuarioActivo + " 💜");

        // ✅ Mostrar registros del usuario activo
        mostrarRegistros();

        // ✅ Guardar nuevo registro
        btnGuardar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String texto = etTexto.getText().toString().trim();

                if (texto.isEmpty()) {
                    Toast.makeText(MainActivity2.this, "Escribe algo para guardar", Toast.LENGTH_SHORT).show();
                    return;
                }

                // Guardamos el texto con el usuario logueado
                dbHelper.insertarRegistro(texto, usuarioActivo);

                Toast.makeText(MainActivity2.this, "Registro guardado correctamente", Toast.LENGTH_SHORT).show();
                etTexto.setText("");
                mostrarRegistros();
            }
        });
    }

    // ✅ Muestra solo los registros del usuario activo
    private void mostrarRegistros() {
        String data = dbHelper.obtenerRegistros(usuarioActivo);
        tvRegistros.setText(data);
    }
}
