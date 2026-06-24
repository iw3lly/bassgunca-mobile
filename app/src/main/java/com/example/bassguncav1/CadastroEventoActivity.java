package com.example.bassguncav1;

import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.example.bassguncav1.database.DatabaseHelper;
import com.example.bassguncav1.model.Evento;
import com.google.android.material.textfield.TextInputEditText;

import java.util.Objects;

public class CadastroEventoActivity extends AppCompatActivity {

    private TextInputEditText etNome, etData, etLocal, etImagem;
    private DatabaseHelper db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cadastro_evento);

        db = new DatabaseHelper(this);

        etNome = findViewById(R.id.etNomeEvento);
        etData = findViewById(R.id.etDataEvento);
        etLocal = findViewById(R.id.etLocalEvento);
        etImagem = findViewById(R.id.etImagemEvento);
        Button btnSalvar = findViewById(R.id.btnSalvarEvento);

        btnSalvar.setOnClickListener(v -> {
            String nome = etNome.getText() != null ? etNome.getText().toString().trim() : "";
            String data = etData.getText() != null ? etData.getText().toString().trim() : "";
            String local = etLocal.getText() != null ? etLocal.getText().toString().trim() : "";
            String imagem = etImagem.getText() != null ? etImagem.getText().toString().trim() : "";

            if (nome.isEmpty() || data.isEmpty() || local.isEmpty()) {
                Toast.makeText(this, "Preencha os campos obrigatórios", Toast.LENGTH_SHORT).show();
                return;
            }

            if (imagem.isEmpty()) imagem = "default";

            Evento novoEvento = new Evento(0, nome, data, local, imagem);
            long id = db.inserirEvento(novoEvento);

            if (id != -1) {
                Toast.makeText(this, "Evento cadastrado com sucesso!", Toast.LENGTH_SHORT).show();
                finish();
            } else {
                Toast.makeText(this, "Erro ao salvar evento", Toast.LENGTH_SHORT).show();
            }
        });
    }
}
