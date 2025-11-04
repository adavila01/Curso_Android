package com.example.cp;


import android.net.Uri;
import android.os.Bundle;
import android.provider.BaseColumns;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.Button;
import android.widget.TextView;
import android.app.Activity;
import android.content.ContentResolver;
import android.content.ContentValues;
import android.database.Cursor;


public class MainActivity extends Activity implements OnClickListener{

	//Definición del CONTENT_URI
	private static final String uri = 
		"content://com.example.contentproviders.ejemplo/clientes";
	
	public static final Uri CONTENT_URI = Uri.parse(uri);
	
	//Clase interna para declarar las constantes de columna
	public static final class Clientes implements BaseColumns {
		private Clientes() {}
	
		//Nombres de columnas
		public static final String COL_NOMBRE = "nombre";
		public static final String COL_TELEFONO = "telefono";
		public static final String COL_EMAIL = "email";
	}

	private Button btnInsertar;
	private Button btnConsultar;
	private Button btnEliminar;
	private TextView txtResultados;
	
    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        
        //Referencias a los controles
        txtResultados = (TextView)findViewById(R.id.TxtResultados);
        btnConsultar = (Button)findViewById(R.id.BtnConsultar);
        btnConsultar.setOnClickListener(this);
        btnInsertar = (Button)findViewById(R.id.BtnInsertar);
        btnInsertar.setOnClickListener(this);
        btnEliminar = (Button)findViewById(R.id.BtnEliminar);
        btnEliminar.setOnClickListener(this);
        
    }

	@Override
	public void onClick(View v) {
		// TODO Auto-generated method stub
		
		//Columnas de la tabla a recuperar
		String[] projection = new String[] {
				Clientes._ID,
		        Clientes.COL_NOMBRE,
		        Clientes.COL_TELEFONO,
		        Clientes.COL_EMAIL };
		
		Uri clientesUri =  CONTENT_URI;
		
		ContentResolver cr = getContentResolver();
		
		//Identifico al botón
		switch (v.getId()) {

		case R.id.BtnConsultar:
		break;

		case R.id.BtnInsertar:
			ContentValues values = new ContentValues();
			values.put(Clientes.COL_NOMBRE, "ClienteN");
			values.put(Clientes.COL_TELEFONO, "999111222");
			values.put(Clientes.COL_EMAIL, "nuevo@email.com");

			//ContentResolver cr = getContentResolver();	
			cr.insert(CONTENT_URI, values);
		break;

		case R.id.BtnEliminar:
			//ContentResolver cr = getContentResolver();
			cr.delete(CONTENT_URI, Clientes.COL_NOMBRE + " = 'ClienteN'", null);
		break;
		}
		
		//Hacemos la consulta
		Cursor cur = cr.query(clientesUri,
		                         projection, //Columnas a devolver
		                         null,       //Condición de la query
		                         null,       //Argumentos variables de la query
		                         null);      //Orden de los resultados
		
		if (cur.moveToFirst()) 
		{
		    String nombre; 
		    String telefono;
		    String email;
		    
		    int colNombre = cur.getColumnIndex(Clientes.COL_NOMBRE); 
		    int colTelefono = cur.getColumnIndex(Clientes.COL_TELEFONO);
		    int colEmail = cur.getColumnIndex(Clientes.COL_EMAIL);
		
		    txtResultados.setText("");
		    
		    do 
		    {
		    	
		        nombre = cur.getString(colNombre);
		        telefono = cur.getString(colTelefono);
		        email = cur.getString(colEmail);
		        
		        txtResultados.append(nombre + " - " + telefono + " - " + email + "\n");
		        
		    } while (cur.moveToNext());
		}	
		
	} 
}