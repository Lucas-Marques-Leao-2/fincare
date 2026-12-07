package com.example.fincare.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.fincare.ui.screen.TextDark
import com.example.fincare.ui.screen.TextMuted
import com.example.fincare.ui.theme.FincareBlue

@Composable
fun SectionTitle(text: String) {
    Text(
        text,
        fontSize = 24.sp,
        fontWeight = FontWeight.SemiBold,
        color = TextDark,
        modifier = Modifier.padding(start = 16.dp, end = 16.dp, top = 28.dp, bottom = 12.dp),
    )
}

@Composable
fun EmptyText(text: String) {
    Text(text, color = TextMuted, modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp))
}

@Composable
fun SeeMore(onClick: () -> Unit) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp),
        contentAlignment = Alignment.CenterEnd,
    ) {
        Text(
            "Ver mais",
            fontWeight = FontWeight.SemiBold,
            fontSize = 13.sp,
            color = TextDark,
            modifier = Modifier.clickable { onClick() },
        )
    }
}

@Composable
fun CategoryItem(name: String, amount: Double, color: Color) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Box(
            modifier = Modifier
                .size(40.dp)
                .clip(RoundedCornerShape(8.dp))
                .background(color),
            contentAlignment = Alignment.Center,
        ) {
            Text(name.take(1).uppercase(), color = Color.White, fontWeight = FontWeight.Bold)
        }
        Column(modifier = Modifier.padding(start = 10.dp)) {
            Text(formatBrl(amount), fontWeight = FontWeight.SemiBold, fontSize = 15.sp, color = TextDark)
            Text(name, color = TextMuted, fontSize = 12.sp)
        }
    }
}

@Composable
fun SimpleRow(title: String, subtitle: String, value: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 10.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Column(modifier = Modifier.weight(1f)) {
            Text(title, fontWeight = FontWeight.SemiBold, fontSize = 15.sp, color = TextDark)
            Text(subtitle, color = TextMuted, fontSize = 12.sp)
        }
        Text(value, color = FincareBlue, fontWeight = FontWeight.SemiBold, fontSize = 15.sp)
    }
}
