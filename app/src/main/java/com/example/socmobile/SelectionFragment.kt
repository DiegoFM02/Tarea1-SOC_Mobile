package com.example.socmobile

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import com.example.socmobile.databinding.FragmentSelectionBinding

class SelectionFragment : Fragment() {
    private var _binding: FragmentSelectionBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentSelectionBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.switchNotify.setOnCheckedChangeListener { _, isChecked ->
            val msg = if (isChecked) "Notificación ACTIVADA" else "Notificación DESACTIVADA"
            Toast.makeText(context, msg, Toast.LENGTH_SHORT).show()
        }

        // Ejemplo de detectar el RadioButton
        binding.radioGroupSeverity.setOnCheckedChangeListener { _, checkedId ->
            if (checkedId == binding.radioCritical.id) {
                Toast.makeText(context, "¡ALERTA MÁXIMA SELECCIONADA!", Toast.LENGTH_LONG).show()
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}