package com.example.bassguncav1;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import com.example.bassguncav1.database.DatabaseHelper;
import androidx.appcompat.app.AppCompatActivity;

public class CadastroActivity extends AppCompatActivity {

    private DatabaseHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cadastro);

        dbHelper = new DatabaseHelper(this);

        EditText editNome = findViewById(R.id.editNomeCadastro);
        EditText editEmail = findViewById(R.id.editEmailCadastro);
        EditText editSenha = findViewById(R.id.editSenhaCadastro);
        Button btnCadastrar = findViewById(R.id.btnCadastrar);
        TextView txtVoltarLogin = findViewById(R.id.txtVoltarLogin);

        btnCadastrar.setOnClickListener(v -> {
            String nome = editNome.getText().toString().trim();
            String email = editEmail.getText().toString().trim();
            String senha = editSenha.getText().toString().trim();

            if (nome.isEmpty() || email.isEmpty() || senha.isEmpty()) {
                Toast.makeText(this, "PREENCHA TUDO PRA ENTRAR NA CENA!", Toast.LENGTH_SHORT).show();
            } else {
                // Usando o nome como vulgo para o MVP conforme layout
                boolean sucesso = dbHelper.cadastrarUsuario(nome, email, senha, nome);

                if (sucesso) {
                    Toast.makeText(this, "CONTA CRIADA! ACESSO VIP LIBERADO.", Toast.LENGTH_LONG).show();
                    finish();
                } else {
                    Toast.makeText(this, "ERRO: E-MAIL JÁ CADASTRADO.", Toast.LENGTH_LONG).show();
                }
            }
        });

        txtVoltarLogin.setOnClickListener(v -> finish());
    }
}