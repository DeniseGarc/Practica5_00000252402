package mx.edu.itson.practica5

import Pelicula
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class detalle_pelicula : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_detalle_pelicula)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val iv_pelicula_image: ImageView = findViewById(R.id.iv_pelicula_imagen)
        val tv_nombre_pelicula: TextView = findViewById(R.id.tv_nombre_pelicula)
        val tv_pelicula_desc: TextView = findViewById(R.id.tv_pelicula_desc)
        val seatsLeft: TextView = findViewById(R.id.seatLeft)
        val buyTickets: Button = findViewById(R.id.buyTickets)

        val bundle = intent.extras
        if (bundle != null) {
            iv_pelicula_image.setImageResource(bundle.getInt("header"))
            tv_nombre_pelicula.setText(bundle.getString("titulo"))
            tv_pelicula_desc.setText(bundle.getString("sinopsis"))
            val pos = bundle.getInt("pos")
            val type = bundle.getString("type")

            val pelicula: Pelicula? = if (type == "movie") {
                catalogo.peliculas[pos]
            } else {
                catalogo.series[pos]
            }

            pelicula?.let {
                val available = 20 - it.seats.size
                seatsLeft.setText("$available seats available")
            }
        }

        buyTickets.setOnClickListener {
            val intent = Intent(this, SeatSelection::class.java)
            intent.putExtra("id", bundle?.getInt("pos"))
            intent.putExtra("type", bundle?.getString("type"))
            intent.putExtra("titulo", tv_nombre_pelicula.text.toString())
            startActivity(intent)
        }
    }

    override fun onRestart() {
        super.onRestart()
        val seatsLeft: TextView = findViewById(R.id.seatLeft)
        val bundle = intent.extras
        if (bundle != null) {
            val pos = bundle.getInt("pos")
            val type = bundle.getString("type")
            val pelicula: Pelicula? = if (type == "movie") {
                catalogo.peliculas[pos]
            } else {
                catalogo.series[pos]
            }
            pelicula?.let {
                val available = 20 - it.seats.size
                seatsLeft.setText("$available seats available")
            }
        }
    }
}