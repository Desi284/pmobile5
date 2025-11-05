package com.dsy.pmobile5

import android.os.Bundle
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.dsy.pmobile5.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private val postViewModel: PostViewModel by viewModels()
    private lateinit var storyAdapter: StoryAdapter
    private lateinit var postAdapter: PostAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // INI KUNCINYA. SEMUA DIPANGGIL, GA ADA YANG DI-KOMEN!
        setupStoryRecyclerView()
        setupPostRecyclerView() // <- Buat nampilin Post
        observePosts()          // <- Buat nampilin Post
        setupClickListeners()   // <- Buat nampilin FAB
    }

    private fun setupStoryRecyclerView() {
        val dummyStories = createDummyStories()
        storyAdapter = StoryAdapter(dummyStories)
        binding.rvStories.apply {
            layoutManager = LinearLayoutManager(this@MainActivity, LinearLayoutManager.HORIZONTAL, false)
            adapter = storyAdapter
        }
    }

    private fun createDummyStories(): List<Story> {

        return listOf(
            Story("Viya", R.drawable.avaaiya),
            Story("Cewe Keren", R.drawable.avar_cewe),
            Story("Cowo Keren", R.drawable.avatar_cowo),
            Story("Cool", R.drawable.cool),
            Story("Chawnnop", R.drawable.user_chwnnop),
            Story("Viya Lagi", R.drawable.avaaiya),
            Story("Cewe Lagi", R.drawable.avar_cewe),
            Story("Cowo Lagi", R.drawable.avatar_cowo),
            Story("Cool Lagi", R.drawable.cool),
            Story("Chawnnop Lagi", R.drawable.user_chwnnop)
        )
    }

    private fun setupPostRecyclerView() {
        postAdapter = PostAdapter(
            onOptionClick = { post ->
                showPostOptionsDialog(post)
            }
        )
        binding.rvPosts.apply {
            layoutManager = LinearLayoutManager(this@MainActivity)
            adapter = postAdapter
        }
    }

    private fun observePosts() {
        postViewModel.allPosts.observe(this) { posts ->
            postAdapter.submitList(posts)
        }
    }

    private fun setupClickListeners() {
        binding.fabAddPost.setOnClickListener {
            showAddPostFragment(null)
        }
    }

    private fun showAddPostFragment(post: Post?) {
        val addPostFragment = AddPostFragment.newInstance(post) {
            binding.rvPosts.smoothScrollToPosition(0)
        }
        addPostFragment.show(supportFragmentManager, AddPostFragment.TAG)
    }

    private fun showPostOptionsDialog(post: Post) {
        val options = arrayOf(getString(R.string.edit), getString(R.string.hapus))
        AlertDialog.Builder(this)
            .setTitle(R.string.pilih_aksi)
            .setItems(options) { dialog, which ->
                when (which) {
                    0 -> showAddPostFragment(post)
                    1 -> {
                        postViewModel.delete(post)
                        Toast.makeText(this, R.string.post_dihapus, Toast.LENGTH_SHORT).show()
                    }
                }
            }
            .show()
    }
}