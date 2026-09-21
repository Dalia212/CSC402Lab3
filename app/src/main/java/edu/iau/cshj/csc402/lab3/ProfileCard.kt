package edu.iau.cshj.csc402.lab3

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.ui.draw.clip
import android.content.res.Configuration
import edu.iau.cshj.csc402.lab3.ui.theme.CSC402Lab3Theme


// Task 1: Data Class
data class Student(
    val name: String,
    val program: String,
    val gpa: String,
    val email: String,
    val city: String
)

// Task 1, 2, 3: StudentCard Composable
@Composable
fun StudentCard(
    student: Student,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant
        )
    ) {
        Column(
            modifier = Modifier
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Task 3: Avatar Box with Status Badge
                Box(
                    modifier = Modifier.size(52.dp)
                ) {
                    // Avatar Image/Initials
                    Box(
                        modifier = Modifier
                            .size(52.dp)
                            .background(Color(0xFF1E293B), CircleShape),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "DA",
                            color = Color.White,
                            fontWeight = FontWeight.Bold,
                            fontSize = 16.sp
                        )
                    }

                    // Status Dot (Green badge with white border)
                    Box(
                        modifier = Modifier
                            .size(14.dp)
                            .align(Alignment.BottomEnd)
                            .background(Color.White, CircleShape)
                            .padding(2.dp)
                            .background(Color(0xFF22C55E), CircleShape)
                    )
                }

                Spacer(modifier = Modifier.width(12.dp))

                // Name and Program Column
                Column(
                    modifier = Modifier.weight(1f)
                ) {

                    Text(
                        text = student.name,
                        style = MaterialTheme.typography.titleLarge,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Text(
                        text = student.program,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }

                // GPA
                Text(
                    text = student.gpa,
                    style = MaterialTheme.typography.titleLarge,
                    color = MaterialTheme.colorScheme.primary
                )
            }

            HorizontalDivider()

            // Email and City
            Text(
                text = student.email,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Text(
                text = student.city,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant            )
        }
    }
}

// Task 1: Private Preview Function
@Preview(name = "Light", showBackground = true)
@Preview(
    name = "Dark",
    showBackground = true,
    uiMode = Configuration.UI_MODE_NIGHT_YES
)
@Composable
private fun StudentCardPreview() {
    val sampleStudent = Student( name = "Dalia Bakheet Aldosari",
        program = "Computer Science · Level 4",
        gpa = "4.62",
        email = "2240001234@iau.edu.sa",
        city = "Jubail, Eastern Province"
    )
    CSC402Lab3Theme {
        StudentCard(student = sampleStudent)
    }
}

@Composable
fun ChainA(modifier: Modifier = Modifier) {
    Text(
        "content",
        modifier = modifier
            .background(Color(0xFF3DDC84)) // أخضر
            .padding(24.dp) // بادينج بعد الخلفية
    )
}

@Composable
fun ChainB(modifier: Modifier = Modifier) {
    Text(
        "content",
        modifier = modifier
            .padding(24.dp)
            .background(Color(0xFF3DDC84))
    )
}

@Composable
fun ChainC(modifier: Modifier = Modifier) {
    Text(
        "content",
        modifier = modifier
            .clip(RoundedCornerShape(20.dp)) // زوايا دائرية
            .background(Color(0xFF3DDC84))
    )
}
@Preview(showBackground = true)
@Composable
fun ChainPreview()
{ MaterialTheme {
    Column {
        Text("Chain A:")
    ChainA()
    Spacer(modifier = Modifier.height(8.dp)) // مسافة
    Text("Chain B:")
    ChainB()
    Spacer(modifier = Modifier.height(8.dp)) // مسافة

    Text("Chain C:")
    ChainC()
}
}
}