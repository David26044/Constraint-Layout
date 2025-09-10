package co.edu.unipiloto.constraintlayout
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity


class ShipmentRequestActivity : AppCompatActivity() {
    private var senderName: EditText? = null
    private var destinationAddress: EditText? = null
    private var phone: EditText? = null
    private var packageDescription: EditText? = null
    private var btnRegister: Button? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_shipment_request)

        // Referencias a los campos
        senderName = findViewById<EditText?>(R.id.sender_name)
        destinationAddress = findViewById<EditText?>(R.id.destination_address)
        phone = findViewById<EditText?>(R.id.phone)
        packageDescription = findViewById<EditText?>(R.id.package_description)
        btnRegister = findViewById<Button?>(R.id.btnRegister)

        // Acción del botón
        btnRegister!!.setOnClickListener(object : View.OnClickListener {
            override fun onClick(v: View?) {
                val remitente = senderName!!.getText().toString()
                val destino = destinationAddress!!.getText().toString()
                val telefono = phone!!.getText().toString()
                val descripcion = packageDescription!!.getText().toString()

                val resumen = "Remitente: " + remitente +
                        "\nDestino: " + destino +
                        "\nTeléfono: " + telefono +
                        "\nDescripción: " + descripcion

                Toast.makeText(this@ShipmentRequestActivity, resumen, Toast.LENGTH_LONG).show()
            }
        })
    }
}
