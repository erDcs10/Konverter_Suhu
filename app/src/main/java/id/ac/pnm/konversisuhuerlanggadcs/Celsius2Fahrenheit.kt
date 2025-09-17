package id.ac.pnm.konversisuhuerlanggadcs

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat


class Celsius2Fahrenheit : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_celsius2_fahrenheit)

        val buttonConvertCelcius2Fahrenheit: Button =
            findViewById<Button>(R.id.buttonConvertReamur2Fahrenheit)

        val editTextInputCelsius2Fahrenheit: EditText =
            findViewById<EditText>(R.id.editTextInputReamur2Fahrenheit)

        val textViewResultCelsius2Fahrenheit: TextView =
            findViewById<TextView>(R.id.textViewResultCelsius2Fahrenheit)

        val textViewNoteHasil: TextView =
            findViewById<TextView>(R.id.textViewNoteHasil)

        buttonConvertCelcius2Fahrenheit.setOnClickListener {

            val inputString: String = editTextInputCelsius2Fahrenheit.text.toString()
            val inputDouble: Double? = inputString.toDoubleOrNull()

            if (inputDouble == null) {
                Toast.makeText(this, "Invalid input", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            } else {
                val resultInFahrenheit = convertCelcius2Fahrenheit(inputDouble ?: 0.0)
                if (resultInFahrenheit % 1 == 0.0 || inputDouble % 1 == 0.0) {
                    val roundedResult = resultInFahrenheit.toInt()
                    val roundedInput = inputDouble.toInt()
                    textViewResultCelsius2Fahrenheit.text = "$roundedResult °F"
                    textViewNoteHasil.text = "Jadi, $roundedInput °C sama dengan $roundedResult °F"
                } else {
                    val roundedResult = String.format("%.2f", resultInFahrenheit)
                    textViewNoteHasil.text = "Jadi, $inputDouble °C sama dengan $roundedResult °F"
                    textViewResultCelsius2Fahrenheit.text = "$roundedResult °F"
                }
            }


        }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }

    fun convertCelcius2Fahrenheit(inputTemperature:Double): Double{
        val result: Double = ((inputTemperature * 9/5)) +32
        return result;
    }
}