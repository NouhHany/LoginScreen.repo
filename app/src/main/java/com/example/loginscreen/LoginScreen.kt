package com.example.loginscreen

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material.icons.filled.ArrowForward
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun LoginScreen() {
	var phoneNumber by remember { mutableStateOf("+44 7xxxxxxxx") }
	var isChecked by remember { mutableStateOf(false) }
	Column(
		modifier = Modifier
            .fillMaxSize()
            .padding(16.dp, top = 70.dp, end = 16.dp),
		//verticalArrangement = Arrangement.Center,
		horizontalAlignment = Alignment.CenterHorizontally
	) {
		Text(
			"One last step",
			fontSize = 25.sp,
			textAlign = TextAlign.Center
		)
		Spacer(modifier = Modifier.height(16.dp))
		Text(
			text = buildAnnotatedString {
				append("Please login or signup for a\n")
				withStyle(style = SpanStyle(fontWeight = FontWeight.Bold)) {
					append("free")
				}
				append(" account to continue")
			},
			fontSize = 14.sp,
			textAlign = TextAlign.Center
		)
		Spacer(modifier = Modifier.height(32.dp))
		OutlinedTextField(
			value = phoneNumber,
			onValueChange = { phoneNumber = it },
			leadingIcon = {
				Row(
					verticalAlignment = Alignment.CenterVertically
				) {
					Icon(
						painter = painterResource(id = R.drawable.eng3),
						contentDescription = "Country code",
						modifier = Modifier.size(40.dp),
						tint = Color.Unspecified
					)
					Spacer(modifier = Modifier.width(4.dp))
					Icon(
						imageVector = Icons.Default.ArrowDropDown,
						contentDescription = "Flags"
					)
				}
			},
			modifier = Modifier.fillMaxWidth(),
			shape = RoundedCornerShape(16.dp)
		)
		Text(
			"We will use this to verify your account",
			fontSize = 12.sp,
			modifier = Modifier
                .fillMaxWidth()
                .padding(top = 4.dp)
		)
		Spacer(modifier = Modifier.height(16.dp))
		Row(
			verticalAlignment = Alignment.CenterVertically,
			modifier = Modifier.fillMaxWidth()
		) {
			Checkbox(
				checked = isChecked,
				onCheckedChange = { isChecked = it }
			)
			Text(
				text = buildAnnotatedString {
					append("I agree and comply to the ")
					withStyle(style = SpanStyle(color = Color(0xFF6D3FC0))) {
						append("community guidelines")
					}
				}
			)
		}
		Spacer(modifier = Modifier.height(35.dp))
		Button(
			onClick = {},
			modifier = Modifier
                .fillMaxWidth()
                .height(50.dp),
			colors = ButtonDefaults.buttonColors(
				containerColor = Color(0xFF6D3FC0)
			)
		) {
			Text("Continue", fontSize = 18.sp)
			Spacer(modifier = Modifier.width(210.dp))
			Icon(
				imageVector = Icons.Default.ArrowForward,
				contentDescription = "Icon",
			)
		}
	}
}
