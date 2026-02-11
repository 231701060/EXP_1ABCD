package com.example.myapplication

import android.graphics.Color
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private var count = 1
    private var isBigText = false
    private var isBgChanged = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val layout = findViewById<LinearLayout>(R.id.main)

        val btnBg = findViewById<Button>(R.id.buttonBg)
        val btnInc = findViewById<Button>(R.id.buttonInc)
        val btnDec = findViewById<Button>(R.id.buttonDec)
        val btnSize = findViewById<Button>(R.id.buttonSize)
        val tvCount = findViewById<TextView>(R.id.textView)

        val etWeight = findViewById<EditText>(R.id.etWeight)
        val etHeight = findViewById<EditText>(R.id.etHeight)
        val btnBMI = findViewById<Button>(R.id.btnBMI)
        val tvBmiResult = findViewById<TextView>(R.id.tvBmiResult)

        val etCelsius = findViewById<EditText>(R.id.etCelsius)
        val btnConvert = findViewById<Button>(R.id.btnConvert)
        val tvTempResult = findViewById<TextView>(R.id.tvTempResult)

        btnBg.setOnClickListener {
            layout.setBackgroundColor(if (isBgChanged) Color.WHITE else Color.CYAN)
            isBgChanged = !isBgChanged
        }

        btnInc.setOnClickListener {
            count++
            tvCount.text = count.toString()
        }

        btnDec.setOnClickListener {
            if (count > 0) {
                count--
                tvCount.text = count.toString()
            }
        }

        btnSize.setOnClickListener {
            tvCount.textSize = if (isBigText) 24f else 36f
            isBigText = !isBigText
        }

        btnBMI.setOnClickListener {
            val w = etWeight.text.toString()
            val h = etHeight.text.toString()

            if (w.isNotEmpty() && h.isNotEmpty()) {
                val bmi = w.toFloat() / (h.toFloat() * h.toFloat())
                tvBmiResult.text = "BMI: %.2f".format(bmi)
                Toast.makeText(this, "BMI Calculated Successfully", Toast.LENGTH_SHORT).show()
            }
        }

        btnConvert.setOnClickListener {
            val c = etCelsius.text.toString()

            if (c.isNotEmpty()) {
                val f = (c.toFloat() * 9 / 5) + 32
                tvTempResult.text = "Temperature: %.2f °F".format(f)
                Toast.makeText(this, "Temperature Converted Successfully", Toast.LENGTH_SHORT).show()
            }
        }
    }
}
