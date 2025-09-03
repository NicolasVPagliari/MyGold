package com.github.nicolasvpagliari.myapplication

import android.os.Bundle
import android.widget.EditText
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.github.nicolasvpagliari.myapplication.ui.theme.MeuOuroTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MeuOuroTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    MeuOuroScreen(Modifier.padding(innerPadding))
                }
            }
        }
    }
}

@Composable
fun MeuOuroScreen(modifier: Modifier = Modifier) {
    val context = LocalContext.current
    var quantity by remember { mutableStateOf("") }
    var price by remember { mutableStateOf("") }
    var result by remember { mutableStateOf("") }


    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp)
            .verticalScroll(rememberScrollState()),
        horizontalAlignment = Alignment.CenterHorizontally

    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Image(
                painter = painterResource(R.drawable.gold),
                "Icone do app",
                modifier = Modifier.size(64.dp)
            )

            Spacer(modifier = Modifier.width(8.dp))

            Text(stringResource(R.string.app_name), fontSize = 22.sp)
        }

        Spacer(modifier = Modifier.height(28.dp))

        OutlinedTextField(
            value = quantity,
            onValueChange = {quantity = it},
            label = { Text(stringResource(R.string.label_quantity)) },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            singleLine = true,
            modifier = Modifier.fillMaxSize()
        )

        Spacer(modifier = Modifier.height(12.dp))

        OutlinedTextField(
            value = price,
            onValueChange = {price = it},
            label = { Text(stringResource(R.string.label_price)) },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
            singleLine = true,
            modifier = Modifier.fillMaxSize()
        )

        Spacer(modifier = Modifier.height(28.dp))

        Button(
            onClick = {
                if (quantity.isBlank() or price.isBlank()) {
                    Toast.makeText(context, context.getString(R.string.empty_fields), Toast.LENGTH_SHORT).show()
                    result = ""
                } else {
                    val qtd = quantity.toInt()
                    val p = price.toDouble()
                    val total = qtd * p
                    result = context.getString(R.string.result, total)
                }
                },
            modifier = Modifier.fillMaxSize()) {
            Text(stringResource(R.string.label_calculate), fontSize = 18.sp)
        }

        Spacer(modifier = Modifier.height(28.dp))

        if (result.isNotEmpty()) {
            Text(result, fontSize = 36.sp)
        }

    }

}

