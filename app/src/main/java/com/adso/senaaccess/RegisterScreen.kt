package com.adso.senaaccess

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.Image
import androidx.compose.material3.*
import androidx.compose.material3.Card
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.runtime.*
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.Alignment
import androidx.compose.ui.res.painterResource
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.BorderStroke
import androidx.compose.ui.tooling.preview.Preview

import com.adso.senaaccess.ui.theme.*
@Composable
fun RegisterScreen() {

    @Composable
    fun CustomTextField(
        label: String,
        value: String,
        onValueChange: (String) -> Unit
    ) {
        OutlinedTextField(
            value = value,
            onValueChange = onValueChange,
            label = { Text(label, color = TextGray) },
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 4.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = GreenSena,
                unfocusedBorderColor = SoftGray,
                focusedLabelColor = GreenSena,
                unfocusedLabelColor = TextGray,
                cursorColor = GreenAccent,
                focusedTextColor = Color.White,
                unfocusedTextColor = Color.White
            )
        )
    }

    var identificacion by remember { mutableStateOf("") }
    var nombres by remember { mutableStateOf("") }
    var apellidos by remember { mutableStateOf("") }
    var correo by remember { mutableStateOf("") }
    var ficha by remember { mutableStateOf("") }
    var programa by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var confirmPassword by remember { mutableStateOf("") }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(DarkBg),
        contentAlignment = Alignment.Center
    ) {

        Card(
            colors = CardDefaults.cardColors(
                containerColor = SurfaceDark
            ),
            modifier = Modifier
                .fillMaxWidth(0.9f)
                .padding(16.dp),
            shape = RoundedCornerShape(20.dp)
        ) {

            Column(
                modifier = Modifier.padding(20.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {

                // 🔰 LOGO
                Image(
                    painter = painterResource(id = R.drawable.logo_sena),
                    contentDescription = "Logo SENA",
                    modifier = Modifier.size(80.dp)
                )

                Spacer(modifier = Modifier.height(10.dp))

                Text(
                    text = "SenaAccess",
                    color = GreenSenaDark,
                    fontSize = 24.sp
                )

                Spacer(modifier = Modifier.height(20.dp))

                CustomTextField("Número de identificación", identificacion) {
                    identificacion = it
                }

                CustomTextField("Nombres", nombres) {
                    nombres = it
                }

                CustomTextField("Apellidos", apellidos) {
                    apellidos = it
                }

                CustomTextField("Correo institucional", correo) {
                    correo = it
                }

                CustomTextField("Número de ficha", ficha) {
                    ficha = it
                }

                CustomTextField("Programa", programa) {
                    programa = it
                }

                CustomTextField("Contraseña", password) {
                    password = it
                }

                CustomTextField("Confirmar contraseña", confirmPassword) {
                    confirmPassword = it
                }

                Spacer(modifier = Modifier.height(20.dp))

                Button(
                    onClick = { },
                    modifier = Modifier.fillMaxWidth(),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = GreenSena,
                        contentColor = TextOnGreen
                    )
                ) {
                    Text("Crear cuenta")
                }

                Spacer(modifier = Modifier.height(10.dp))

                OutlinedButton(
                    onClick = { },
                    modifier = Modifier.fillMaxWidth(),
                    colors = ButtonDefaults.outlinedButtonColors(
                        contentColor = GreenSenaDark
                    ),
                    border = BorderStroke(1.dp, GreenSenaDark)
                ) {
                    Text("Volver al login")
                }
            }
        }
    }
}
@Preview(showBackground = true)
@Composable
fun PreviewRegisterScreen() {
    RegisterScreen()
}