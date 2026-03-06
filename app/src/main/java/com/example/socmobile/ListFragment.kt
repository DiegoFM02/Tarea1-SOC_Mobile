package com.example.socmobile

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.fragment.app.Fragment
import com.example.socmobile.databinding.FragmentListBinding

class ListFragment : Fragment() {
    private var _binding: FragmentListBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentListBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Datos ficticios del SOC
        val logs = listOf(
            "[CRITICAL] 192.168.1.5 - Brute Force Attempt",
            "[INFO] System Update Completed",
            "[WARNING] User 'admin' failed login (x3)",
            "[CRITICAL] Malware signature detected: Wannacry",
            "[INFO] Backup started at 02:00 AM",
            "[WARNING] High CPU usage on Server DB-01",
            "[INFO] User 'jdoe' logged in"
        )

        // Crear el adaptador básico de Android
        val adapter = ArrayAdapter(requireContext(), android.R.layout.simple_list_item_1, logs)

        // Asignar adaptador a la lista
        binding.listViewLogs.adapter = adapter

        // Acción al hacer clic en un elemento
        binding.listViewLogs.setOnItemClickListener { _, _, position, _ ->
            val selectedLog = logs[position]
            Toast.makeText(context, "Detalle: $selectedLog", Toast.LENGTH_SHORT).show()
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}