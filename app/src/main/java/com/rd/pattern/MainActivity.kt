package com.rd.pattern

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    lateinit var etNumber: EditText
    lateinit var btnGenerate: Button
    lateinit var tvPattern: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        etNumber = findViewById(R.id.etNumber)
        btnGenerate = findViewById(R.id.btnGenerate)
        tvPattern = findViewById(R.id.tvPattern)


        btnGenerate.setOnClickListener {
            val n = etNumber.text.toString().toIntOrNull()
            if (n == null || n <= 0) {
                tvPattern.text = "Please enter valid number"
                return@setOnClickListener
            }
            tvPattern.text = swappedDiamond(n)
        }
    }

    fun generatePattern(n: Int): String {
        var pattern = ""
        for (i in 1..n) {          // rows
            for (j in 1..i) {      // stars
                pattern += "*"
            }
            pattern += "\n"
        }
        return pattern
    }
    fun generateNumber(n: Int): String {
        var pattern = ""
        for (i in 1..n) {
            for (j in 1..i) {
                pattern += j
            }
            pattern += "\n"
        }
        return pattern
    }
    fun generateReverse(n: Int): String {
        var pattern = ""
        for (i in n downTo 1) {
            for (j in 1..i) {
                pattern += "*"
            }
            pattern += "\n"
        }
        return pattern
    }
//    fun pyramid(n: Int): String {
//        var p = ""
//        for (i in 1..n) {
//            for (space in 1..(n - i)) {
//                p += " "
//            }
//            for (star in 1..(2*i - 1)) {
//                p += "*"
//            }
//            p += "\n"
//        }
//        return p
//    }
    fun pyramid(n: Int): String {
        var p = ""
        for (i in 1..n) {
            // 1️⃣ Left Spaces
            for (s in 1..(n - i)) {
                p += " "
            }
            // 2️⃣ Left Stars
            for (ls in 1..i) {
                p += "*"
            }
            // 3️⃣ Right Stars
            for (rs in 1 until i) {
                p += "*"
            }
            p += "\n"
        }
        return p
    }
    fun diamond(n: Int): String {
        var p = ""
        // Upper part
        for (i in 1..n) {
            for (space in 1..(n - i)) {
                p += " "
            }
            for (left in 1..i) {
                p += "*"
            }
            for (right in 1 until i) {
                p += "*"
            }
            p += "\n"
        }

        // Lower part
        for (i in n - 1 downTo 1) {
            for (space in 1..(n - i)) {
                p += " "
            }
            for (left in 1..i) {
                p += "*"
            }
            for (right in 1 until i) {
                p += "*"
            }
            p += "\n"
        }
        return p
    }
    fun swappedDiamond(n: Int): String {
        var p = ""
        //Upper Part
        for (i in 1..n) {

            // Left Stars
            for (st in 1..i) {
                p += "*"
            }
            // Middle Spaces
            for (sp in 1..(2 * (n - i))) {
                p += "  "
            }
            // Right Stars
            for (st in 1..i) {
                p += "*"
            }
            p += "\n"
        }

        // Lower Part
        for (i in n - 1 downTo 1) {
            for (st in 1..i) {
                p += "*"
            }
            for (sp in 1..(2 * (n - i))) {
                p += "  "
            }
            for (st in 1..i) {
                p += "*"
            }
            p += "\n"
        }
        return p
    }
}