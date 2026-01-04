package app.training.dia5_android_2

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import app.training.dia5_android_2.databinding.ActivityHomeBinding
import app.training.dia5_android_2.fragment.HomeFragment
import app.training.dia5_android_2.fragment.ProfileFragment
import app.training.dia5_android_2.fragment.TransactionFragment

class HomeActivity : AppCompatActivity() {

    private lateinit var binding: ActivityHomeBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityHomeBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupBottomNavigation()
        // Set default fragment
        showFragment(HomeFragment.newInstance("", ""))
    }

    private fun setupBottomNavigation() {
        binding.bottomNavigation.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.menu_home -> {
                    showFragment(HomeFragment.newInstance("", ""))
                    true
                }
                R.id.menu_transaction -> {
                    showFragment(TransactionFragment.newInstance())
                    true
                }
                R.id.menu_profile -> {
                    showFragment(ProfileFragment.newInstance("", ""))
                    true
                }
                else -> false
            }
        }
    }

    private fun showFragment(fragment: androidx.fragment.app.Fragment) {
        supportFragmentManager.beginTransaction()
            .replace(R.id.fragmentContainer, fragment)
            .commitAllowingStateLoss()
    }
}