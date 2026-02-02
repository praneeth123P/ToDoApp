package com.example.todoapp.utils

import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment

object FragmentUtils {

    fun loadFragment(
        activity: AppCompatActivity,
        containerId: Int,
        fragment: Fragment,
        addToBackStack: Boolean = false
    ) {
        val transaction = activity.supportFragmentManager.beginTransaction()
            .replace(containerId, fragment)

        if (addToBackStack) {
            transaction.addToBackStack(fragment::class.java.simpleName)
        }

        transaction.commit()
    }
}
