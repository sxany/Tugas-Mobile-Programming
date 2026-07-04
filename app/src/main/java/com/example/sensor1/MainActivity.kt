package com.example.sensor1

import android.content.Context
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

import android.hardware.Sensor
import android.hardware.SensorEvent
import android.hardware.SensorManager
import android.hardware.SensorEventListener
import android.widget.TextView

class MainActivity : AppCompatActivity(), SensorEventListener {

    private lateinit var sensorManager: SensorManager
    private var lightSensor: Sensor? = null
    private lateinit var tvStatus: TextView



    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        override fun onSensorChanged(event: SensorEvent?) {
            if (event?.sensor?.type == Sensor.TYPE_LIGHT) {
                val nilaiCahaya = event.values[0]

                if (nilaiCahaya < 10) {
                    tvStatus.text = "Kondisi :Gelap ($nilaiCahaya lux)"
                } else {
                    tvStatus.text = "Kondisi: terang ($nilaiCahaya lux)"

                }
            }
        }

        override fun onAccuracyChanged(sensor: Sensor?, accuracy: Int) {

            override fun onResume() {
                super.onResume()
                lightSensor?.let {
                    sensorManager.registerListener(this, it, SensorManager.SENSOR_DELAY_NORMAL)
                }
            }

            override fun onPause() {
                super.onPause()
                sensorManager.unregisterListener(this)
            }
        }

        tvStatus = findViewById(R.id.tvStatus)
        sensorManager = getSystemService(Context.SENSOR_SERVICE) as SensorManager
        lightSensor = sensorManager.getDefaultSensor(Sensor.TYPE_LIGHT)

        if(lightSensor == null) {
            tvStatus.text = "Sensor Cahaya Tidak Tersedia"
        }
    }
}