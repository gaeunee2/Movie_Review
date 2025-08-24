package dduw.com.mobile.finalreport

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import dduw.com.mobile.finalreport.data.MovieDto
import dduw.com.mobile.finalreport.data.MovieDao
import dduw.com.mobile.finalreport.databinding.ItemMovieBinding
import android.content.Context

class MovieAdapter(private var movieList: ArrayList<MovieDto>,
                   private val context: Context
) : RecyclerView.Adapter<MovieAdapter.MovieViewHolder>() {

    interface OnItemClickListener {
        fun onItemClick(view: View, position: Int)
    }

    interface OnItemLongClickListener {
        fun onItemLongClick(view: View, position: Int)
    }

    private var clickListener: OnItemClickListener? = null
    private var longClickListener: OnItemLongClickListener? = null

    fun setOnItemClickListener(listener: (View, Int) -> Unit) {
        clickListener = object : OnItemClickListener {
            override fun onItemClick(view: View, position: Int) {
                listener(view, position)
            }
        }
    }

    fun setOnItemLongClickListener(listener: (View, Int) -> Unit) {
        longClickListener = object : OnItemLongClickListener {
            override fun onItemLongClick(view: View, position: Int) {
                listener(view, position)
            }
        }
    }

    inner class MovieViewHolder(val binding: ItemMovieBinding) :
        RecyclerView.ViewHolder(binding.root) {
        init {
            binding.root.setOnClickListener {
                clickListener?.onItemClick(it, adapterPosition)
            }
            binding.root.setOnLongClickListener {
                longClickListener?.onItemLongClick(it, adapterPosition)
                true
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MovieViewHolder {
        val binding = ItemMovieBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return MovieViewHolder(binding)
    }

    override fun getItemCount(): Int = movieList.size

    override fun onBindViewHolder(holder: MovieViewHolder, position: Int) {
        val movie = movieList[position]
        holder.binding.tvTitle.text = movie.title
        holder.binding.tvGenre.text = "장르: ${movie.genre}"
        holder.binding.tvRating.text = "평점: ${movie.rating}"

        val knownImages = mapOf(
            "말모이" to R.mipmap.malmoi,
            "The Notebook" to R.mipmap.notebook,
            "La La Land" to R.mipmap.lalaland,
            "The Truman Show" to R.mipmap.truman,
            "A Rainy Day in New York" to R.mipmap.rainyday
        )

        val context = holder.itemView.context

        if (movie.imageUri.isNullOrBlank() || movie.imageUri == "default_image") {
            if (knownImages.containsKey(movie.title)) {
                holder.binding.imgPoster.setImageResource(knownImages[movie.title]!!)
            } else {
                holder.binding.imgPoster.setImageResource(R.drawable.default_image)
            }
        } else {
            try {
                holder.binding.imgPoster.setImageURI(android.net.Uri.parse(movie.imageUri))
            } catch (e: Exception) {
                if (knownImages.containsKey(movie.title)) {
                    holder.binding.imgPoster.setImageResource(knownImages[movie.title]!!)
                } else {
                    holder.binding.imgPoster.setImageResource(R.drawable.default_image)
                }
            }
        }

        if (movie.isFavorite) {
            holder.binding.imgStar.setImageResource(R.drawable.star_color)
        } else {
            holder.binding.imgStar.setImageResource(R.drawable.star_black)
        }

        holder.binding.imgStar.setOnClickListener {
            movie.isFavorite = !movie.isFavorite
            val dao = MovieDao(context)
            dao.updateMovie(movie)

            movieList.sortWith(compareByDescending<MovieDto> { it.isFavorite }.thenBy { it.title })
            notifyDataSetChanged()
        }
    }

    fun updateList(newList: List<MovieDto>) {
        movieList = ArrayList(newList)
        notifyDataSetChanged()
    }
}