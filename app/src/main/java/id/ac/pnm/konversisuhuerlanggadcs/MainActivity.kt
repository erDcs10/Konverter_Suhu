package id.ac.pnm.konversisuhuerlanggadcs

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        //SET VARIABLE FOR ALL BUTTON
        val buttonCelcius2Fahrenheit: Button = 
            findViewById<Button>(R.id.buttonConvertReamur2Fahrenheit)

        val buttonCelcius2Reamur: Button =
            findViewById<Button>(R.id.buttonCelcius2Reamur)

        val buttonFahrenheit2Celcius: Button =
            findViewById<Button>(R.id.buttonFahrenheit2Celcius)

        val buttonFahrenheit2Reamur: Button =
            findViewById<Button>(R.id.buttonFahrenheit2Reamur)

        val buttonReamur2Celcius: Button =
            findViewById<Button>(R.id.buttonReamur2Celcius)

        val buttonReamur2Fahrenheit: Button =
            findViewById<Button>(R.id.buttonReamur2Fahrenheit)


        //LISTEN ON CLICK
        buttonCelcius2Fahrenheit.setOnClickListener {

            val intent = Intent(this, Celsius2Fahrenheit::class.java)
            startActivity(intent)

        }

        buttonCelcius2Reamur.setOnClickListener {
            val intent = Intent(this, Celsius2Reamur::class.java)
            startActivity(intent)

        }

        buttonFahrenheit2Celcius.setOnClickListener {
            val intent = Intent(this, Fahrenheit2Celsius::class.java)
            startActivity(intent)

        }

        buttonFahrenheit2Reamur.setOnClickListener {
            val intent = Intent(this, Fahrenheit2Reamur::class.java)
            startActivity(intent)

        }

        buttonReamur2Celcius.setOnClickListener {
            val intent = Intent(this, Reamur2Celsius::class.java)
            startActivity(intent)

        }

        buttonReamur2Fahrenheit.setOnClickListener {
            val intent = Intent(this, Reamur2Fahrenheit::class.java)
            startActivity(intent)

        }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }

    /*
    Celcius -> Fahrenheit
    Celcius -> Reamur
    Fahrenheit -> Celcius °C = (°F - 32) x 5/9
    Fahrenheit -> Reamur °R = 4/9 (°F - 32)
    Reamur -> Celcius °C = (5/4) × °R
    Reamur -> Fahrenheit °R = (9/4)R + 32
    Source Code, Penjelasan Code, ScreenShot Code
     */













}