package com.example.myfirstcomposerapplication.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp

@Composable
fun MyTextFieldParent(modifier: Modifier) {
    var user by remember { mutableStateOf("") }
    var text by remember { mutableStateOf("") }

    Column(modifier = modifier.padding(20.dp)) {
        MyTextField(user) { user = it }
        MySecondTextField(text) { text = it }
        MyAdvanceTextField(text) { text = it }
        MyPasswordTextField (text) { text = it }
        Spacer(Modifier.height(20.dp))
        MyOutlinedTextField (text) { text = it }
    }
}

@Composable
fun MyTextField(text: String, onChange: (String) -> Unit) {
    TextField(text, onValueChange = { onChange(it) }, readOnly = true)
}

@Composable
fun MySecondTextField(text: String, onChange: (String) -> Unit) {
    TextField(text, onValueChange = { onChange(it) }, placeholder = {
        Text("Pepe")
    }, label = { Text("Aris") })
}

@Composable
fun MyAdvanceTextField(text: String, onChange: (String) -> Unit) {
    TextField(text, onValueChange = {
        if (it.contains("a")) {
            onChange(it.replace("a", ""))
            return@TextField;
        }

        onChange(it);
    })
}

@Composable
fun MyPasswordTextField(text: String, onChange: (String) -> Unit) {
    var passwordHidden by remember { mutableStateOf(false) }
    TextField(
        value = text,
        onValueChange = { onChange(it) },
        singleLine = true,
        label = { Text("Introduce tu contraseña") },
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
        visualTransformation = if (passwordHidden) PasswordVisualTransformation() else VisualTransformation.None,
        trailingIcon = {
            Text(text = if(passwordHidden) "Mostrar" else "Ocultar", modifier = Modifier.clickable { passwordHidden = !passwordHidden })
        }
    )
}

@Composable
fun MyOutlinedTextField(text: String, onChange: (String) -> Unit) {
    OutlinedTextField(value = text, onValueChange = { onChange(it) })
//    BasicTextField(value = text, onValueChange = { onChange(it) })
}