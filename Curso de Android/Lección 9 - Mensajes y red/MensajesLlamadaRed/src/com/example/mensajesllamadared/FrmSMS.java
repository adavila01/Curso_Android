package com.example.mensajesllamadared;

import android.app.Activity;
import android.os.Bundle;
import android.telephony.SmsManager;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.Button;
import android.widget.EditText;

public class FrmSMS extends Activity {
	Button btnEnviar;
	
	
	@Override
	protected void onCreate(Bundle savedInstanceState){
		super.onCreate(savedInstanceState);
		setContentView(R.layout.activity_sms);
		btnEnviar=(Button)findViewById(R.id.btnEnviar);
		/*Programacion boton enviar*/
		btnEnviar.setOnClickListener(new OnClickListener() {
			EditText edtTelefono = (EditText)findViewById(R.id.edtTelenono);
			EditText edtMensaje = (EditText)findViewById(R.id.edtMensaje);
			
			@Override
			public void onClick(View arg0) {
				// TODO Auto-generated method stub
				SmsManager sms = SmsManager.getDefault();
				sms.sendTextMessage(
						edtTelefono.getText().toString(), //Número Telefónico  
						null, //scAddress: Servicio central de mensajes deje null
						edtMensaje.getText().toString()+System.currentTimeMillis(), // El mensaje 
						null, // PendinInten: dejar nulo, se explica en las diapositivas
						null // Inten, dejar nulo, se explica en las diapositivas
						);
			}
		});
		
	}
}