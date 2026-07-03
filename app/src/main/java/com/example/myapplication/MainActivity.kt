package com.example.myapplication

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import android.widget.Button
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.core.content.edit
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        supportFragmentManager.beginTransaction()
            .replace(R.id.fragmentContainer, TaskListFragment())
            .commit()

        val btnAddTask: Button = findViewById(R.id.btnAddTask)
        val btnResetTask: Button = findViewById(R.id.btnResetTask)

        btnAddTask.setOnClickListener {
            val intent = Intent(this, AddTaskActivity::class.java)
            startActivity(intent)
        }

        // Limpar tasks
        btnResetTask.setOnClickListener {
            val prefs = getSharedPreferences("tasks_prefs", MODE_PRIVATE)
            prefs.edit()
                .remove("task_list")
                .apply()

            finish()
            startActivity(intent)
        }
    }

}