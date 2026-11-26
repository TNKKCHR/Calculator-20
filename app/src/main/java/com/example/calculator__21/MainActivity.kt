package com.example.calculator__21

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {

    private lateinit var tvDisplay: TextView //แสดงตัวเลข/แสดงผลลัพธ์
    private var current = "" //ค่าปัจจุบันที่กำลังพิมพ์
    private var operator = "" //เครื่องหมายที่เราเลือก (+,-<*</)
    private var firtNumber = 0.0 //ตัวเลขแรก
    private var secondNumber = 0.0 //ตัวเลขตัวที่ 2
    private var result = 0.0
    private var isNewOperation = true

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        tvDisplay = findViewById(R.id.tvDisplay)

        val numberButton = listOf(
            R.id.btn0,
            R.id.btn1,
            R.id.btn2,
            R.id.btn3,
            R.id.btn4,
            R.id.btn5,
            R.id.btn6,
            R.id.btn7,
            R.id.btn8,
            R.id.btn9
        )
        for (id in numberButton) {
            findViewById<Button>(id).setOnClickListener {
            numberClicked((it as Button).text.toString())
            }
        }


        //ปุ่มเครื่องหมายพื้นฐาน
        findViewById<Button>(R.id.btnAdd).setOnClickListener { operatorClicked("+") }
        findViewById<Button>(R.id.btnSub).setOnClickListener { operatorClicked("-") }
        findViewById<Button>(R.id.btnMul).setOnClickListener { operatorClicked("*") }
        findViewById<Button>(R.id.btnDiv).setOnClickListener { operatorClicked("/") }
        findViewById<Button>(R.id.btnMod).setOnClickListener { operatorClicked("%") }

        //ปุ่มเครื่องหมายพิเศษ
        findViewById<Button>(R.id.btnEquals).setOnClickListener { calculateResult() }
        findViewById<Button>(R.id.btnClear).setOnClickListener { clearAll() }
        findViewById<Button>(R.id.btnDot).setOnClickListener { addDot() }
        findViewById<Button>(R.id.btnPlusMinus).setOnClickListener { toggleSign() }
        findViewById<Button>(R.id.btnDelete).setOnClickListener { backSpace() }
    }

    //เมื่อกดปุ่มตัวเลข
    private fun numberClicked(value: String) {
        if (isNewOperation) { //ถ้าเป็นการเริ่มใหม่ ให้ทำการล้างหน้าจอก่อน
            tvDisplay.text = ""
            isNewOperation = false
        }
        current += value //เพิ่มค่าตัวเลขที่ต่อท้าย
        tvDisplay.text = current //ให้แสดงค่าบนหน้าจอ
    }

    //เมื่อกดเครื่องหมาย
    private fun operatorClicked(op: String) {
        if (current.isNotEmpty()) { //ต้องมีตัวเลขก่อน ถึงจะเลือกเครื่องหมายได้
            firtNumber = current.toDouble()
            operator = op
            current = "" //เคลียร์หน้าจอเพื่อรอรับตัวเลขถัดไป
        }
    }

    //เมื่อกดปุ่ม เท่ากับ (คำนวณ)
    private fun calculateResult() {
        if (current.isNotEmpty()) {
            secondNumber = current.toDouble()
            result = when (operator) {
                "+" -> firtNumber + secondNumber
                "-" -> firtNumber - secondNumber
                "*" -> firtNumber * secondNumber
                "%" -> firtNumber % secondNumber
                "/" -> if (secondNumber != 0.0) firtNumber / secondNumber else Double.NaN
                else -> 0.0

            }
            //ถ้าหารด้วย 0 แสดงข้อความว่า Error
            tvDisplay.text = if (result.isNaN()) "This asshole is incredibly stupid." else result.toString()
            current = result.toString()
            isNewOperation = true
        }
    }
    private fun clearAll(){
        current = ""
        operator = ""
        firtNumber = 0.0
        secondNumber = 0.0
        result = 0.0
        tvDisplay.text = "0"
        isNewOperation = true
    }
    //เพิ่มจุดทศนิยมในชุดตัวเลข
    private fun addDot(){
        if (!current.contains(".")){
            if(current.isEmpty()) current = "0"
            current += "."
            tvDisplay.text = current
        }
    }
    //ปุ่มเปลียนเครื่องหมาย (+) -> (-) -> (+)
    private fun toggleSign(){
        if(current.isNotEmpty() && current != "0"){
            current = if (current.startsWith("-")){
                current.substring(1)
            }else{
                "-$current"
            }
            tvDisplay.text = current
        }
    }
    //ปุ่มลบที่ละตัว
    private fun backSpace(){
        if (isNewOperation) return //ถ้าจอกำลังแสดงผลลัพธ์อยู่ จะไม่ให้ทำการลบทีละตัว

        if (current.isNotEmpty()){
            current = current.dropLast(1) //ตัดตัวสุดท้ายออก ทีละ 1 ตัว
            if (current == "-" || current.isEmpty()){
                current = ""
                tvDisplay.text = "0"
            }else{
                tvDisplay.text = current
            }
        }
    }

}