package video.karandasha

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.WindowCompat
import com.google.android.material.color.DynamicColors
import video.karandasha.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        // Включаем Material You dynamic colors (Android 12+)
        DynamicColors.applyIfAvailable(this)
        super.onCreate(savedInstanceState)

        // Edge-to-edge для Android 15+
        WindowCompat.setDecorFitsSystemWindows(window, false)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupUi()
    }

    private fun setupUi() {
        binding.apply {
            btnAction.setOnClickListener {
                // Пустышка — здесь будет твоя логика
                materialCard.alpha = if (materialCard.alpha == 1f) 0.85f else 1f
            }
            // Демо: показываем версию
            subtitle.text = getString(R.string.subtitle_template, packageName)
        }
    }
}
