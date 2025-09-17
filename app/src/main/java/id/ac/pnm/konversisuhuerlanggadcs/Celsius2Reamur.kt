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

class Celsius2Reamur : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_celsius2_reamur)

        val buttonConvertCelcius2Reamur: Button =
            findViewById<Button>(R.id.buttonConvertCelcius2Reamur)

        val editTextInputCelsius2Reamur: EditText =
            findViewById<EditText>(R.id.editTextInputCelsius2Reamur)

        val textViewResultCelsius2Reamur: TextView =
            findViewById<TextView>(R.id.textViewResultCelsius2Reamur)

        val textViewNoteHasilCelsius2Reamur: TextView=
            findViewById<TextView>(R.id.textViewNoteHasilCelsius2Reamur)


        buttonConvertCelcius2Reamur.setOnClickListener {

            val inputString: String = editTextInputCelsius2Reamur.text.toString()
            val inputDouble: Double? = inputString.toDoubleOrNull()

            if (inputDouble == null) {
                Toast.makeText(this, "Invalid input", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            } else {
                val resultInFahrenheit = convertCelcius2Reamur(inputDouble ?: 0.0)
                if (resultInFahrenheit % 1 == 0.0 || inputDouble % 1 == 0.0) {
                    val roundedResult = resultInFahrenheit.toInt()
                    val roundedInput = inputDouble.toInt()
                    textViewResultCelsius2Reamur.text = "$roundedResult °R"
                    textViewNoteHasilCelsius2Reamur.text = "Jadi, $roundedInput °C sama dengan $roundedResult °R"
                } else {
                    val roundedResult = String.format("%.2f", resultInFahrenheit)
                    textViewNoteHasilCelsius2Reamur.text = "Jadi, $inputDouble °C sama dengan $roundedResult °R"
                    textViewResultCelsius2Reamur.text = "$roundedResult °R"
                }
            }

        }


        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }

    fun convertCelcius2Reamur(inputTemperature: Double): Double{
        val result: Double = inputTemperature * 4/5
        return result;
    }

}