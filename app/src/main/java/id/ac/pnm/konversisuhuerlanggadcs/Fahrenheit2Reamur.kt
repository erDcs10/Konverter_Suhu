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

class Fahrenheit2Reamur : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_fahrenheit2_reamur)


        val buttonConvertFahrenheit2Reamur: Button =
            findViewById<Button>(R.id.buttonConvertFahrenheit2Reamur)

        val editTextInputFahrenheit2Reamur: EditText =
            findViewById<EditText>(R.id.editTextInputFahrenheit2Reamur)

        val textViewResultFahrenheit2Reamur: TextView =
            findViewById<TextView>(R.id.textViewResultFahrenheit2Reamur)

        val textViewNoteFahrenheit2Reamur: TextView =
            findViewById<TextView>(R.id.textViewNoteHasilFahrenheit2Reamur)

        buttonConvertFahrenheit2Reamur.setOnClickListener {
            val inputString: String = editTextInputFahrenheit2Reamur.text.toString()
            val inputDouble: Double? = inputString.toDoubleOrNull()

            if (inputDouble == null) {
                Toast.makeText(this, "Invalid input", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            } else {
                val resultInFahrenheit = convertFahrenheit2Reamur(inputDouble ?: 0.0)
                if (resultInFahrenheit % 1 == 0.0 || inputDouble % 1 == 0.0) {
                    val roundedResult = resultInFahrenheit.toInt()
                    val roundedInput = inputDouble.toInt()
                    textViewResultFahrenheit2Reamur.text = "$roundedResult °R"
                    textViewNoteFahrenheit2Reamur.text =
                        "Jadi, $roundedInput °F sama dengan $roundedResult °R"
                } else {
                    val roundedResult = String.format("%.2f", resultInFahrenheit)
                    textViewNoteFahrenheit2Reamur.text =
                        "Jadi, $inputDouble °F sama dengan $roundedResult °R"
                    textViewResultFahrenheit2Reamur.text = "$roundedResult °R"
                }
            }

        }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }

    fun convertFahrenheit2Reamur(inputTemperature: Double): Double{
        val result: Double = ((inputTemperature - 32)) * 4/9
        return result;
    }

}