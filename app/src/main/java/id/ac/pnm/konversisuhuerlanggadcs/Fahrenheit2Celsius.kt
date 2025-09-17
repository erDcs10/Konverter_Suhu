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

class Fahrenheit2Celsius : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_fahrenheit2_celsius)

        val buttonConvertFahrenheit2Celsius: Button =
            findViewById<Button>(R.id.buttonConvertFahrenheit2Celsius)

        val editTextInputFahrenheit2Celsius: EditText =
            findViewById<EditText>(R.id.editTextInputFahrenheit2Celsius)

        val textViewResultFahrenheit2Celsius: TextView =
            findViewById<TextView>(R.id.textViewResultFahrenheit2Celsius)

        val textViewNoteFahrenheit2Celsius: TextView =
            findViewById<TextView>(R.id.textViewNoteHasilFahrenheit2Celsius)

        buttonConvertFahrenheit2Celsius.setOnClickListener {
            val inputString: String = editTextInputFahrenheit2Celsius.text.toString()
            val inputDouble: Double? = inputString.toDoubleOrNull()

            if (inputDouble == null) {
                Toast.makeText(this, "Invalid input", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            } else {
                val resultInFahrenheit = convertFahrenheit2Celcius(inputDouble ?: 0.0)
                if (resultInFahrenheit % 1 == 0.0 || inputDouble % 1 == 0.0) {
                    val roundedResult = resultInFahrenheit.toInt()
                    val roundedInput = inputDouble.toInt()
                    textViewResultFahrenheit2Celsius.text = "$roundedResult °C"
                    textViewNoteFahrenheit2Celsius.text =
                        "Jadi, $roundedInput °F sama dengan $roundedResult °C"
                } else {
                    val roundedResult = String.format("%.2f", resultInFahrenheit)
                    textViewNoteFahrenheit2Celsius.text =
                        "Jadi, $inputDouble °F sama dengan $roundedResult °C"
                    textViewResultFahrenheit2Celsius.text = "$roundedResult °C"
                }
            }
        }


        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }


    fun convertFahrenheit2Celcius(inputTemperature: Double): Double{
        val result: Double = ((inputTemperature - 32)) * 5/9
        return result
    }

}