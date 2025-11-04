package com.example.mensajesllamadared;


import android.net.Uri;
import android.os.Bundle;
import android.app.Activity;
import android.content.ContentResolver;
import android.content.Intent;
import android.database.Cursor;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import android.provider.CallLog.Calls;

public class MainActivity extends Activity {
	private Button btnLlamadas;
	private Button btnMensajes;
	private TextView txtResultados;
	
	@Override
	protected void onCreate(Bundle savedInstanceState) {
		super.onCreate(savedInstanceState);
		setContentView(R.layout.activity_main);
		
		txtResultados = (TextView)findViewById(R.id.TxtResultados);
        
		btnLlamadas = (Button)findViewById(R.id.BtnLlamadas);
		/*boton llamadas*/
		btnLlamadas.setOnClickListener(new OnClickListener() {
			
			@Override
			public void onClick(View arg0) {

		        String[] projection = new String[] {
		                Calls.TYPE,
		                Calls.NUMBER };

		        Uri llamadasUri =  Calls.CONTENT_URI;

		        ContentResolver cr = getContentResolver();
		        
		        Cursor cur = cr.query(llamadasUri,
		                                 projection, //Columnas a devolver
		                                 null,       //Condiciónn de la query
		                                 null,       //Argumentos variables de la query
		                                 null);      //Orden de los resultados
		        
		        if (cur.moveToFirst()) 
		        {
		            int tipo;
		            String tipoLlamada = "";
		            String telefono;
		            
		            int colTipo = cur.getColumnIndex(Calls.TYPE); 
		            int colTelefono = cur.getColumnIndex(Calls.NUMBER);
		        
		            txtResultados.setText("");
		            
		            do 
		            {
		            	
		                tipo = cur.getInt(colTipo);
		                telefono = cur.getString(colTelefono);
		                
		                if(tipo == Calls.INCOMING_TYPE)
		                	tipoLlamada = "ENTRADA";
		                else if(tipo == Calls.OUTGOING_TYPE)
		                	tipoLlamada = "SALIDA";
		                else if(tipo == Calls.MISSED_TYPE)
		                	tipoLlamada = "PERDIDA";
		                
		                txtResultados.append(tipoLlamada + " - " + telefono + "\n");
		                
		            } while (cur.moveToNext());
		        }
			}
		});		
		
		btnMensajes = (Button)findViewById(R.id.BtnMensajes);
		/*boton mensajes*/
		btnMensajes.setOnClickListener(new OnClickListener() {
			
			@Override
			public void onClick(View v) {
				// TODO Auto-generated method stub
				//Toast.makeText(getApplicationContext(), "hola", Toast.LENGTH_LONG).show();
				Intent inten_frmsms= new Intent(MainActivity.this,FrmSMS.class);
				startActivity(inten_frmsms);
				
			}
		});
		
		
		
		
	}

		

}
