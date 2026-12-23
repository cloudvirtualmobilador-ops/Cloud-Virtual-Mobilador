package com.cloudvirtualmobilador.cloudvirtualmobilador

import android.app.Activity
import android.os.Bundle
import android.content.Intent
import android.net.Uri
import android.graphics.Color
import android.graphics.Typeface
import android.graphics.drawable.GradientDrawable
import android.view.Gravity
import android.widget.*
import androidx.activity.result.contract.ActivityResultContracts

class MainActivity : Activity() {
    private lateinit var desktop: FrameLayout
    private var startPanel: LinearLayout? = null
    private val importedPrograms = mutableListOf<String>()

    private val exePicker = registerForActivityResult(ActivityResultContracts.OpenDocument()) { uri: Uri? ->
        uri?.let {
            val name = it.lastPathSegment ?: it.toString()
            importedPrograms.add(name)
            showWindow("Programa importado", "Arquivo selecionado:\n$name\n\nA execução de arquivos EXE ainda não está disponível nesta versão.")
        }
    }

    private fun dp(value: Int) = (value * resources.displayMetrics.density).toInt()

    private fun rounded(color: Int, radius: Int = 16) =
        GradientDrawable().apply {
            setColor(color)
            cornerRadius = dp(radius).toFloat()
        }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.statusBarColor = Color.rgb(21, 59, 99)
        window.navigationBarColor = Color.rgb(17, 24, 39)
        createDesktop()
    }

    private fun createDesktop() {
        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setBackgroundColor(Color.rgb(35, 86, 139))
        }

        desktop = FrameLayout(this).apply {
            setBackgroundColor(Color.rgb(35, 86, 139))
        }
        root.addView(desktop, LinearLayout.LayoutParams(-1, 0, 1f))

        addShortcut("📁", "Arquivos", 12, 16) {
            showWindow("Explorador de arquivos", "O explorador de arquivos será implementado na próxima etapa.")
        }
        addShortcut("🖥️", "Este PC", 12, 112) {
            showWindow("Este PC", "Cloud Virtual Mobilador\nDispositivo Android\nArquitetura-alvo: ARM64")
        }
        addShortcut("⚙️", "Configurações", 12, 208) {
            showWindow("Configurações", "Cloud Virtual Mobilador\nVersão 0.1.0\nInterface híbrida Windows 10/11")
        }
        addShortcut("🧩", "Importar EXE", 12, 304) { importExe() }

        val taskbar = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            gravity = Gravity.CENTER_VERTICAL
            setPadding(dp(10), dp(6), dp(10), dp(6))
            background = rounded(Color.rgb(17, 24, 39), 0)
        }
        val start = Button(this).apply {
            text = "⊞"
            textSize = 25f
            setTextColor(Color.WHITE)
            background = rounded(Color.rgb(37, 99, 235), 12)
            setOnClickListener { toggleStart() }
        }
        taskbar.addView(start, LinearLayout.LayoutParams(dp(54), dp(46)))
        val title = TextView(this).apply {
            text = "  Cloud Virtual Mobilador"
            textSize = 14f
            setTextColor(Color.WHITE)
        }
        taskbar.addView(title, LinearLayout.LayoutParams(0, -2, 1f))
        val status = TextView(this).apply {
            text = "ARM64"
            textSize = 12f
            setTextColor(Color.LTGRAY)
        }
        taskbar.addView(status)
        root.addView(taskbar, LinearLayout.LayoutParams(-1, dp(58)))
        setContentView(root)
    }

    private fun addShortcut(icon: String, label: String, x: Int, y: Int, action: () -> Unit) {
        val item = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(dp(5), dp(5), dp(5), dp(5))
            setOnClickListener { action() }
        }
        item.addView(TextView(this).apply {
            text = icon
            textSize = 31f
            gravity = Gravity.CENTER
        })
        item.addView(TextView(this).apply {
            text = label
            textSize = 12f
            gravity = Gravity.CENTER
            setTextColor(Color.WHITE)
            setShadowLayer(3f, 1f, 1f, Color.BLACK)
        })
        desktop.addView(item, FrameLayout.LayoutParams(dp(100), dp(88)).apply {
            leftMargin = dp(x)
            topMargin = dp(y)
        })
    }

    private fun toggleStart() {
        startPanel?.let {
            desktop.removeView(it)
            startPanel = null
            return
        }
        val panel = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(16), dp(16), dp(16), dp(16))
            background = rounded(Color.rgb(24, 34, 52), 22)
            elevation = dp(12).toFloat()
        }
        panel.addView(TextView(this).apply {
            text = "Iniciar"
            textSize = 25f
            typeface = Typeface.DEFAULT_BOLD
            setTextColor(Color.WHITE)
            setPadding(dp(4), dp(4), dp(4), dp(12))
        })
        addMenuButton(panel, "📁  Explorador de arquivos") {
            showWindow("Explorador de arquivos", "O explorador será implementado em uma próxima versão.")
        }
        addMenuButton(panel, "🧩  Importar programa Windows (.exe)") { importExe() }
        addMenuButton(panel, "⚙️  Configurações") {
            showWindow("Configurações", "Cloud Virtual Mobilador • versão 0.1.0")
        }
        addMenuButton(panel, "ℹ️  Sobre") {
            showWindow("Sobre", "Um ambiente Android inspirado no desktop Windows.\nNão é um produto oficial da Microsoft.")
        }
        desktop.addView(panel, FrameLayout.LayoutParams(-1, dp(330), Gravity.BOTTOM).apply {
            setMargins(dp(10), 0, dp(10), dp(10))
        })
        startPanel = panel
    }

    private fun addMenuButton(parent: LinearLayout, label: String, action: () -> Unit) {
        parent.addView(Button(this).apply {
            text = label
            gravity = Gravity.START or Gravity.CENTER_VERTICAL
            setTextColor(Color.WHITE)
            background = rounded(Color.rgb(43, 59, 83), 12)
            setOnClickListener {
                startPanel?.let { desktop.removeView(it) }
                startPanel = null
                action()
            }
        }, LinearLayout.LayoutParams(-1, dp(52)).apply {
            topMargin = dp(7)
        })
    }

    private fun showWindow(title: String, message: String) {
        startPanel?.let { desktop.removeView(it) }
        startPanel = null

        val card = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            background = rounded(Color.rgb(246, 248, 251), 18)
            elevation = dp(14).toFloat()
        }
        card.addView(TextView(this).apply {
            text = "  $title"
            textSize = 16f
            typeface = Typeface.DEFAULT_BOLD
            setTextColor(Color.WHITE)
            setPadding(dp(14), dp(15), dp(14), dp(15))
            setBackgroundColor(Color.rgb(25, 59, 96))
        })
        card.addView(TextView(this).apply {
            text = message
            textSize = 15f
            setTextColor(Color.rgb(30, 41, 59))
            setPadding(dp(18), dp(20), dp(18), dp(20))
        })
        val close = Button(this).apply {
            text = "Fechar"
            setOnClickListener { desktop.removeView(card) }
        }
        card.addView(close)
        desktop.addView(card, FrameLayout.LayoutParams(-1, -2, Gravity.CENTER).apply {
            setMargins(dp(18), dp(18), dp(18), dp(18))
        })
    }

    private fun importExe() {
        exePicker.launch(arrayOf("application/octet-stream", "application/x-msdownload", "*/*"))
    }
}
