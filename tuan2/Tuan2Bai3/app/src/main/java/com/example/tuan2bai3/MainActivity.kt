
package com.example.tuan2bai3

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {

    // Hàm khởi tạo giao diện ứng dụng
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            GradeScreen()
        }
    }
}

// Hàm xếp loại học lực dựa vào điểm
fun xepLoai(diem: Double): String {
    if (diem < 0 || diem > 10) {
        return "Không hợp lệ"
    } else if (diem >= 8.0) {
        return "Giỏi"
    } else if (diem >= 6.5) {
        return "Khá"
    } else if (diem >= 5.0) {
        return "Trung bình"
    } else {
        return "Yếu"
    }
}

// Hàm chọn màu chữ theo xếp loại
fun mauChu(loai: String): Color {
    if (loai == "Giỏi") {
        return Color(0xFF387744)
    } else if (loai == "Khá") {
        return Color(0xFF315E9A)
    } else if (loai == "Trung bình") {
        return Color(0xFFA47A29)
    } else if (loai == "Yếu") {
        return Color(0xFFB65353)
    } else {
        return Color.Gray
    }
}

// Hàm chọn màu nền theo xếp loại
fun mauNen(loai: String): Color {
    return mauChu(loai).copy(alpha = 0.12f)
}

// Hàm thiết kế giao diện xếp loại học lực
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun GradeScreen() {

    // Khai báo điểm trung bình
    val diem = 8.5
    val loai = xepLoai(diem)

    // Danh sách điểm kiểm tra thêm
    val danhSach = listOf(9.0, 7.0, 5.5, 3.0, 11.0)

    Scaffold(
        containerColor = Color(0xFFF1F1F6),
        topBar = {
            TopAppBar(
                title = {
                    Text("Xếp loại học lực")
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color(0xFF2D4173),
                    titleContentColor = Color.White
                )
            )
        }
    ) { padding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp)
        ) {

            // Khung hiển thị điểm trung bình
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(
                        Color.White,
                        RoundedCornerShape(12.dp)
                    )
                    .padding(18.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {

                Text(
                    text = "Điểm trung bình",
                    color = Color.Gray,
                    fontSize = 15.sp
                )

                Text(
                    text = "$diem",
                    fontSize = 56.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF20232D)
                )

                Spacer(modifier = Modifier.height(12.dp))

                // Hiển thị xếp loại với màu tương ứng
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(
                            mauNen(loai),
                            RoundedCornerShape(10.dp)
                        )
                        .padding(12.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = loai,
                        color = mauChu(loai),
                        fontSize = 22.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            // Tiêu đề phần kiểm tra thêm
            Text(
                text = "KIỂM TRA THÊM",
                color = Color.Gray,
                fontSize = 14.sp,
                fontWeight = FontWeight.Medium
            )

            Spacer(modifier = Modifier.height(10.dp))

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(
                        Color.White,
                        RoundedCornerShape(12.dp)
                    )
                    .padding(12.dp)
            ) {

                // Dùng for để hiển thị các điểm kiểm tra
                for (d in danhSach) {

                    val ketQua = xepLoai(d)

                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 12.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {

                        Text(
                            text = "Điểm ${d.toString().removeSuffix(".0")}",
                            color = Color.Black,
                            fontSize = 16.sp
                        )

                        // Khung màu của kết quả xếp loại
                        Box(
                            modifier = Modifier
                                .background(
                                    mauNen(ketQua),
                                    RoundedCornerShape(5.dp)
                                )
                                .padding(
                                    horizontal = 10.dp,
                                    vertical = 4.dp
                                )
                        ) {
                            Text(
                                text = ketQua,
                                color = mauChu(ketQua),
                                fontWeight = FontWeight.Medium,
                                fontSize = 13.sp
                            )
                        }
                    }

                    // Đường phân cách giữa các dòng
                    if (d != danhSach.last()) {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(1.dp)
                                .background(Color(0xFFF1F1F1))
                        )
                    }
                }
            }
        }
    }
}
