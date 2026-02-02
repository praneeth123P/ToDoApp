package com.example.todoapp.ui

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.todoapp.adapter.TodoAdapter
import com.example.todoapp.data.TodoItem
import com.example.todoapp.databinding.FragmentTodoBinding
import com.google.android.material.snackbar.Snackbar

class TodoFragment : Fragment() {

    private var _binding: FragmentTodoBinding? = null
    private val binding get() = _binding!!

    private val todoList = mutableListOf<TodoItem>()
    private lateinit var todoAdapter: TodoAdapter

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentTodoBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {

        todoAdapter = TodoAdapter(todoList) { deletedItem, position ->
            if (position != RecyclerView.NO_POSITION) {

                // Remove item
                todoList.removeAt(position)
                todoAdapter.notifyItemRemoved(position)
                updateUI()

                // Undo option
                Snackbar.make(binding.root, "Task deleted", Snackbar.LENGTH_LONG)
                    .setAction("UNDO") {
                        todoList.add(position, deletedItem)
                        todoAdapter.notifyItemInserted(position)
                        updateUI()
                    }
                    .show()
            }
        }

        binding.recyclerView.layoutManager = LinearLayoutManager(requireContext())
        binding.recyclerView.adapter = todoAdapter

        binding.btnAdd.setOnClickListener {
            addTask()
        }

        updateUI()
    }

    //for add task
    private fun addTask() {
        val taskName = binding.etTask.text.toString().trim()

        if (taskName.isEmpty()) {
            Snackbar.make(binding.root, "Please add a Task Name", Snackbar.LENGTH_LONG).show()
            return
        }

        todoList.add(TodoItem(taskName))
        todoAdapter.notifyItemInserted(todoList.size - 1)
        binding.etTask.text?.clear()
        updateUI()
    }

    //for update ui
    private fun updateUI() {
        if (todoList.isEmpty()) {
            binding.tvEmpty.visibility = View.VISIBLE
            binding.recyclerView.visibility = View.GONE
        } else {
            binding.tvEmpty.visibility = View.GONE
            binding.recyclerView.visibility = View.VISIBLE
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}

