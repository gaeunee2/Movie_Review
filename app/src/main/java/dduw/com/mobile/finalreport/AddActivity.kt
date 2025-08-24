package dduw.com.mobile.finalreport

import android.os.Bundle
import android.widget.Toast
import dduw.com.mobile.finalreport.showCustomToast
import androidx.appcompat.app.AppCompatActivity
import dduw.com.mobile.finalreport.data.MovieDao
import dduw.com.mobile.finalreport.data.MovieDto
import dduw.com.mobile.finalreport.databinding.ActivityAddBinding
import android.app.DatePickerDialog
import java.util.Calendar
import android.content.Intent
import android.net.Uri

class AddActivity : AppCompatActivity() {

    val REQ_GALLERY = 1
    var imageUri: Uri? = null

    private lateinit var binding: ActivityAddBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAddBinding.inflate(layoutInflater)
        setContentView(binding.root)

        if (imageUri == null) {
            binding.imgAddPoster.setImageResource(R.drawable.default_image)
        }

        binding.imgAddPoster.setOnClickListener {
            val intent = Intent(Intent.ACTION_PICK)
            intent.type = "image/*"
            startActivityForResult(intent, REQ_GALLERY)
        }

        val calendar = Calendar.getInstance()

        binding.etAddRelease.setOnClickListener {
            DatePickerDialog(
                this,
                { _, year, month, day ->
                    val dateStr = "%04d-%02d-%02d".format(year, month + 1, day)
                    binding.etAddRelease.setText(dateStr)
                },
                calendar.get(Calendar.YEAR),
                calendar.get(Calendar.MONTH),
                calendar.get(Calendar.DAY_OF_MONTH)
            ).show()
        }

        binding.btnAddConfirm.setOnClickListener {
            val title = binding.etAddTitle.text.toString()
            val genre = binding.etAddGenre.text.toString()
            val director = binding.etAddDirector.text.toString()
            val actor = binding.etAddActor.text.toString()
            val ratingStr = binding.etAddRating.text.toString()
            val release = binding.etAddRelease.text.toString()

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

            val uriString = imageUri?.toString() ?: "default_image"

            val movie = MovieDto(
                0, title, genre, director, actor, rating, release,
                imageUri = uriString
            )
            val dao = MovieDao(this)

            if (dao.insertMovie(movie) > 0) {
                setResult(RESULT_OK)
            } else {
                setResult(RESULT_CANCELED)
            }
            finish()
        }

        binding.btnAddCancel.setOnClickListener {
            setResult(RESULT_CANCELED)
            finish()
        }
    }
    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)

        if (requestCode == REQ_GALLERY && resultCode == RESULT_OK) {
            imageUri = data?.data
            binding.imgAddPoster.setImageURI(imageUri)
        }
    }
}