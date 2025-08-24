package dduw.com.mobile.finalreport

import android.app.DatePickerDialog
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import dduw.com.mobile.finalreport.showCustomToast
import androidx.appcompat.app.AppCompatActivity
import dduw.com.mobile.finalreport.data.MovieDao
import dduw.com.mobile.finalreport.data.MovieDto
import dduw.com.mobile.finalreport.databinding.ActivityUpdateBinding
import java.util.Calendar

class UpdateActivity : AppCompatActivity() {

    private lateinit var binding: ActivityUpdateBinding
    private lateinit var movie: MovieDto
    companion object {
        private const val REQ_GALLERY = 2
    }

    private var imageUri: Uri? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityUpdateBinding.inflate(layoutInflater)
        setContentView(binding.root)

        movie = intent.getSerializableExtra("movie") as MovieDto

        val knownImages = mapOf(
            "말모이" to R.mipmap.malmoi,
            "The Notebook" to R.mipmap.notebook,
            "La La Land" to R.mipmap.lalaland,
            "The Truman Show" to R.mipmap.truman,
            "A Rainy Day in New York" to R.mipmap.rainyday
        )

        if (imageUri != null) {
            binding.imgUpdatePoster.setImageURI(imageUri)
        } else {
            if (movie.imageUri == "default_image") {
                binding.imgUpdatePoster.setImageResource(R.drawable.default_image)
            } else if (knownImages.containsKey(movie.title)) {
                binding.imgUpdatePoster.setImageResource(knownImages[movie.title]!!)
            } else {
                binding.imgUpdatePoster.setImageURI(Uri.parse(movie.imageUri))
            }
        }

        binding.imgUpdatePoster.setOnClickListener {
            val intent = Intent(Intent.ACTION_PICK).apply {
                type = "image/*"
            }
            startActivityForResult(intent, REQ_GALLERY)
        }

        val calendar = Calendar.getInstance()

        binding.etUpdateRelease.setOnClickListener {
            DatePickerDialog(
                this,
                { _, year, month, day ->
                    val dateStr = "%04d-%02d-%02d".format(year, month + 1, day)
                    binding.etUpdateRelease.setText(dateStr)
                },
                calendar.get(Calendar.YEAR),
                calendar.get(Calendar.MONTH),
                calendar.get(Calendar.DAY_OF_MONTH)
            ).show()
        }

        binding.etUpdateTitle.setText(movie.title)
        binding.etUpdateGenre.setText(movie.genre)
        binding.etUpdateDirector.setText(movie.director)
        binding.etUpdateActor.setText(movie.actor)
        binding.etUpdateRating.setText(movie.rating.toString())
        binding.etUpdateRelease.setText(movie.releaseDate)

        binding.btnUpdateConfirm.setOnClickListener {
            val title = binding.etUpdateTitle.text.toString()
            val genre = binding.etUpdateGenre.text.toString()
            val director = binding.etUpdateDirector.text.toString()
            val actor = binding.etUpdateActor.text.toString()
            val ratingStr = binding.etUpdateRating.text.toString()
            val release = binding.etUpdateRelease.text.toString()

            if (title.isBlank() || actor.isBlank() || director.isBlank() || ratingStr.isBlank() || release.isBlank()) {
                showCustomToast("모든 항목을 입력하세요.")
                return@setOnClickListener
            }

            val rating = try {
                ratingStr.toFloat()
            } catch (e: NumberFormatException) {
                showCustomToast("평점은 숫자로 입력하세요.")
                return@setOnClickListener
            }

            if (rating < 0.0 || rating > 10.0) {
                showCustomToast("평점은 0.0~10.0 사이의 숫자를 입력할 수 있습니다.")
                return@setOnClickListener
            }

            movie.title = title
            movie.genre = genre
            movie.director = director
            movie.actor = actor
            movie.rating = rating
            movie.releaseDate = release

            movie.imageUri = imageUri?.toString() ?: movie.imageUri

            val dao = MovieDao(this)
            if (dao.updateMovie(movie) > 0) {
                setResult(RESULT_OK)
            } else {
                setResult(RESULT_CANCELED)
            }
            finish()
        }

        binding.btnUpdateCancel.setOnClickListener {
            setResult(RESULT_CANCELED)
            finish()
        }
    }

    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)
        if (requestCode == REQ_GALLERY && resultCode == RESULT_OK) {
            imageUri = data?.data
            binding.imgUpdatePoster.setImageURI(imageUri)
        }
    }
}