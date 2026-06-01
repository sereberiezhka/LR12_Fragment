package com.example.lr12_fragment

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.fragment.app.Fragment

class CounterFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_counter, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val counterText: TextView = view.findViewById(R.id.counter_text)
        val plusButton: Button = view.findViewById(R.id.plus_button)
        val minusButton: Button = view.findViewById(R.id.minus_button)

        // При клике на плюс увеличиваем счетчик (стр. 10)
        plusButton.setOnClickListener {
            var counterValue = Integer.parseInt(counterText.text.toString())
            counterText.text = (++counterValue).toString()
        }

        // При клике на минус уменьшаем счетчик, но не даем ему уйти ниже нуля! (стр. 10)
        minusButton.setOnClickListener {
            var counterValue = Integer.parseInt(counterText.text.toString())
            if (counterValue > 0) {
                counterText.text = (--counterValue).toString()
            }
        }
    }
}