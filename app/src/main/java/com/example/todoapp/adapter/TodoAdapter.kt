package com.example.todoapp.adapter

import android.graphics.Paint
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.todoapp.data.TodoItem
import com.example.todoapp.databinding.ItemTodoBinding

class TodoAdapter(
    private val todoList: MutableList<TodoItem>,
    private val onDeleteClick: (TodoItem, Int) -> Unit
) : RecyclerView.Adapter<TodoAdapter.TodoViewHolder>() {

    inner class TodoViewHolder(val binding: ItemTodoBinding)
        : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): TodoViewHolder {
        val binding = ItemTodoBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return TodoViewHolder(binding)
    }

    override fun onBindViewHolder(holder: TodoViewHolder, position: Int) {
        val todo = todoList[position]

        holder.binding.tvTitle.text = todo.title
        holder.binding.checkBox.isChecked = todo.isCompleted

        // Apply strike-through if completed
        applyStrike(holder, todo.isCompleted)

        holder.binding.checkBox.setOnCheckedChangeListener { _, isChecked ->
            todo.isCompleted = isChecked
            applyStrike(holder, isChecked)
        }

        holder.binding.ivDelete.setOnClickListener {
            onDeleteClick(todo, holder.adapterPosition)
        }
    }

    private fun applyStrike(holder: TodoViewHolder, completed: Boolean) {
        if (completed) {
            holder.binding.tvTitle.paintFlags =
                holder.binding.tvTitle.paintFlags or Paint.STRIKE_THRU_TEXT_FLAG
        } else {
            holder.binding.tvTitle.paintFlags =
                holder.binding.tvTitle.paintFlags and Paint.STRIKE_THRU_TEXT_FLAG.inv()
        }
    }

    override fun getItemCount(): Int = todoList.size
}

