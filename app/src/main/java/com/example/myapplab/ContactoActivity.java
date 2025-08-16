package com.example.myapplab;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;

public class ContactoActivity extends AppCompatActivity {

    EditText etNombre, etCorreo, etMensaje;
    Button btnEnviar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_contacto);

        // Referencias UI
        etNombre = findViewById(R.id.etNombre);
        etCorreo = findViewById(R.id.etCorreo);
        etMensaje = findViewById(R.id.etMensaje);
        btnEnviar = findViewById(R.id.btnEnviar);

        // Acción al hacer clic en el botón
        btnEnviar.setOnClickListener(v -> {
            String nombre = etNombre.getText().toString().trim();
            String correo = etCorreo.getText().toString().trim();
            String mensaje = etMensaje.getText().toString().trim();

            String asunto = "Comentario de usuario desde la App";
            String cuerpo = "Nombre: " + nombre + "\nCorreo: " + correo + "\nMensaje:\n" + mensaje;

            JavaMailAPI javaMailAPI = new JavaMailAPI(
                    ContactoActivity.this,
                    "destinatario@example.com", // Cambiar por el correo real
                    asunto,
                    cuerpo
            );

            javaMailAPI.execute();
        });
    }
}



