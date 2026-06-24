package com.example.bassguncav1;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import com.example.bassguncav1.database.DatabaseHelper;
import androidx.appcompat.app.AppCompatActivity;

public class LoginActivity extends AppCompatActivity {

    private DatabaseHelper dbHelper;
    private SharedPreferences preferences;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        preferences = getSharedPreferences("user_prefs", Context.MODE_PRIVATE);
        if (preferences.getBoolean("isLogged", false)) {
            irParaMain();
            return;
        }

        setContentView(R.layout.activity_login);
        dbHelper = new DatabaseHelper(this);

        // IDs corrigidos conforme o XML e solicitação do usuário
        EditText editEmail = findViewById(R.id.editEmail);
        EditText editSenha = findViewById(R.id.editSenha);
        Button btnEntrar = findViewById(R.id.btnEntrar);
        TextView txtIrParaCadastro = findViewById(R.id.txtIrParaCadastro);

        btnEntrar.setOnClickListener(v -> {
            String email = editEmail.getText().toString().trim();
            String senha = editSenha.getText().toString().trim();

            if (email.isEmpty() || senha.isEmpty()) {
                Toast.makeText(this, "PREENCHA TUDO, FERA!", Toast.LENGTH_SHORT).show();
            } else {
                Cursor cursor = dbHelper.validarLogin(email, senha);
                if (cursor != null && cursor.moveToFirst()) {
                    // SALVAR SESSÃO
                    SharedPreferences.Editor editor = preferences.edit();
                    editor.putBoolean("isLogged", true);
                    editor.putString("user_email", email);
                    
                    int vulgoIndex = cursor.getColumnIndex("vulgo");
                    String vulgo = (vulgoIndex != -1) ? cursor.getString(vulgoIndex) : email.split("@")[0];
                    editor.putString("user_vulgo", vulgo);
                    
                    editor.apply();
                    cursor.close();

                    Toast.makeText(this, "ACESSO VIP CONFIRMADO!", Toast.LENGTH_SHORT).show();
                    irParaMain();
                } else {
                    Toast.makeText(this, "ERRO: ACESSO NEGADO.", Toast.LENGTH_LONG).show();
                }
            }
        });

        txtIrParaCadastro.setOnClickListener(v -> {
            startActivity(new Intent(this, CadastroActivity.class));
        });
    }

    private void irParaMain() {
        startActivity(new Intent(this, MainActivity.class));
        finish();
    }
}