package id.ac.polbeng.srinabiha.intentss

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import id.ac.polbeng.srinabiha.intentss.databinding.ActivityMainBinding
import java.util.logging.Logger

class MainActivity : AppCompatActivity() {
    private val Log = Logger.getLogger(MainActivity::class.java.name)
    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        Log.info("onCreate")

        binding.btnToSecondActivity.setOnClickListener {
            val intent = Intent(this@MainActivity, SecondActivity::class.java)
            startActivity(intent)
        }
    }

    override fun onStart() {
        super.onStart()
        Log.info("onStart")
    }

    override fun onResume() {
        super.onResume()
        Log.info("onResume")
    }

    override fun onPause() {
        super.onPause()
        Log.info("onPause")
    }

    override fun onStop() {
        super.onStop()
        Log.info("onStop")
    }

    override fun onRestart() {
        super.onRestart()
        Log.info("onRestart")
    }

    override fun onDestroy() {
        super.onDestroy()
        Log.info("onDestroy")
    }
}
