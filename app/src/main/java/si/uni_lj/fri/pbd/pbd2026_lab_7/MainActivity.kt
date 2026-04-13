package si.uni_lj.fri.pbd.pbd2026_lab_7

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import si.uni_lj.fri.pbd.pbd2026_lab_7.databinding.ActivityMainBinding
import si.uni_lj.fri.pbd.pbd2026_lab_7.ui.main.MainFragment


class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        val view = binding.root
        setContentView(view)
        if (savedInstanceState == null) {
            supportFragmentManager.beginTransaction()
                .replace(binding.container.id, MainFragment.newInstance())
                .commitNow()
        }
    }
}