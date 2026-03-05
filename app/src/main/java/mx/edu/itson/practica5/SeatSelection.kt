package mx.edu.itson.practica5

import Cliente
import Pelicula
import android.os.Bundle
import android.widget.Button
import android.widget.CheckBox
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class SeatSelection : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_seat_selection)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val title: TextView = findViewById(R.id.titleSeats)
        var posMovie = -1
        var type = ""

        val bundle = intent.extras

        if (bundle != null) {
            title.setText(bundle.getString("titulo"))
            posMovie = bundle.getInt("id")
            type = bundle.getString("type") ?: ""
        }

        val pelicula: Pelicula? = if (type == "movie") {
            catalogo.peliculas[posMovie]
        } else {
            catalogo.series[posMovie]
        }

        val confirm: Button = findViewById(R.id.confirm)
        val seats = ArrayList<CheckBox>()
        for (i in 1..20) {
            val id = resources.getIdentifier("s$i", "id", packageName)
            val cb = findViewById<CheckBox>(id)
            seats.add(cb)
        }

        pelicula?.let { p ->
            for (cliente in p.seats) {
                seats[cliente.asiento - 1].isEnabled = false
                seats[cliente.asiento - 1].isChecked = true
            }
        }

        confirm.setOnClickListener {
            pelicula?.let { p ->
                for (i in 0 until seats.size) {
                    if (seats[i].isChecked && seats[i].isEnabled) {
                        p.seats.add(Cliente("Reserva", "Pago", i + 1))
                    }
                }
                Toast.makeText(this, "Enjoy the movie! :D", Toast.LENGTH_LONG).show()
                finish()
            }
        }
    }
}