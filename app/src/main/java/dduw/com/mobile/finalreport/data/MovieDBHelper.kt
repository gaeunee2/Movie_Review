package dduw.com.mobile.finalreport.data

import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteDatabase.deleteDatabase
import android.database.sqlite.SQLiteOpenHelper
import android.provider.BaseColumns

class MovieDBHelper(context: Context) : SQLiteOpenHelper(context, DB_NAME, null, VERSION) {

    companion object {
        const val DB_NAME = "movie.db"
        const val VERSION = 1
        const val TABLE_NAME = "movie"
        const val COL_TITLE = "title"
        const val COL_GENRE = "genre"
        const val COL_DIRECTOR = "director"
        const val COL_ACTOR = "actor"
        const val COL_RATING = "rating"
        const val COL_RELEASE = "release_date"
        const val COL_IMAGE_URI = "image_uri"
        const val COL_FAVORITE = "favorite"
    }

    override fun onCreate(db: SQLiteDatabase?) {
        val createTable = """
            CREATE TABLE $TABLE_NAME (
                ${BaseColumns._ID} INTEGER PRIMARY KEY AUTOINCREMENT,
                $COL_TITLE TEXT,
                $COL_GENRE TEXT,
                $COL_DIRECTOR TEXT,
                $COL_ACTOR TEXT,
                $COL_RATING REAL,
                $COL_RELEASE TEXT,
                $COL_IMAGE_URI TEXT DEFAULT 'default_image',
                $COL_FAVORITE INTEGER DEFAULT 0
            )
        """.trimIndent()
        db?.execSQL(createTable)

        val insertData = listOf(
            "INSERT INTO $TABLE_NAME ($COL_TITLE, $COL_GENRE, $COL_DIRECTOR, $COL_ACTOR, $COL_RATING, $COL_RELEASE) VALUES ('A Rainy Day in New York', '코미디, 로맨스', '우디 앨런', '티모시 샬라메', 7.5, '2020-05-06')",
            "INSERT INTO $TABLE_NAME ($COL_TITLE, $COL_GENRE, $COL_DIRECTOR, $COL_ACTOR, $COL_RATING, $COL_RELEASE) VALUES ('The Notebook', '멜로, 드라마', '닉 카사베츠', '라이언 고슬링', 8.5, '2004-11-26')",
            "INSERT INTO $TABLE_NAME ($COL_TITLE, $COL_GENRE, $COL_DIRECTOR, $COL_ACTOR, $COL_RATING, $COL_RELEASE) VALUES ('La La Land', '뮤지컬, 드라마', '데이미언 셔젤', '라이언 고슬링', 8.0, '2016-12-07')",
            "INSERT INTO $TABLE_NAME ($COL_TITLE, $COL_GENRE, $COL_DIRECTOR, $COL_ACTOR, $COL_RATING, $COL_RELEASE) VALUES ('The Truman Show', '블랙 코미디', '피터 위어', '짐 캐리', 9.0, '1998-10-24')",
            "INSERT INTO $TABLE_NAME ($COL_TITLE, $COL_GENRE, $COL_DIRECTOR, $COL_ACTOR, $COL_RATING, $COL_RELEASE) VALUES ('말모이', '역사, 시대극', '엄유나', '유해진', 9.2, '2019-01-09')",
        )

        insertData.forEach { db?.execSQL(it) }
    }

    override fun onUpgrade(db: SQLiteDatabase?, oldVersion: Int, newVersion: Int) {
        db?.execSQL("DROP TABLE IF EXISTS $TABLE_NAME")
        onCreate(db)
    }
}