package com.example.appparcial;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class DBHelper extends SQLiteOpenHelper {

    private static final String DB_NAME = "appmovil.db";
    // ⬆️ Aumentamos la versión para recrear la BD con la nueva columna "usuario"
    private static final int DB_VERSION = 2;

    public DBHelper(Context context) {
        super(context, DB_NAME, null, DB_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        // Tabla de usuarios
        db.execSQL("CREATE TABLE usuarios (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "usuario TEXT, " +
                "password TEXT)");

        // Usuario por defecto
        db.execSQL("INSERT INTO usuarios (usuario, password) VALUES ('admin', '1234')");

        // Tabla de registros (agregamos columna 'usuario')
        db.execSQL("CREATE TABLE registros (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "texto TEXT, " +
                "usuario TEXT)");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS usuarios");
        db.execSQL("DROP TABLE IF EXISTS registros");
        onCreate(db);
    }

    // ✅ Verifica si el usuario existe
    public boolean verificarUsuario(String usuario, String password) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery(
                "SELECT * FROM usuarios WHERE usuario=? AND password=?",
                new String[]{usuario, password}
        );
        boolean existe = cursor.getCount() > 0;
        cursor.close();
        db.close();
        return existe;
    }

    // ✅ Inserta un registro vinculado al usuario activo
    public void insertarRegistro(String texto, String usuario) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("texto", texto);
        values.put("usuario", usuario);
        db.insert("registros", null, values);
        db.close();
    }

    // ✅ Devuelve solo los registros del usuario logueado
    public String obtenerRegistros(String usuario) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery(
                "SELECT texto FROM registros WHERE usuario=?",
                new String[]{usuario}
        );

        StringBuilder builder = new StringBuilder();
        if (cursor.moveToFirst()) {
            do {
                builder.append("- ").append(cursor.getString(0)).append("\n");
            } while (cursor.moveToNext());
        } else {
            builder.append("No hay registros guardados para este usuario.");
        }

        cursor.close();
        db.close();
        return builder.toString();
    }
}
