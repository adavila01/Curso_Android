package com.example.basededatos;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteDatabase.CursorFactory;
import android.database.sqlite.SQLiteOpenHelper;

public class UsuariosSQLiteHelper extends SQLiteOpenHelper {
	//Sentencia SQL para crear la tabla de Usuarios
	String sqlCreate = "CREATE TABLE Usuarios (codigo INTEGER, nombre TEXT)";

	public UsuariosSQLiteHelper(Context context, String name,
			CursorFactory factory, int version) {
		super(context, name, factory, version);
		// TODO Auto-generated constructor stub
	}

	@Override
	public void onCreate(SQLiteDatabase db) {
		// TODO Auto-generated method stub
		//Se ejecuta la sentencia SQL de creación de la tabla
		db.execSQL(sqlCreate);		
		
	}

	@Override
	public void onUpgrade(SQLiteDatabase db, int versionAnterior, int versionNueva) {
		// TODO Auto-generated method stub
		//NOTA: Por simplicidad del ejemplo aquí utilizamos directamente
		//la opción de eliminar la tabla anterior y crearla de nuevo
		//vacía con el nuevo formato.
		//Sin embargo lo normal será que haya que migrar datos de la
		//tabla antigua a la nueva, por lo que este método debería
		//ser más elaborado.
		//Se elimina la versión anterior de la tabla
		db.execSQL("DROP TABLE IF EXISTS Usuarios");
		//Se crea la nueva vers
		db.execSQL(sqlCreate);
		
	}
}
