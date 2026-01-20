package com.zurab.animeexplorer.ui.favorites

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.zurab.animeexplorer.AnimeExplorerApp
import com.zurab.animeexplorer.R
import com.zurab.animeexplorer.databinding.FragmentFavoritesBinding
import com.zurab.animeexplorer.ui.common.AnimeAdapter

class FavoritesFragment : Fragment() {

    private var _binding: FragmentFavoritesBinding? = null
    private val binding get() = _binding!!

    private val viewModel: FavoritesViewModel by viewModels {
        val app = requireActivity().application as AnimeExplorerApp
        FavoritesViewModel.Factory(app.repository)
    }

    private lateinit var adapter: AnimeAdapter

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentFavoritesBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        adapter = AnimeAdapter { anime ->
            val bundle = Bundle().apply { putParcelable("anime", anime) }
            findNavController().navigate(R.id.action_favoritesFragment_to_detailsFragment, bundle)
        }

        binding.recyclerView.layoutManager = LinearLayoutManager(requireContext())
        binding.recyclerView.adapter = adapter

        viewModel.favorites.observe(viewLifecycleOwner) { list ->
            binding.emptyText.visibility = if (list.isEmpty()) View.VISIBLE else View.GONE
            adapter.submitList(list)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
