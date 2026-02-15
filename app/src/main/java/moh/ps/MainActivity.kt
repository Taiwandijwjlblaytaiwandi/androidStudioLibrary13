package moh.ps

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Toast
import kotlinx.android.synthetic.main.activity_main.*

class MainActivity : AppCompatActivity() {
    lateinit var mydb: LibDatabase
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        //
        val p = P("", "", "")
        mydb = LibDatabase(this)
        add.setOnClickListener {
            p.bookname = bookname.text.toString()
            p.date = date.text.toString()
            p.membername = membername.text.toString()
            mydb.addBook(p)
            bookname.text.clear()
            date.text.clear()
            membername.text.clear()
            Toast.makeText(this, "تم الاضافة بنجاح", 1).show()
        }
        show.setOnClickListener {
            val intent = Intent(this, ListActivity::class.java)
            startActivity(intent)
        }
    }
}