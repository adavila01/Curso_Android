package com.example.notificaciones;

import android.os.Bundle;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.View.OnClickListener;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import android.app.Activity;


public class MainActivity extends Activity {

	@Override
	protected void onCreate(Bundle savedInstanceState) {
		super.onCreate(savedInstanceState);
		setContentView(R.layout.activity_main);
		Button btnToast = (Button)findViewById(R.id.btnToast);
		Button btnToastGravity = (Button)findViewById(R.id.btnToastGravity);
		Button btnToastLayout =  (Button)findViewById(R.id.btnToastLayout);
		
		//Toast por defecto
		btnToast.setOnClickListener(new OnClickListener() {
			@Override
			public void onClick(View arg0) {
				// TODO Auto-generated method stub
				Toast mi_toast = Toast.makeText( // Creamos el objeto mi_toast tipo Toast
						getApplicationContext(), // El contexto
						"Toast por defecto", // el mensaje  
						Toast.LENGTH_SHORT //la duración
						);
				mi_toast.show(); //Desplegamos el Toast
			}
		});
		
		//Toast Gravity
		btnToastGravity.setOnClickListener(new OnClickListener() {
			@Override
			public void onClick(View arg0) {
				Toast toast2 =
				Toast.makeText(getApplicationContext(),
				"Toast con gravity", Toast.LENGTH_SHORT);
				toast2.setGravity(Gravity.CENTER|Gravity.LEFT,0,0);
				toast2.show();
			}
		});
		
		// Toast Personalizado
		btnToastLayout.setOnClickListener(new OnClickListener() {
			@Override
			public void onClick(View arg0) {
				Toast toast3 = new Toast(getApplicationContext());
				/*
				 * El proceso que sigue es por que tost debe recibir un objeto de tipo view y para poder alcanzar y 
				 * manipular estos objetos hay que inflar el layout que solo se puede inflar en un objeto de ese tipo,
				 * luego crear un objeto view de ese inflater 
				 */
				LayoutInflater inflater = getLayoutInflater(); // Se crea una variable inflater de tipo LayoutInflater
				View layout = inflater.inflate( // se crea un objeto view asignandole el layout que se acaba de inflar
						R.layout.toast_layout, // El archivo xml layout a inflar 
						(ViewGroup) findViewById(R.id.lytLayout) // El id del layout 
				);
				// Se crea una referencia al view txtMensaje que ahora se puede alcanzar desde el objeto layout
				TextView txtMsg = (TextView)layout.findViewById(R.id.txtMensaje);
				txtMsg.setText("Toast Personalizado");
				toast3.setDuration(Toast.LENGTH_SHORT);
				toast3.setView(layout);
				toast3.show();
			}
			});
		
		
	}
}
