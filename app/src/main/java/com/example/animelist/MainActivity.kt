package com.example.animelist

import android.app.Dialog
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.Window
import android.view.ViewGroup
import android.widget.*
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.chip.Chip
import com.google.android.material.chip.ChipGroup
import com.google.android.material.floatingactionbutton.FloatingActionButton
import com.google.android.material.snackbar.Snackbar
import com.google.android.material.textfield.TextInputEditText

class MainActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: AnimeAdapter
    private lateinit var etSearch: EditText
    private lateinit var tvEmpty: TextView
    private lateinit var fabAdd: FloatingActionButton
    private lateinit var chipGroup: ChipGroup
    private lateinit var tvCount: TextView

    private val animeList: MutableList<Anime> = mutableListOf(
        Anime(1, "Attack on Titan", "Action, Drama", 87, 9.0f, "Completed",
            "Umat manusia tinggal di dalam kota yang dikelilingi tembok raksasa...",
            imageUrl = "https://cdn.myanimelist.net/images/anime/10/47347.jpg"),

        Anime(2, "Demon Slayer", "Action, Fantasy", 44, 8.7f, "Ongoing",
            "Tanjiro Kamado berjuang menjadi pemburu iblis...",
            imageUrl = "https://cdn.myanimelist.net/images/anime/1286/99889.jpg"),

        Anime(3, "One Piece", "Adventure, Comedy", 1100, 9.2f, "Ongoing",
            "Monkey D. Luffy berlayar mengarungi lautan...",
            imageUrl = "https://cdn.myanimelist.net/images/anime/6/73245.jpg"),

        Anime(4, "Death Note", "Psychological, Thriller", 37, 9.0f, "Completed",
            "Seorang siswa SMA menemukan buku supernatural...",
            imageUrl = "https://cdn.myanimelist.net/images/anime/9/9453.jpg"),

        Anime(5, "Fullmetal Alchemist: Brotherhood", "Action, Adventure", 64, 9.1f, "Completed",
            "Dua bersaudara menggunakan alkimia...",
            imageUrl = "https://cdn.myanimelist.net/images/anime/1223/96541.jpg"),

        Anime(6, "Naruto Shippuden", "Action, Adventure", 500, 8.6f, "Completed",
            "Naruto Uzumaki, ninja muda yang bermimpi menjadi Hokage...",
            imageUrl = "https://cdn.myanimelist.net/images/anime/4/50331.jpg"),

        Anime(7, "Jujutsu Kaisen", "Action, Supernatural", 48, 8.6f, "Ongoing",
            "Yuji Itadori menelan jimat terkutuk...",
            imageUrl = "https://cdn.myanimelist.net/images/anime/1171/109222.jpg"),

        Anime(8, "My Hero Academia", "Action, School", 138, 8.4f, "Ongoing",
            "Di dunia di mana hampir semua orang memiliki kekuatan super...",
            imageUrl = "https://cdn.myanimelist.net/images/anime/10/78745.jpg"),
    )

    private var filteredList: MutableList<Anime> = mutableListOf()
    private var currentFilter = "All"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        initViews()
        setupRecyclerView()
        setupSearch()
        setupChips()
        setupFab()
        applyFilter()
    }

    private fun initViews() {
        recyclerView = findViewById(R.id.recyclerView)
        etSearch = findViewById(R.id.etSearch)
        tvEmpty = findViewById(R.id.tvEmpty)
        fabAdd = findViewById(R.id.fabAdd)
        chipGroup = findViewById(R.id.chipGroup)
        tvCount = findViewById(R.id.tvCount)
    }

    private fun setupRecyclerView() {
        filteredList = animeList.toMutableList()
        adapter = AnimeAdapter(
            filteredList,
            onItemClick = { anime -> showDetailDialog(anime) },
            onFavoriteClick = { anime, _ ->
                val msg = if (anime.isFavorite) "Ditambahkan ke favorit ❤️" else "Dihapus dari favorit"
                Snackbar.make(recyclerView, msg, Snackbar.LENGTH_SHORT).show()
            }
        )
        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = adapter
        recyclerView.setHasFixedSize(false)
    }

    private fun setupSearch() {
        etSearch.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) { applyFilter() }
            override fun afterTextChanged(s: Editable?) {}
        })
    }

    private fun setupChips() {
        chipGroup.setOnCheckedStateChangeListener { group, checkedIds ->
            if (checkedIds.isNotEmpty()) {
                val chip = group.findViewById<Chip>(checkedIds[0])
                currentFilter = chip?.text.toString()
                applyFilter()
            }
        }
    }

    private fun setupFab() {
        fabAdd.setOnClickListener { showAddDialog() }
    }

    private fun applyFilter() {
        val query = etSearch.text.toString().lowercase().trim()
        val result = animeList.filter { anime ->
            val matchSearch = query.isEmpty() ||
                    anime.title.lowercase().contains(query) ||
                    anime.genre.lowercase().contains(query)
            val matchFilter = when (currentFilter) {
                "Ongoing" -> anime.status == "Ongoing"
                "Completed" -> anime.status == "Completed"
                "Favorit" -> anime.isFavorite
                else -> true
            }
            matchSearch && matchFilter
        }.toMutableList()

        filteredList = result
        adapter.updateList(filteredList)
        tvCount.text = "${filteredList.size} Anime"
        tvEmpty.visibility = if (filteredList.isEmpty()) TextView.VISIBLE else TextView.GONE
    }

    private fun showDetailDialog(anime: Anime) {
        AlertDialog.Builder(this)
            .setTitle("🎌 ${anime.title}")
            .setMessage(
                "🎭 Genre: ${anime.genre}\n" +
                        "📺 Episode: ${anime.episodes}\n" +
                        "⭐ Rating: ${anime.rating}/10\n" +
                        "📌 Status: ${anime.status}\n\n" +
                        "📖 Sinopsis:\n${anime.synopsis}"
            )
            .setPositiveButton("Tutup", null)
            .setNegativeButton(if (anime.isFavorite) "❌ Hapus Favorit" else "❤️ Tambah Favorit") { _, _ ->
                anime.isFavorite = !anime.isFavorite
                val msg = if (anime.isFavorite) "Ditambahkan ke favorit ❤️" else "Dihapus dari favorit"
                Snackbar.make(recyclerView, msg, Snackbar.LENGTH_SHORT).show()
                applyFilter()
            }
            .show()
    }

    private fun showAddDialog() {
        val dialog = Dialog(this)
        dialog.requestWindowFeature(Window.FEATURE_NO_TITLE)
        dialog.setContentView(R.layout.dialog_add_anime)
        dialog.window?.apply {
            setLayout(
                (resources.displayMetrics.widthPixels * 0.92).toInt(),
                ViewGroup.LayoutParams.WRAP_CONTENT
            )
            setBackgroundDrawableResource(android.R.color.transparent)
        }

        val etTitle = dialog.findViewById<TextInputEditText>(R.id.etDialogTitle)
        val etGenre = dialog.findViewById<TextInputEditText>(R.id.etDialogGenre)
        val etEpisodes = dialog.findViewById<TextInputEditText>(R.id.etDialogEpisodes)
        val etRating = dialog.findViewById<TextInputEditText>(R.id.etDialogRating)
        val spinnerStatus = dialog.findViewById<Spinner>(R.id.spinnerStatus)
        val etSynopsis = dialog.findViewById<TextInputEditText>(R.id.etDialogSynopsis)
        val btnSave = dialog.findViewById<Button>(R.id.btnSave)
        val btnCancel = dialog.findViewById<Button>(R.id.btnCancel)

        val statusOptions = arrayOf("Ongoing", "Completed")
        spinnerStatus.adapter = ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item, statusOptions)

        btnCancel.setOnClickListener { dialog.dismiss() }

        btnSave.setOnClickListener {
            val title = etTitle?.text.toString().trim()
            val genre = etGenre?.text.toString().trim()
            val episodes = etEpisodes?.text.toString().toIntOrNull() ?: 0
            val rating = etRating?.text.toString().toFloatOrNull() ?: 0f
            val status = spinnerStatus.selectedItem.toString()
            val synopsis = etSynopsis?.text.toString().trim()

            if (title.isEmpty() || genre.isEmpty()) {
                Toast.makeText(this, "Judul dan Genre wajib diisi!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val newAnime = Anime(
                id = animeList.size + 1,
                title = title,
                genre = genre,
                episodes = episodes,
                rating = rating.coerceIn(0f, 10f),
                status = status,
                synopsis = synopsis.ifEmpty { "Belum ada sinopsis." }
            )
            animeList.add(0, newAnime)
            applyFilter()
            Snackbar.make(recyclerView, "\"$title\" berhasil ditambahkan! 🎉", Snackbar.LENGTH_LONG).show()
            dialog.dismiss()
        }

        dialog.show()
    }
}