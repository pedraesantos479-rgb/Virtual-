package com.virtualmaster.app

import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.LinearLayout
import android.widget.ListView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val title = TextView(this).apply {
            text = "Virtual Master - toque num app para abrir"
            setPadding(32, 32, 32, 32)
        }
        val list = ListView(this)
        setContentView(LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            addView(title)
            addView(list)
        })

        val apps = packageManager.getInstalledApplications(0)
            .filter { packageManager.getLaunchIntentForPackage(it.packageName) != null }
            .sortedBy { packageManager.getApplicationLabel(it).toString().lowercase() }

        list.adapter = ArrayAdapter(
            this, android.R.layout.simple_list_item_1,
            apps.map { packageManager.getApplicationLabel(it).toString() }
        )
        list.setOnItemClickListener { _, _, pos, _ ->
            val pkg = apps[pos].packageName
            VirtualCore.add(pkg)
            val ok = VirtualCore.launch(this, pkg)
            Toast.makeText(this, if (ok) "Aberto: $pkg" else "Falhou", Toast.LENGTH_SHORT).show()
        }
    }
}
