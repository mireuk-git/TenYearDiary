
package com.example.tenyeardiary

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.text.input.KeyboardCapitalization
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import java.util.Locale

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            MaterialTheme {
                DiaryScreen()
            }
        }
    }
}

@Composable
fun DiaryScreen() { // UI
    var diary by rememberSaveable {
        mutableStateOf("")
    }

    var message by rememberSaveable {
        mutableStateOf("")
    }

    val today = LocalDate.now().format(
        DateTimeFormatter.ofPattern(
            "yyyy년 M월 d일",
            Locale.KOREAN
        )
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(20.dp)
    ) {
        Text(
            text = "TEN YEAR DIARY",
            fontSize = 14.sp,
            color = MaterialTheme.colorScheme.secondary
        )

        Text(
            text = "오늘의 기록",
            fontSize = 28.sp
        )

        Text(
            text = today,
            fontSize = 18.sp,
            color = MaterialTheme.colorScheme.secondary
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "오늘은 어떤 하루였나요?",
            fontSize = 16.sp
        )

        OutlinedTextField(
            value = diary,
            onValueChange = {
                if (it.length <= 50) {
                    diary = it
                    message = ""
                }
            },
            modifier = Modifier.fillMaxWidth(),
            placeholder = {
                Text("오늘 있었던 일을 적어주세요.")
            },
            minLines = 3,
            maxLines = 3,
            shape = RoundedCornerShape(12.dp),
            keyboardOptions = KeyboardOptions(
                capitalization = KeyboardCapitalization.Sentences
            ),
            supportingText = {
                Text("${diary.length} / 50자")
            }
        )

        Button(
            onClick = {
                message = "입력 확인 완료! 실제 저장 기능은 다음 단계에서 추가합니다."
            },
            modifier = Modifier.fillMaxWidth(),
            enabled = diary.isNotBlank()
        ) {
            Text("기록 저장")
        }

        if (message.isNotEmpty()) {
            Text(
                text = message,
                color = MaterialTheme.colorScheme.primary
            )
        }
    }
}
