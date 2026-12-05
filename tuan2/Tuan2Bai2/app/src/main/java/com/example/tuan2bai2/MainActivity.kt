
package com.example.tuan2bai2

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

// Class lưu thông tin sinh viên
data class Student(
    val name: String,
    val email: String?,
    val phone: String?
)

class MainActivity : ComponentActivity() {

    // Hàm khởi tạo giao diện ứng dụng
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            StudentScreen()
        }
    }
}

// Hàm hiển thị danh sách sinh viên
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun StudentScreen() {

    // Khai báo danh sách 5 sinh viên
    val students = listOf(
        Student("Nguyễn Văn An", "an@sv.edu.vn", "0901 234 567"),
        Student("Trần Thị Bình", null, "0912 888 999"),
        Student("Lê Minh Chi", "chi@sv.edu.vn", null),
        Student("Phạm Quốc Dũng", null, null),
        Student("Võ Thanh Em", "em@sv.edu.vn", "0933 111 222")
    )

    // Dùng vòng lặp for để đếm sinh viên thiếu email
    var missingEmail = 0

    for (student in students) {
        if (student.email == null) {
            missingEmail++
        }
    }

    Scaffold(
        containerColor = Color(0xFFF1F1F6),

        // Thanh tiêu đề màu xanh
        topBar = {
            TopAppBar(
                title = {
                    Text("Danh sách sinh viên")
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color(0xFF244475),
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

            // Dùng for để hiển thị từng sinh viên
            for (student in students) {

                StudentItem(student)

                Spacer(modifier = Modifier.height(10.dp))
            }

            // Hiển thị tổng số sinh viên và số email bị thiếu
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(
                        Color(0xFFE1E7F3),
                        RoundedCornerShape(8.dp)
                    )
                    .padding(12.dp),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = "Tổng: ${students.size} sinh viên",
                    color = Color(0xFF244475),
                    fontSize = 14.sp
                )

                Row {
                    Text(
                        text = "Thiếu email: ",
                        color = Color(0xFF244475),
                        fontSize = 14.sp
                    )

                    Text(
                        text = "$missingEmail",
                        color = Color.Red,
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }
    }
}

// Hàm hiển thị thông tin của một sinh viên
@Composable
fun StudentItem(student: Student) {

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(
                Color.White,
                RoundedCornerShape(10.dp)
            )
            .padding(14.dp)
    ) {

        // Hiển thị tên sinh viên
        Text(
            text = student.name,
            fontWeight = FontWeight.Bold,
            fontSize = 16.sp,
            color = Color.Black
        )

        Spacer(modifier = Modifier.height(4.dp))

        // Dùng toán tử ?: để xử lý email null
        Text(
            text = "Email: ${student.email ?: "Chưa cập nhật"}",
            color = if (student.email == null)
                Color(0xFFB54A4A) else Color.Gray,
            fontStyle = if (student.email == null)
                FontStyle.Italic else FontStyle.Normal,
            fontSize = 14.sp
        )

        // Dùng toán tử ?: để xử lý số điện thoại null
        Text(
            text = "SĐT: ${student.phone ?: "Chưa cập nhật"}",
            color = if (student.phone == null)
                Color(0xFFB54A4A) else Color.Gray,
            fontStyle = if (student.phone == null)
                FontStyle.Italic else FontStyle.Normal,
            fontSize = 14.sp
        )
    }
}
