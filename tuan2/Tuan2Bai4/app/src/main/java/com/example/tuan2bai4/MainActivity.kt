
package com.example.tuan2bai4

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
import java.util.Locale

// Class lưu tên và điểm của sinh viên
data class Student(
    val name: String,
    val score: Double?
)

class MainActivity : ComponentActivity() {

    // Hàm khởi tạo giao diện ứng dụng
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            ClassScoreScreen()
        }
    }
}

// Hàm xếp loại học lực của sinh viên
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

// Hàm hiển thị bảng điểm của lớp
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ClassScoreScreen() {

    // Khai báo danh sách sinh viên
    val students = listOf(
        Student("Nguyễn Văn An", 9.0),
        Student("Trần Thị Bình", 7.2),
        Student("Lê Minh Chi", null),
        Student("Phạm Quốc Dũng", 4.5),
        Student("Võ Thanh Em", 5.8)
    )

    // Khai báo các biến thống kê
    var tongDiem = 0.0
    var soCoDiem = 0
    var soGioi = 0
    var chuaCoDiem = 0
    var diemCaoNhat = 0.0

    // Dùng for và if để tính toán thống kê
    for (student in students) {

        val diem = student.score

        if (diem == null) {

            // Đếm sinh viên chưa có điểm
            chuaCoDiem++

        } else {

            // Tính tổng điểm và số sinh viên có điểm
            tongDiem += diem
            soCoDiem++

            // Đếm sinh viên giỏi
            if (xepLoai(diem) == "Giỏi") {
                soGioi++
            }

            // Tìm điểm cao nhất
            if (diem > diemCaoNhat) {
                diemCaoNhat = diem
            }
        }
    }

    // Tính điểm trung bình, bỏ qua sinh viên chưa có điểm
    val diemTrungBinh = if (soCoDiem > 0) {
        tongDiem / soCoDiem
    } else {
        0.0
    }

    Scaffold(
        containerColor = Color(0xFFF1F1F6),
        topBar = {
            TopAppBar(
                title = {
                    Text("Bảng điểm lớp")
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

            // Khung thống kê điểm trung bình
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(
                        Color(0xFF2D4173),
                        RoundedCornerShape(14.dp)
                    )
                    .padding(16.dp)
            ) {

                Text(
                    text = "Điểm trung bình lớp",
                    color = Color(0xFFB8C6E0),
                    fontSize = 14.sp
                )

                // Hiển thị điểm trung bình với hai chữ số thập phân
                Text(
                    text = if (soCoDiem > 0)
                        String.format(
                            Locale.US,
                            "%.2f",
                            diemTrungBinh
                        )
                    else "—",
                    color = Color.White,
                    fontSize = 42.sp,
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(12.dp))

                // Đường phân cách
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(1.dp)
                        .background(Color(0xFF53658D))
                )

                Spacer(modifier = Modifier.height(12.dp))

                // Hiển thị các thông tin thống kê
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {

                    StatisticItem(
                        title = "Giỏi",
                        value = "$soGioi"
                    )

                    StatisticItem(
                        title = "Chưa có điểm",
                        value = "$chuaCoDiem"
                    )

                    StatisticItem(
                        title = "Cao nhất",
                        value = if (soCoDiem > 0)
                            "$diemCaoNhat" else "—"
                    )
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            // Tiêu đề danh sách sinh viên
            Text(
                text = "DANH SÁCH · ${students.size} SINH VIÊN",
                color = Color.Gray,
                fontSize = 14.sp,
                fontWeight = FontWeight.Medium
            )

            Spacer(modifier = Modifier.height(10.dp))

            // Dùng for để hiển thị từng sinh viên
            for (student in students) {

                StudentItem(student)

                Spacer(modifier = Modifier.height(10.dp))
            }
        }
    }
}

// Hàm hiển thị một mục thống kê
@Composable
fun StatisticItem(title: String, value: String) {

    Column {

        Text(
            text = title,
            color = Color(0xFFB8C6E0),
            fontSize = 12.sp
        )

        Text(
            text = value,
            color = Color.White,
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold
        )
    }
}

// Hàm hiển thị tên, điểm và xếp loại của sinh viên
@Composable
fun StudentItem(student: Student) {

    // Kiểm tra sinh viên đã có điểm hay chưa
    val loai = if (student.score == null) {
        "Chưa có điểm"
    } else {
        xepLoai(student.score)
    }

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(
                Color.White,
                RoundedCornerShape(12.dp)
            )
            .padding(14.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {

        Column {

            // Hiển thị tên sinh viên
            Text(
                text = student.name,
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF20232D)
            )

            Spacer(modifier = Modifier.height(3.dp))

            // Hiển thị xếp loại học lực
            Text(
                text = loai,
                color = mauChu(loai),
                fontSize = 13.sp
            )
        }

        // Hiển thị điểm hoặc dấu gạch nếu chưa có điểm
        Text(
            text = student.score?.toString() ?: "—",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            color = if (student.score == null)
                Color.Gray else Color(0xFF20232D)
        )
    }
}
