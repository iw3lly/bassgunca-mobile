package com.example.bassguncav1.database;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import com.example.bassguncav1.model.Evento;
import java.util.ArrayList;
import java.util.List;

public class DatabaseHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "bassgunca.db";
    private static final int DATABASE_VERSION = 8;

    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        // Tabela usuarios: (id, nome, email, senha, vulgo, cidade, funcoes)
        db.execSQL("CREATE TABLE usuarios (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "nome TEXT, " +
                "email TEXT UNIQUE, " +
                "senha TEXT, " +
                "vulgo TEXT, " +
                "cidade TEXT, " +
                "funcoes TEXT)");

        // Tabela eventos: (id, nome, data, local, imagem, lista_artistas, interessados)
        db.execSQL("CREATE TABLE eventos (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "nome TEXT, " +
                "data TEXT, " +
                "local TEXT, " +
                "imagem TEXT, " +
                "lista_artistas TEXT, " +
                "interessados INTEGER DEFAULT 0)");

        // Tabela feed: (id, usuario_vulgo, texto, data_post)
        db.execSQL("CREATE TABLE feed (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "usuario_vulgo TEXT, " +
                "texto TEXT, " +
                "data_post TEXT)");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS usuarios");
        db.execSQL("DROP TABLE IF EXISTS eventos");
        db.execSQL("DROP TABLE IF EXISTS feed");
        onCreate(db);
    }

    // --- MÉTODOS DE USUÁRIO ---
    public boolean cadastrarUsuario(String nome, String email, String senha, String vulgo) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues v = new ContentValues();
        v.put("nome", nome);
        v.put("email", email);
        v.put("senha", senha);
        v.put("vulgo", vulgo);
        long res = db.insert("usuarios", null, v);
        db.close();
        return res != -1;
    }

    public Cursor validarLogin(String email, String senha) {
        SQLiteDatabase db = this.getReadableDatabase();
        return db.rawQuery("SELECT * FROM usuarios WHERE email = ? AND senha = ?", new String[]{email, senha});
    }

    // --- MÉTODOS DE EVENTO ---
    public long inserirEvento(Evento evento) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues v = new ContentValues();
        v.put("nome", evento.getNome());
        v.put("data", evento.getData());
        v.put("local", evento.getLocal());
        v.put("imagem", evento.getImagem());
        v.put("lista_artistas", evento.getListaArtistas());
        v.put("interessados", evento.getInteressados());
        return db.insert("eventos", null, v);
    }

    public List<Evento> obterTodosEventos() {
        List<Evento> lista = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor c = db.rawQuery("SELECT * FROM eventos", null);
        if (c.moveToFirst()) {
            do {
                lista.add(new Evento(
                    c.getInt(0), c.getString(1), c.getString(2),
                    c.getString(3), c.getString(4), c.getString(5),
                    c.getInt(6)
                ));
            } while (c.moveToNext());
        }
        c.close();
        return lista;
    }

    // --- MÉTODOS DE FEED ---
    public boolean inserirPost(String vulgo, String texto, String data) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues v = new ContentValues();
        v.put("usuario_vulgo", vulgo);
        v.put("texto", texto);
        v.put("data_post", data);
        long res = db.insert("feed", null, v);
        db.close();
        return res != -1;
    }

    public Cursor obterFeed() {
        return getReadableDatabase().rawQuery("SELECT * FROM feed ORDER BY id DESC", null);
    }
}