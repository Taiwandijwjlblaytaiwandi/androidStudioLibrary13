package moh.ps

import android.content.ContentValues
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

class LibDatabase(context: Context): SQLiteOpenHelper(context, databaseName, null, databaseVersion) {
    override fun onCreate(db: SQLiteDatabase?) {
        db!!.execSQL(DATABASE_MAKE)
    }

    override fun onUpgrade(db: SQLiteDatabase?, p1: Int, p2: Int) {
        db!!.execSQL("drop table if exists $tableName")
        onCreate(db)
    }

    companion object {
        val databaseName = "library.db"
        val databaseVersion = 1

        val tableName = "book"
        val id = "id"
        val membername = "membername"
        val bookname = "bookname"
        val date = "date"

        val DATABASE_MAKE = "create table $tableName ($id integer PRIMARY KEY autoincrement, $membername text not null, $bookname text not null, $date text not null);"
    }

    fun addBook(p: P) {
        val db = writableDatabase
        val values = ContentValues()
        values.put(membername, p.membername)
        values.put(bookname, p.bookname)
        values.put(date, p.date)
        db.insert(tableName, null, values)
    }

    fun findBook(p: P): ArrayList<Array<String>> {
        val query = "select * from $tableName where $membername = '${p.membername}'"
        return dbString(query)
    }

    fun databaseToString(): ArrayList<Array<String>> {
        val query = "select * from $tableName"
        return dbString(query)
    }

    private fun dbString(query: String): ArrayList<Array<String>> {
        val db = writableDatabase
        val c = db.rawQuery(query, null)
        val dbString = arrayListOf<Array<String>>()

        c.moveToFirst()
        while(!c.isAfterLast) {
            if(c.getString(c.getColumnIndexOrThrow(id)) !== null && c.getString(c.getColumnIndexOrThrow(
                    membername)) !== null && c.getString(c.getColumnIndexOrThrow(bookname)) !== null && c.getString(c.getColumnIndexOrThrow(date)) !== null) {
                dbString.add(arrayOf(c.getString(c.getColumnIndexOrThrow(id)), c.getString(c.getColumnIndexOrThrow(membername)), c.getString(c.getColumnIndexOrThrow(bookname)), c.getString(c.getColumnIndexOrThrow(date))))
            }
            c.moveToNext()
        }
        c.close()
        return dbString
    }
}

class P(var membername: String, var bookname: String, var date: String)