package co.edu.unipiloto.constraintlayout
import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity


class MainActivity : AppCompatActivity() {
    private var emailAddress: EditText? = null
    private var subject: EditText? = null
    private var message: EditText? = null
    private var btnSend: Button? = null
    private var btnGoToShipment: Button? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Referencias a los campos
        emailAddress = findViewById<EditText?>(R.id.email_address)
        subject = findViewById<EditText?>(R.id.subject)
        message = findViewById<EditText?>(R.id.message)
        btnSend = findViewById<Button?>(R.id.btnSend)
        btnGoToShipment = findViewById<Button?>(R.id.btnGoToShipment)

        // Acción del botón Send
        btnSend!!.setOnClickListener(object : View.OnClickListener {
            override fun onClick(v: View?) {
                val to = emailAddress!!.getText().toString()
                val subj = subject!!.getText().toString()
                val msg = message!!.getText().toString()

                val resumen = "To: " + to + "\nSubject: " + subj + "\nMessage: " + msg
                Toast.makeText(this@MainActivity, resumen, Toast.LENGTH_LONG).show()
            }
        })

        // Acción del botón para abrir ShipmentRequestActivity
        btnGoToShipment!!.setOnClickListener(object : View.OnClickListener {
            override fun onClick(v: View?) {
                val intent: Intent = Intent(this@MainActivity, ShipmentRequestActivity::class.java)
                startActivity(intent)
            }
        })
    }
}