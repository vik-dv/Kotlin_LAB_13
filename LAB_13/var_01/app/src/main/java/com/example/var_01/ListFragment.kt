package com.example.var_01

import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.var_01.databinding.FragmentListBinding

class ListFragment : Fragment(R.layout.fragment_list) {

    private var _binding: FragmentListBinding? = null
    private val binding get() = _binding!!

    private lateinit var adapter: ListAdapter
    private var nextId = 0L

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        _binding = FragmentListBinding.bind(view)

        adapter = ListAdapter(generateInitialData().toMutableList()) { item, _ ->
            Toast.makeText(
                requireContext(),
                "${item.title}: liked=${item.liked}",
                Toast.LENGTH_SHORT
            ).show()
        }

        binding.recyclerView.layoutManager = LinearLayoutManager(requireContext())
        binding.recyclerView.adapter = adapter
        binding.recyclerView.setHasFixedSize(true)

        binding.fab.setOnClickListener {
            val newItem = ListItem.SimpleItem(
                id = nextId++,
                title = "Новый элемент #${nextId}",
                subtitle = "Добавлен через FAB"
            )
            adapter.addItem(newItem)
            binding.recyclerView.smoothScrollToPosition(adapter.itemCount - 1)
        }
    }

    private fun generateInitialData(): List<ListItem> {
        val data = mutableListOf<ListItem>()
        repeat(5) { i ->
            data += ListItem.ImageItem(nextId++, "Картинка #$i", R.mipmap.ic_launcher)
            data += ListItem.SimpleItem(nextId++, "Заголовок #$i", "Описание для $i")
        }
        return data
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}