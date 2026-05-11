package com.example.bassguncav1.database;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.content.ContentValues;
import android.database.Cursor;
import com.example.bassguncav1.model.Evento;
import java.util.ArrayList;
import java.util.List;

public class DatabaseHelper extends SQLiteOpenHelper {

    // Nome e versão da Base de Dados Local
    private static final String DATABASE_NAME = "bassgunca_local.db";
    private static final int DATABASE_VERSION = 1;

    // --- TABELA DE UTILIZADORES ---
    public static final String TABLE_UTILIZADORES = "utilizadores";
    private static final String CREATE_TABLE_UTILIZADORES =
            "CREATE TABLE " + TABLE_UTILIZADORES + " (" +
                    "id INTEGER PRIMARY KEY, " + // O ID deve vir da API Node
                    "nome TEXT, " +
                    "vulgo TEXT, " +
                    "bio TEXT, " +
                    "funcoes TEXT, " +
                    "redes_sociais TEXT);"; // Guardaremos o JSON diretamente aqui

    // --- TABELA DE EVENTOS ---
    public static final String TABLE_EVENTOS = "eventos";
    private static final String CREATE_TABLE_EVENTOS =
            "CREATE TABLE " + TABLE_EVENTOS + " (" +
                    "id INTEGER PRIMARY KEY, " +
                    "titulo TEXT NOT NULL, " +
                    "data_hora TEXT, " +
                    "local TEXT, " +
                    "id_produtor INTEGER);";

    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        // Cria as tabelas quando a aplicação é instalada
        db.execSQL(CREATE_TABLE_UTILIZADORES);
        db.execSQL(CREATE_TABLE_EVENTOS);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        // Atualiza a base de dados caso mude a versão no futuro (ex: adicionar nova coluna)
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_UTILIZADORES);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_EVENTOS);
        onCreate(db);
    }

// ==========================================
    //        MÉTODOS PARA GERIR EVENTOS
    // ==========================================

    // 1. Inserir um novo evento na Base de Dados
    public long inserirEvento(Evento evento) {
        SQLiteDatabase db = this.getWritableDatabase(); // Abre a BD para escrita
        ContentValues values = new ContentValues(); // Cria um "pacote" de dados

        values.put("titulo", evento.getTitulo());
        values.put("data_hora", evento.getDataHora());
        values.put("local", evento.getLocal());
        // values.put("id_produtor", evento.getIdProdutor()); // Guardamos para depois

        // Insere a linha e devolve o ID gerado (ou -1 se der erro)
        long idGerado = db.insert(TABLE_EVENTOS, null, values);
        db.close();

        return idGerado;
    }

    // 2. Listar todos os eventos (Para alimentar o nosso Feed/Carrossel)
    public List<Evento> obterTodosEventos() {
        List<Evento> listaEventos = new ArrayList<>();
        // Query clássica de SQL
        String selectQuery = "SELECT * FROM " + TABLE_EVENTOS + " ORDER BY id DESC";

        SQLiteDatabase db = this.getReadableDatabase(); // Abre a BD apenas para leitura
        Cursor cursor = db.rawQuery(selectQuery, null); // O Cursor é o ponteiro que lê as linhas

        // Se houver pelo menos um registo, percorre-os todos
        if (cursor.moveToFirst()) {
            do {
                Evento evento = new Evento();
                // Os números (0, 1, 2...) correspondem à ordem das colunas na criação da tabela
                evento.setId(cursor.getInt(0));
                evento.setTitulo(cursor.getString(1));
                evento.setDataHora(cursor.getString(2));
                evento.setLocal(cursor.getString(3));

                listaEventos.add(evento); // Adiciona o evento à lista final
            } while (cursor.moveToNext());
        }

        cursor.close(); // Fecha o leitor
        db.close(); // Fecha a BD

        return listaEventos;
    }
}