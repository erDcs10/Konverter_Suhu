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

class Reamur2Fahrenheit : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_reamur2_fahrenheit)

        val buttonConvertReamur2Fahrenheit: Button =
            findViewById<Button>(R.id.buttonConvertReamur2Fahrenheit)
        val editTextInputReamur2Fahrenheit: EditText =
            findViewById<EditText>(R.id.editTextInputReamur2Fahrenheit)
        val textViewResultReamur2Fahrenheit: TextView =
            findViewById<TextView>(R.id.textViewResultReamur2Fahrenheit)
        val textViewNoteHasilReamur2Fahrenheit: TextView =
            findViewById<TextView>(R.id.textViewNoteHasilReamur2Fahrenheit)

        buttonConvertReamur2Fahrenheit.setOnClickListener {
            val inputString: String = editTextInputReamur2Fahrenheit.text.toString()
            val inputDouble: Double? = inputString.toDoubleOrNull()

            if (inputDouble == null) {
                Toast.makeText(this, "Invalid input", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            } else {
                val resultInFahrenheit = convertReamur2Fahrenheit(inputDouble ?: 0.0)
                if (resultInFahrenheit % 1 == 0.0 || inputDouble % 1 == 0.0) {
                    val roundedResult = resultInFahrenheit.toInt()
                    val roundedInput = inputDouble.toInt()
                    textViewResultReamur2Fahrenheit.text = "$roundedResult °F"
                    textViewNoteHasilReamur2Fahrenheit.text =
                        "Jadi, $roundedInput °R sama dengan $roundedResult °F"
                } else {
                    val roundedResult = String.format("%.2f", resultInFahrenheit)
                    textViewNoteHasilReamur2Fahrenheit.text =
                        "Jadi, $inputDouble °R sama dengan $roundedResult °F"
                    textViewResultReamur2Fahrenheit.text = "$roundedResult °F"
                }
            }
        }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }

    fun convertReamur2Fahrenheit(inputTemperature: Double): Double{
        val result: Double = ((inputTemperature * 9/4)) + 32
        return result
    }
}