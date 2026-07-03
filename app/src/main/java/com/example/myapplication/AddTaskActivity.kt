package com.example.myapplication

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.edit
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

class AddTaskActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add_task)

        val etTaskName: EditText = findViewById(R.id.etTaskName)
        val btnSaveTask: Button = findViewById(R.id.btnSaveTask)

        btnSaveTask.setOnClickListener {
            val taskName = etTaskName.text.toString().trim()

            if (taskName.isEmpty()) {
                Toast.makeText(this, "Digite o nome da tarefa", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // Persistencia: Salva a nova tarefa junto com as que ja existiam
            val prefs = getSharedPreferences("tasks_prefs", MODE_PRIVATE)
            val gson = Gson()
            val json = prefs.getString("task_list", null)
            val type = object : TypeToken<MutableList<Task>>() {}.type
            val tasks: MutableList<Task> =
                if (json != null)
                    gson.fromJson(json, type)
                else
                    mutableListOf()
            val nextId = (tasks.maxOfOrNull { it.id } ?: -1) + 1

            tasks.add(
                Task(
                    id = nextId,
                    name = taskName
                )
            )

            prefs.edit {
                putString("task_list", gson.toJson(tasks))
            }

            // Broadcast: avisar que a tarefa foi criada
            val broadCastIntent = Intent("com.example.myapplication.TASK_ADDED")
            broadCastIntent.putExtra("task_name", taskName)
            broadCastIntent.setPackage(packageName)
            sendBroadcast(broadCastIntent)

            // Intent com putExtra: manda o nome da tarefa para a tela de detalhes
            val intent = Intent(this, DetailsActivity::class.java)
            intent.putExtra("task_name", taskName)
            startActivity(intent)

            finish()
        }

    }
}