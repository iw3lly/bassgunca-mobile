package com.example.bassguncav1;

import android.content.Context;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.SimpleCursorAdapter;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.example.bassguncav1.database.DatabaseHelper;
import com.example.bassguncav1.databinding.FragmentSecondBinding;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class SecondFragment extends Fragment {

    private FragmentSecondBinding binding;
    private DatabaseHelper db;
    private SharedPreferences prefs;

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        binding = FragmentSecondBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        db = new DatabaseHelper(requireContext());
        prefs = requireActivity().getSharedPreferences("user_prefs", Context.MODE_PRIVATE);

        binding.recyclerViewFeed.setLayoutManager(new LinearLayoutManager(getContext()));
        
        atualizarFeed();

        binding.btnPostar.setOnClickListener(v -> {
            String texto = binding.editPost.getText().toString().trim();
            if (texto.isEmpty()) {
                Toast.makeText(getContext(), "Escreva algo para a cena!", Toast.LENGTH_SHORT).show();
                return;
            }

            String vulgo = prefs.getString("user_vulgo", "Anônimo");
            String data = new SimpleDateFormat("dd/MM HH:mm", Locale.getDefault()).format(new Date());

            if (db.inserirPost(vulgo, texto, data)) {
                binding.editPost.setText("");
                atualizarFeed();
                Toast.makeText(getContext(), "Postado!", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void atualizarFeed() {
        Cursor cursor = db.obterFeed();
        // Para simplificar o MVP, usaremos um adapter básico ou customizado se houver tempo.
        // Aqui precisaria de um adapter para o RecyclerView.
        // Vou criar um adapter simples de texto para o Feed.
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}