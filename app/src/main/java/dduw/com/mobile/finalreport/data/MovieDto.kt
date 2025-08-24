package dduw.com.mobile.finalreport.data

import java.io.Serializable

data class MovieDto(
    var _id: Long = 0,
    var title: String,
    var genre: String,
    var director: String,
    var actor: String,
    var rating: Float,
    var releaseDate: String,
    var imageUri: String = "default_image",
    var isFavorite: Boolean = false
) : Serializable