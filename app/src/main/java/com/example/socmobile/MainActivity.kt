package com.example.socmobile

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import com.example.socmobile.databinding.ActivityMainBinding // IMPORTANTE

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Cargar el primer fragmento al iniciar
        if (savedInstanceState == null) {
            loadFragment(InputFragment())
        }

        // Configurar los clicks del menú
        binding.bottomNavigation.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_input -> loadFragment(InputFragment())
                R.id.nav_buttons -> loadFragment(ButtonsFragment())
                R.id.nav_select -> loadFragment(SelectionFragment())
                R.id.nav_list -> loadFragment(ListFragment())
                R.id.nav_info -> loadFragment(InfoFragment())
                else -> false
            }
            true
        }
    }

    private fun loadFragment(fragment: Fragment) {
        supportFragmentManager.beginTransaction()
            .replace(R.id.fragmentContainer, fragment)
            .commit()
    }
}