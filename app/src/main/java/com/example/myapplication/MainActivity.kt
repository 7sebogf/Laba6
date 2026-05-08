package com.example.myapplication

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Toast
import com.example.myapplication.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Устанавливаем обработчики
        binding.btnSum.setOnClickListener {
            performOperation("sum")
        }

        binding.btnSubtract.setOnClickListener {
            performOperation("subtract")
        }

        binding.btnClear.setOnClickListener {
            clearFields()
        }

        // Долгое нажатие на кнопку очистки
        binding.btnClear.setOnLongClickListener {
            clearFields()
            Toast.makeText(this, "Поля очищены долгим нажатием", Toast.LENGTH_SHORT).show()
            true // Возвращаем true, чтобы сигнализировать, что событие обработано
        }
    }

    // Общий метод для получения и валидации чисел
    private fun getValidatedNumbers(): Pair<Double, Double>? {
        val firstNumberStr = binding.editNumberOne.text.toString()
        val secondNumberStr = binding.editNumberTwo.text.toString()

        // Проверка на пустоту
        if (firstNumberStr.isEmpty() || secondNumberStr.isEmpty()) {
            Toast.makeText(this, "Заполните оба поля", Toast.LENGTH_SHORT).show()
            binding.tvResult.text = "Ошибка ввода"
            return null
        }

        // Расширенная валидация с использованием toDoubleOrNull()
        val num1 = firstNumberStr.toDoubleOrNull()
        val num2 = secondNumberStr.toDoubleOrNull()

        if (num1 == null) {
            Toast.makeText(this, "Неверное число в первом поле: '$firstNumberStr'", Toast.LENGTH_SHORT).show()
            binding.tvResult.text = "Ошибка формата"
            return null
        }

        if (num2 == null) {
            Toast.makeText(this, "Неверное число во втором поле: '$secondNumberStr'", Toast.LENGTH_SHORT).show()
            binding.tvResult.text = "Ошибка формата"
            return null
        }

        return Pair(num1, num2)
    }

    // Метод для выполнения операций
    private fun performOperation(operation: String) {
        val numbers = getValidatedNumbers()
        if (numbers == null) return

        val (num1, num2) = numbers
        val result: Double
        val operationText: String

        when (operation) {
            "sum" -> {
                result = num1 + num2
                operationText = "сложение"
                binding.tvOperation.text = "Операция: сложение"
            }
            "subtract" -> {
                result = num1 - num2
                operationText = "вычитание"
                binding.tvOperation.text = "Операция: вычитание"
            }
            else -> return
        }

        // Форматирование результата (убираем .0 если целое)
        val resultText = if (result == result.toInt().toDouble()) {
            "Результат: ${result.toInt()}"
        } else {
            "Результат: $result"
        }
        binding.tvResult.text = resultText

        // Дополнительный Toast с подтверждением операции (опционально)
        Toast.makeText(this, "Выполнено $operationText: $result", Toast.LENGTH_SHORT).show()
    }

    // Метод для очистки всех полей
    private fun clearFields() {
        binding.editNumberOne.text.clear()
        binding.editNumberTwo.text.clear()
        binding.tvResult.text = "Результат: —"
        binding.tvOperation.text = "Операция: —"
    }
}