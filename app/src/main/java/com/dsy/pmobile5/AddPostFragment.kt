package com.dsy.pmobile5

import android.net.Uri
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.core.view.isVisible
import androidx.fragment.app.viewModels
import coil.load
import com.dsy.pmobile5.databinding.FragmentAddPostBinding
import com.google.android.material.bottomsheet.BottomSheetDialogFragment


class AddPostFragment(
    private val onPostSaved: () -> Unit
) : BottomSheetDialogFragment() {

    private var _binding: FragmentAddPostBinding? = null
    private val binding get() = _binding!!

    private val postViewModel: PostViewModel by viewModels()

    private var postToEdit: Post? = null

    private var selectedImageUri: Uri? = null

    private val pickImageLauncher =
        registerForActivityResult(ActivityResultContracts.GetContent()) { uri: Uri? ->
            uri?.let {
                selectedImageUri = it
                binding.ivImagePreview.load(it)
                binding.ivImagePreview.isVisible = true
                binding.btnAddImage.text = "Ganti Gambar"
            }
        }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentAddPostBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        arguments?.let {
            postToEdit = it.getParcelable("POST_TO_EDIT")
        }

        if (postToEdit != null) {
            setupEditMode()
        } else {
            setupAddMode()
        }

        binding.btnAddImage.setOnClickListener {
            pickImageLauncher.launch("image/*")
        }

        binding.btnSimpan.setOnClickListener {
            simpanPost()
        }
    }

    private fun setupEditMode() {
        binding.tvDialogTitle.text = getString(R.string.edit_post)
        binding.etUsername.setText(postToEdit!!.username)
        binding.etCaption.setText(postToEdit!!.caption)

        selectedImageUri = Uri.parse(postToEdit!!.imageUri)

        binding.ivImagePreview.load(selectedImageUri)
        binding.ivImagePreview.isVisible = true
        binding.btnAddImage.text = "Ganti Gambar"
    }

    private fun setupAddMode() {
        binding.tvDialogTitle.text = getString(R.string.buat_post_baru)
    }

    private fun simpanPost() {
        val username = binding.etUsername.text.toString().trim()
        val caption = binding.etCaption.text.toString().trim()

        if (username.isEmpty() || caption.isEmpty() || selectedImageUri == null) {
            tampilkanToast(getString(R.string.error_form_kosong))
            return
        }

        val daftarAvatar = listOf(
            "avaaiya",
            "avar_cewe",
            "avatar_cowo",
            "cool",
            "user_chwnnop"
        )

        val avatarTerpilih = postToEdit?.userAvatar ?: daftarAvatar.random()

        if (postToEdit != null) {
            val updatedPost = postToEdit!!.copy(
                username = username,
                caption = caption,
                imageUri = selectedImageUri.toString(),
                userAvatar = avatarTerpilih
            )
            postViewModel.update(updatedPost)
            tampilkanToast("Post diperbarui!")
        } else {
            val newPost = Post(
                username = username,
                caption = caption,
                imageUri = selectedImageUri.toString(),
                userAvatar = avatarTerpilih
            )
            postViewModel.insert(newPost)
            tampilkanToast("Post berhasil dibuat!")
        }

        onPostSaved()
        dismiss()
    }

    private fun tampilkanToast(pesan: String) {
        Toast.makeText(requireContext(), pesan, Toast.LENGTH_SHORT).show()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

    companion object {
        const val TAG = "AddPostFragment"

        fun newInstance(
            post: Post? = null,
            onPostSaved: () -> Unit
        ): AddPostFragment {
            val fragment = AddPostFragment(onPostSaved)
            post?.let {
                val args = Bundle()
                args.putParcelable("POST_TO_EDIT", it)
                fragment.arguments = args
            }
            return fragment
        }
    }
}