package com.example.appparcial;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {

    EditText etUsuario, etPassword;
    Button btnLogin;
    DBHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main); // conecta con tu primer XML

        // ✅ 1. Vinculamos los elementos del XML
        etUsuario = findViewById(R.id.etUsuario);
        etPassword = findViewById(R.id.etPassword);
        btnLogin = findViewById(R.id.btnLogin);

        // ✅ 2. Inicializamos la base de datos
        dbHelper = new DBHelper(this);

        // ✅ 3. Configuramos el botón de login
        btnLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Tomamos los valores de los campos
                String usuario = etUsuario.getText().toString();
                String password = etPassword.getText().toString();

                // Validación: no dejar campos vacíos
                if (usuario.isEmpty() || password.isEmpty()) {
                    Toast.makeText(MainActivity.this, "Complete todos los campos", Toast.LENGTH_SHORT).show();
                    return;
                }

                // Verificar usuario en la BD
                boolean ok = dbHelper.verificarUsuario(usuario, password);

                if (ok) {
                    Toast.makeText(MainActivity.this, "Login exitoso", Toast.LENGTH_SHORT).show();

                    // 👉 Conectamos con la segunda pantalla
                    Intent intent = new Intent(MainActivity.this, MainActivity2.class);
                    intent.putExtra("usuario", usuario); // pasamos el nombre del usuario logueado
                    startActivity(intent);
                    finish(); // evita volver al login con el botón atrás
                } else {
                    Toast.makeText(MainActivity.this, "Credenciales incorrectas", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }
}
