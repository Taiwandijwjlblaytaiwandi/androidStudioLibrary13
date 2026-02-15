package moh.ps

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import kotlinx.android.synthetic.main.activity_list.*

class ListActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_list)
        //
        val p = P("", "", "")
        val mydb = LibDatabase(this)
        val d = mydb.databaseToString()
        listView.adapter = CustomAdapter(this, d)

        button.setOnClickListener {
            p.membername = search.text.toString()
            val result = mydb.findBook(p)
            listView.adapter = CustomAdapter(this, result)
        }
    }
}