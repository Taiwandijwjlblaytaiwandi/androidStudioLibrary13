package moh.ps

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import kotlinx.android.synthetic.main.custom.view.*

class CustomAdapter(context: Context, private val dbString: ArrayList<Array<String>>) :
    ArrayAdapter<Array<String>>(context, R.layout.custom, dbString) {
    override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {
        val inflater = LayoutInflater.from(context).inflate(R.layout.custom, parent, false)

        inflater.textView1.text = "الايدي: " + dbString[position][0]
        inflater.textView2.text = "اسم المستعير: " + dbString[position][1]
        inflater.textView3.text = "اسم الكتاب: " + dbString[position][2]
        inflater.textView4.text = "التاريخ: " + dbString[position][3]

        return inflater
    }
}