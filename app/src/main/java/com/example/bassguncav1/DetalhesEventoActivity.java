package com.example.bassguncav1;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class DetalhesEventoActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detalhes_evento);

        TextView tvNome = findViewById(R.id.tvNomeEventoDetalhe);
        Button btnVoltar = findViewById(R.id.btnVoltar);

        // Recupera o nome do evento passado pelo Adapter
        String nomeEvento = getIntent().getStringExtra("NOME_EVENTO");
        if (nomeEvento != null) {
            tvNome.setText(nomeEvento);
        }

        btnVoltar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
    }
}
