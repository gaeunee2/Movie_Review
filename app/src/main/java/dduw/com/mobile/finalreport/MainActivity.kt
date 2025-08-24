//과제명: 영화 정보 관리 앱
//분반: 02분반
//학번: 20220745 성명: 김가은
//제출일: 2025년 06월 26일
package dduw.com.mobile.finalreport

import android.app.AlertDialog
import android.content.Intent
import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import android.widget.TextView
import android.widget.Toast
import dduw.com.mobile.finalreport.showCustomToast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import dduw.com.mobile.finalreport.data.MovieDao
import dduw.com.mobile.finalreport.data.MovieDto
import dduw.com.mobile.finalreport.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    lateinit var binding : ActivityMainBinding
    lateinit var movieAdapter : MovieAdapter
    lateinit var dao : MovieDao
    lateinit var movieList : ArrayList<MovieDto>

    val REQ_ADD = 100
    val REQ_UPDATE = 200

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)
        val root = binding.root
        setContentView(root)

        dao = MovieDao(this)

        binding.recyclerView.layoutManager = LinearLayoutManager(this)
        movieList = dao.getAllMovies()
        movieList.sortWith(compareByDescending<MovieDto> { it.isFavorite }.thenBy { it.title })
        movieAdapter = MovieAdapter(movieList, this)
        binding.recyclerView.adapter = movieAdapter

        movieAdapter.setOnItemClickListener { _, position ->
            val intent = Intent(this, UpdateActivity::class.java)
            intent.putExtra("movie", movieList[position])
            startActivityForResult(intent, REQ_UPDATE)
        }

        movieAdapter.setOnItemLongClickListener { _, position ->
            AlertDialog.Builder(this)
                .setTitle("영화 삭제")
                .setMessage("[${movieList[position].title}] 리뷰를 삭제하시겠습니까?")
                .setPositiveButton("삭제") { _, _ ->
                    dao.deleteMovie(movieList[position]._id)
                    refreshList()
                    showCustomToast("삭제 완료")
                }
                .setNegativeButton("취소", null)
                .create()
                .show()
        }
    }

    override fun onCreateOptionsMenu(menu: Menu?): Boolean {
        menuInflater.inflate(R.menu.menu_main, menu)
        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        when (item.itemId) {
            R.id.m_search -> {
                val intent0 = Intent(this, SearchActivity::class.java)
                startActivity(intent0)
            }
            R.id.m_add -> {
                startActivityForResult(Intent(this, AddActivity::class.java), REQ_ADD)
            }
            R.id.m_dev -> {
                startActivity(Intent(this, DeveloperActivity::class.java))
            }
            R.id.m_exit -> {
                AlertDialog.Builder(this)
                    .setTitle("앱 종료")
                    .setMessage("앱을 종료하시겠습니까?")
                    .setPositiveButton("종료") { _, _ -> finishAffinity() }
                    .setNegativeButton("취소", null)
                    .create()
                    .show()
            }
        }
        return super.onOptionsItemSelected(item)
    }

    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)
        if (resultCode == RESULT_OK) refreshList()
    }

    private fun refreshList() {
        movieList.clear()
        movieList.addAll(dao.getAllMovies())
        movieList.sortWith(compareByDescending<MovieDto> { it.isFavorite }.thenBy { it.title })
        movieAdapter.notifyDataSetChanged()
    }
}