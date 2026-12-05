package com.example.bai1tuan2

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {

    // Hàm khởi tạo giao diện ứng dụng
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            CalculatorScreen()
        }
    }
}

// Hàm tính toán dựa trên hai số và phép toán được chọn
fun calculate(a: String, b: String, operator: String): String {

    // Chuyển chuỗi nhập vào thành số
    val number1 = a.toDoubleOrNull() ?: return ""
    val number2 = b.toDoubleOrNull() ?: return ""

    // Thực hiện phép toán tương ứng
    val result = when (operator) {
        "+" -> number1 + number2
        "-" -> number1 - number2
        "*" -> number1 * number2
        "/" -> {
            if (number2 == 0.0) {
                return "Không thể chia cho 0"
            }
            number1 / number2
        }
        else -> return ""
    }

    // Bỏ phần .0 nếu kết quả là số nguyên
    return result.toString().removeSuffix(".0")
}

// Hàm thiết kế giao diện máy tính
@Composable
fun CalculatorScreen() {

    // Quản lý trạng thái hai số và phép toán
    var number1 by rememberSaveable { mutableStateOf("") }
    var number2 by rememberSaveable { mutableStateOf("") }
    var selectedOperator by rememberSaveable { mutableStateOf("") }

    // Tự động tính lại khi dữ liệu thay đổi
    val result = calculate(number1, number2, selectedOperator)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
            .systemBarsPadding()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Spacer(modifier = Modifier.height(100.dp))

        // Tiêu đề
        Text(
            text = "Thực hành 03",
            fontSize = 20.sp,
            fontWeight = FontWeight.Medium,
            color = Color.Black
        )

        Spacer(modifier = Modifier.height(65.dp))

        // Ô nhập số thứ nhất
        OutlinedTextField(
            value = number1,
            onValueChange = { number1 = it },
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            singleLine = true,
            placeholder = { Text("Nhập số thứ nhất") },
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Number
            )
        )

        Spacer(modifier = Modifier.height(24.dp))

        // Hàng chứa bốn nút phép toán
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {

            OperatorButton(
                symbol = "+",
                color = Color(0xFFD94B45),
                selected = selectedOperator == "+",
                onClick = { selectedOperator = "+" }
            )

            OperatorButton(
                symbol = "-",
                color = Color(0xFFDFAC4C),
                selected = selectedOperator == "-",
                onClick = { selectedOperator = "-" }
            )

            OperatorButton(
                symbol = "*",
                color = Color(0xFF603BE0),
                selected = selectedOperator == "*",
                onClick = { selectedOperator = "*" }
            )

            OperatorButton(
                symbol = "/",
                color = Color(0xFF202020),
                selected = selectedOperator == "/",
                onClick = { selectedOperator = "/" }
            )
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Ô nhập số thứ hai
        OutlinedTextField(
            value = number2,
            onValueChange = { number2 = it },
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            singleLine = true,
            placeholder = { Text("Nhập số thứ hai") },
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Number
            )
        )

        Spacer(modifier = Modifier.height(12.dp))

        // Hiển thị kết quả tính toán
        Text(
            text = "Kết quả: $result",
            modifier = Modifier.fillMaxWidth(),
            fontSize = 18.sp,
            color = Color.Black
        )
    }
}

// Hàm tạo nút phép toán và viền khi được chọn
@Composable
fun OperatorButton(
    symbol: String,
    color: Color,
    selected: Boolean,
    onClick: () -> Unit
) {

    Box(
        modifier = Modifier
            .size(52.dp)
            .background(color, RoundedCornerShape(8.dp))
            .border(
                width = if (selected) 4.dp else 0.dp,
                color = if (selected)
                    Color.Black else Color.Transparent,
                shape = RoundedCornerShape(8.dp)
            )
            .clickable { onClick() },
        contentAlignment = Alignment.Center
    ) {

        // Ký hiệu phép toán
        Text(
            text = symbol,
            color = Color.White,
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold
        )
    }
}
