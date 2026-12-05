package com.glassfund

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            GlassFundApp()
        }
    }
}

@Composable
fun GlassFundApp() {
    var firstAmount by remember { mutableStateOf("0") }
    var secondAmount by remember { mutableStateOf("0") }

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = Color(0xFF10131C)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                text = "GLASS FUND",
                color = Color.White,
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(32.dp))

            AmountField(
                title = "Первый счёт",
                amount = firstAmount,
                onAmountChange = { firstAmount = it }
            )

            Spacer(modifier = Modifier.height(20.dp))

            AmountField(
                title = "Второй счёт",
                amount = secondAmount,
                onAmountChange = { secondAmount = it }
            )
        }
    }
}

@Composable
fun AmountField(
    title: String,
    amount: String,
    onAmountChange: (String) -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color(0xFF252B3A)
        )
    ) {
        Column(
            modifier = Modifier.padding(20.dp)
        ) {
            Text(
                text = title,
                color = Color.White,
                fontSize = 18.sp
            )

            Spacer(modifier = Modifier.height(12.dp))

            OutlinedTextField(
                value = amount,
                onValueChange = onAmountChange,
                label = { Text("Сумма в BYN") },
                singleLine = true,
                modifier = Modifier.fillMaxWidth()
            )
        }
    }
}