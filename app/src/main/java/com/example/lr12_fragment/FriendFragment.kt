package com.example.lr12_fragment

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageButton
import android.widget.TextView
import androidx.fragment.app.Fragment

class FriendFragment : Fragment() {

    // Метод onCreateView отвечает только за надувание (инфлейт) XML-разметки
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_friend, container, false)
    }

    // Метод onViewCreated - это аналог onCreate для фрагментов. Здесь мы пишем всю логику!
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Находим элементы внутри переданного вью (view.findViewById)
        val helloTextView: TextView = view.findViewById(R.id.hello_text)
        val imageButton: ImageButton = view.findViewById(R.id.imageButton)

        // Вешаем слушатель клика на картинку
        imageButton.setOnClickListener {
            helloTextView.text = "Hello Friend"
        }
    }
}