package dduw.com.mobile.finalreport.data

import android.content.ContentValues
import android.content.Context
import android.provider.BaseColumns

class MovieDao(val context: Context) {
    val helper = MovieDBHelper(context)

    fun getAllMovies(): ArrayList<MovieDto> {
        val db = helper.readableDatabase
        val cursor = db.query(
            MovieDBHelper.TABLE_NAME, null, null, null, null, null, null
        )

        val movieList = arrayListOf<MovieDto>()
        while (cursor.moveToNext()) {
            val id = cursor.getLong(cursor.getColumnIndexOrThrow(BaseColumns._ID))
            val title = cursor.getString(cursor.getColumnIndexOrThrow(MovieDBHelper.COL_TITLE))
            val genre = cursor.getString(cursor.getColumnIndexOrThrow(MovieDBHelper.COL_GENRE))
            val director = cursor.getString(cursor.getColumnIndexOrThrow(MovieDBHelper.COL_DIRECTOR))
            val actor = cursor.getString(cursor.getColumnIndexOrThrow(MovieDBHelper.COL_ACTOR))
            val rating = cursor.getFloat(cursor.getColumnIndexOrThrow(MovieDBHelper.COL_RATING))
            val release = cursor.getString(cursor.getColumnIndexOrThrow(MovieDBHelper.COL_RELEASE))
            val favorite = cursor.getInt(cursor.getColumnIndexOrThrow(MovieDBHelper.COL_FAVORITE)) == 1
            val imageUri = cursor.getString(cursor.getColumnIndexOrThrow(MovieDBHelper.COL_IMAGE_URI))

            movieList.add(MovieDto(id, title, genre, director, actor, rating, release, imageUri, favorite))
        }
        cursor.close()
        db.close()
        return movieList
    }

    fun insertMovie(movie: MovieDto): Long {
        val db = helper.writableDatabase
        val values = ContentValues().apply {
            put(MovieDBHelper.COL_TITLE, movie.title)
            put(MovieDBHelper.COL_GENRE, movie.genre)
            put(MovieDBHelper.COL_DIRECTOR, movie.director)
            put(MovieDBHelper.COL_ACTOR, movie.actor)
            put(MovieDBHelper.COL_RATING, movie.rating)
            put(MovieDBHelper.COL_RELEASE, movie.releaseDate)
            put(MovieDBHelper.COL_IMAGE_URI, movie.imageUri)
            put(MovieDBHelper.COL_FAVORITE, movie.isFavorite)
        }
        val result = db.insert(MovieDBHelper.TABLE_NAME, null, values)
        db.close()
        return result
    }

    fun updateMovie(movie: MovieDto): Int {
        val db = helper.writableDatabase
        val values = ContentValues().apply {
            put(MovieDBHelper.COL_TITLE, movie.title)
            put(MovieDBHelper.COL_GENRE, movie.genre)
            put(MovieDBHelper.COL_DIRECTOR, movie.director)
            put(MovieDBHelper.COL_ACTOR, movie.actor)
            put(MovieDBHelper.COL_RATING, movie.rating)
            put(MovieDBHelper.COL_RELEASE, movie.releaseDate)
            put(MovieDBHelper.COL_IMAGE_URI, movie.imageUri)
            put(MovieDBHelper.COL_FAVORITE, movie.isFavorite)
        }
        val result = db.update(
            MovieDBHelper.TABLE_NAME,
            values,
            "${BaseColumns._ID}=?",
            arrayOf(movie._id.toString())
        )
        db.close()
        return result
    }

    fun deleteMovie(id: Long): Int {
        val db = helper.writableDatabase
        val result = db.delete(
            MovieDBHelper.TABLE_NAME,
            "${BaseColumns._ID}=?",
            arrayOf(id.toString())
        )
        db.close()
        return result
    }
}