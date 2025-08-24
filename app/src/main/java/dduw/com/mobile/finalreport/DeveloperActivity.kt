package dduw.com.mobile.finalreport

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import dduw.com.mobile.finalreport.databinding.ActivityDeveloperBinding

class DeveloperActivity : AppCompatActivity() {

    private lateinit var binding: ActivityDeveloperBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDeveloperBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.tvName.text = "김가은"
        binding.tvStudentId.text = "컴퓨터학과 20220745"
        binding.tvClass.text = "모바일소프트웨어 02분반"
        binding.tvContact.text = "이메일: kaeune3@gamil.com"
    }
}