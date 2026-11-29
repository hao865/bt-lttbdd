package com.example.tun1

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {

    // Hàm khởi tạo và hiển thị giao diện ứng dụng
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            ProfileScreen()
        }
    }
}

// Hàm thiết kế giao diện thông tin sinh viên
@Composable
fun ProfileScreen() {

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF4F8FC))
            .systemBarsPadding()
    ) {

        // Thanh chứa nút quay lại và chỉnh sửa
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(20.dp),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {

            // Nút quay lại
            OutlinedButton(
                onClick = { },
                modifier = Modifier.size(44.dp),
                shape = RoundedCornerShape(6.dp),
                contentPadding = PaddingValues(0.dp)
            ) {
                Text(
                    text = "←",
                    fontSize = 24.sp,
                    color = Color.Black
                )
            }

            // Nút chỉnh sửa thông tin
            OutlinedButton(
                onClick = { },
                modifier = Modifier.size(44.dp),
                shape = RoundedCornerShape(6.dp),
                contentPadding = PaddingValues(0.dp)
            ) {
                Text(
                    text = "✎",
                    fontSize = 24.sp,
                    color = Color(0xFF438F83)
                )
            }
        }

        // Hiển thị thông tin sinh viên
        Column(
            modifier = Modifier
                .align(Alignment.Center)
                .offset(y = (-40).dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            // Hiển thị ảnh đại diện hình tròn
            Image(
                painter = painterResource(R.drawable.avatar),
                contentDescription = "Ảnh đại diện",
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .size(160.dp)
                    .clip(CircleShape)
            )

            // Khoảng cách giữa ảnh và họ tên
            Spacer(modifier = Modifier.height(16.dp))

            // Hiển thị họ tên sinh viên
            Text(
                text = "Nguyễn Thanh Hảo",
                fontSize = 26.sp,
                fontWeight = FontWeight.Bold,
                color = Color.Black
            )

            Spacer(modifier = Modifier.height(4.dp))

            // Hiển thị mã số sinh viên
            Text(
                text = "SV 070306008655",
                fontSize = 20.sp,
                color = Color.Gray
            )
        }
    }
}
