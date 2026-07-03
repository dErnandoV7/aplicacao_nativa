package com.example.myapplication

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

class TaskListFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {

        val view = inflater.inflate(R.layout.fragment_task_list, container, false)

        val llContainerTasks = view.findViewById<LinearLayout>(R.id.llContainerTasks)

        val prefs = requireActivity().getSharedPreferences("tasks_prefs", AppCompatActivity.MODE_PRIVATE)
        val json = prefs.getString("task_list", null)
        val gson = Gson()
        val type = object : TypeToken<MutableList<Task>>() {}.type

        val tasks: MutableList<Task> =
            if (json != null) gson.fromJson(json, type)
            else mutableListOf()

        llContainerTasks.removeAllViews()

        for ((idx, task) in tasks.withIndex()) {
            val textView = TextView(requireContext())
            textView.text = task.name
            textView.textSize = 30f
            textView.setPadding(25, 25, 25, 25)

            textView.setOnClickListener {
                val edit = EditText(requireContext())
                edit.setText(task.name)

                // Toast.makeText(context, "Tarefa: ${task.name} foi clicada", Toast.LENGTH_LONG).show()

                AlertDialog.Builder(requireContext())
                    .setView(edit)
                    .setTitle("Editar Tarefa")
                    .setPositiveButton("Salvar") {dialog, _ ->
                        val prefsAl = requireActivity().getSharedPreferences("tasks_prefs", AppCompatActivity.MODE_PRIVATE)
                        val jsonAl = prefsAl.getString("task_list", null)

                        val tasksAl: MutableList<Task> =
                            if (jsonAl != null) gson.fromJson(jsonAl, type)
                            else mutableListOf()

                        tasksAl[idx].name = edit.text.toString()

                        prefsAl.edit()
                        .putString("task_list", gson.toJson(tasksAl))
                        .apply()
                    }
                    .setNegativeButton("Cancelar") {dialog, _ ->
                        edit.setText("")
                    }
                    .show()
            }

            llContainerTasks.addView(textView)
        }

        return view
    }

}