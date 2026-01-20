package com.zurab.animeexplorer.ui.details

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import coil.load
import com.zurab.animeexplorer.AnimeExplorerApp
import com.zurab.animeexplorer.databinding.FragmentDetailsBinding
import com.zurab.animeexplorer.util.Anime

class DetailsFragment : Fragment() {

    private var _binding: FragmentDetailsBinding? = null
    private val binding get() = _binding!!

    private val viewModel: DetailsViewModel by viewModels {
        val app = requireActivity().application as AnimeExplorerApp
        DetailsViewModel.Factory(app.repository)
    }

    private lateinit var anime: Anime
    private var currentIsFavorite: Boolean = false

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentDetailsBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        anime = requireArguments().getParcelable("anime")
            ?: throw IllegalStateException("Anime argument is missing")

        binding.posterImage.load(anime.posterUrl) {
            crossfade(true)
        }
        binding.titleText.text = anime.title
        binding.scoreText.text = "Score: ${anime.score}"
        binding.synopsisText.text = anime.synopsis

        binding.backButton.setOnClickListener {
            findNavController().navigateUp()
        }

        viewModel.isFavorite(anime.malId).observe(viewLifecycleOwner) { isFav ->
            currentIsFavorite = isFav
            binding.favoriteButton.text = if (isFav) "Remove from Favorites" else "Add to Favorites"
        }

        binding.favoriteButton.setOnClickListener {
            viewModel.toggleFavorite(anime, currentIsFavorite)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
