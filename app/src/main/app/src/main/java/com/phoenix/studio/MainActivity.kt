
package com.phoenix.studio

import android.app.Activity
import android.app.AlertDialog
import android.os.Bundle
import android.graphics.Color
import android.graphics.Typeface
import android.view.ViewGroup
import android.widget.*
import java.io.File

class MainActivity : Activity() {

    private val bg = Color.rgb(13, 15, 27)
    private val panel = Color.rgb(27, 30, 48)
    private val purple = Color.rgb(139, 92, 246)

    private lateinit var projects: LinearLayout

    private val projectDir: File
        get() = File(filesDir, "phoenix_projects")

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        window.statusBarColor = bg
        window.navigationBarColor = bg

        projectDir.mkdirs()
        showHome()
    }

    private fun makeText(
        value: String,
        size: Float,
        color: Int = Color.WHITE
    ): TextView {
        return TextView(this).apply {
            text = value
            textSize = size
            setTextColor(color)
            setPadding(0, 8, 0, 8)
        }
    }

    private fun makeButton(
        label: String,
        action: () -> Unit
    ): Button {
        return Button(this).apply {
            text = label
            setTextColor(Color.WHITE)
            setBackgroundColor(purple)
            setOnClickListener { action() }
        }
    }

    private fun showHome() {
        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(22, 28, 22, 20)
            setBackgroundColor(bg)
        }

        val scroll = ScrollView(this)

        val content = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
        }

        content.addView(
            makeText("PHOENIX STUDIO", 25f).apply {
                setTypeface(null, Typeface.BOLD)
            }
        )

        content.addView(
            makeText(
                "Development Environment • 0.1 Alpha",
                12f,
                Color.LTGRAY
            )
        )

        content.addView(
            makeText("Welcome, Developer.", 23f).apply {
                setPadding(0, 35, 0, 8)
                setTypeface(null, Typeface.BOLD)
            }
        )

        content.addView(
            makeText(
                "Let's build something extraordinary.",
                14f,
                Color.LTGRAY
            )
        )

        content.addView(
            makeButton("+ CREATE NEW PROJECT") {
                createProject()
            }
        )

        content.addView(
            makeText("YOUR PROJECTS", 16f).apply {
                setPadding(0, 30, 0, 10)
                setTypeface(null, Typeface.BOLD)
            }
        )

        projects = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
        }

        content.addView(projects)

        content.addView(
            makeText("PHOENIX ENGINE", 16f).apply {
                setPadding(0, 30, 0, 8)
                setTypeface(null, Typeface.BOLD)
            }
        )

        content.addView(
            makeText(
                "Engine: INITIALIZING",
                13f,
                Color.rgb(100, 220, 170)
            )
        )

        content.addView(
            makeText(
                "Kernel: NOT STARTED",
                13f,
                Color.LTGRAY
            )
        )

        scroll.addView(content)

        root.addView(
            scroll,
            LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                0,
                1f
            )
        )

        setContentView(root)
        refreshProjects()
    }

    private fun createProject() {
        val input = EditText(this).apply {
            hint = "Project name"
            setSingleLine(true)
        }

        AlertDialog.Builder(this)
            .setTitle("New Phoenix Project")
            .setView(input)
            .setPositiveButton("CREATE") { _, _ ->

                val name = input.text.toString().trim()

                if (!name.matches(
                    Regex("[a-zA-Z0-9_-]+")
                )) {
                    Toast.makeText(
                        this,
                        "Invalid project name",
                        Toast.LENGTH_SHORT
                    ).show()
                    return@setPositiveButton
                }

                val folder = File(projectDir, name)

                if (folder.exists()) {
                    Toast.makeText(
                        this,
                        "Project already exists",
                        Toast.LENGTH_SHORT
                    ).show()
                    return@setPositiveButton
                }

                folder.mkdirs()

                File(folder, "README.txt").writeText(
                    "Welcome to Phoenix Studio!\nProject: $name"
                )

                File(folder, "project.json").writeText(
                    """{"name":"$name","version":"0.1","type":"phoenix-os"}"""
                )

                refreshProjects()

                Toast.makeText(
                    this,
                    "Project created!",
                    Toast.LENGTH_SHORT
                ).show()
            }
            .setNegativeButton("CANCEL", null)
            .show()
    }

    private fun refreshProjects() {
        projects.removeAllViews()

        val folders = projectDir.listFiles()
            ?.filter { it.isDirectory }
            ?: emptyList()

        if (folders.isEmpty()) {
            projects.addView(
                makeText(
                    "No projects yet. Create your first one!",
                    13f,
                    Color.LTGRAY
                )
            )
        }

        folders.sortedBy { it.name }.forEach { folder ->

            val card = TextView(this).apply {
                text = "📁  ${folder.name}\n     Phoenix OS Project"
                textSize = 15f
                setTextColor(Color.WHITE)
                setPadding(18, 20, 18, 20)
                setBackgroundColor(panel)
            }

            val params = LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT
            )

            params.setMargins(0, 6, 0, 6)
            projects.addView(card, params)
        }
    }
}
