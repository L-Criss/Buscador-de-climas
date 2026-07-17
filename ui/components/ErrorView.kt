package com.tecsup.weatherexplorer.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ErrorOutline
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp

@Composable
fun ErrorView(
    message:String,
    modifier:Modifier=Modifier,
    title:String="Ha ocurrido un error",
    buttonText:String="Reintentar",
    onRetry:(()->Unit)?=null
){
    Card(
        modifier=modifier.fillMaxWidth(),
        colors=CardDefaults.cardColors(
            containerColor=MaterialTheme.colorScheme.errorContainer
        )
    ){
        Column(
            modifier=Modifier
                .fillMaxWidth()
                .padding(24.dp),
            horizontalAlignment=Alignment.CenterHorizontally,
            verticalArrangement=Arrangement.Center
        ){
            Icon(
                imageVector=Icons.Default.ErrorOutline,
                contentDescription=null,
                tint=MaterialTheme.colorScheme.error
            )
            Text(
                text=title,
                style=MaterialTheme.typography.titleMedium,
                modifier=Modifier.padding(top=12.dp)
            )
            Text(
                text=message,
                style=MaterialTheme.typography.bodyMedium,
                textAlign=TextAlign.Center,
                modifier=Modifier.padding(top=8.dp)
            )
            onRetry?.let{
                Button(
                    modifier=Modifier.padding(top=20.dp),
                    onClick=it
                ){
                    Text(buttonText)
                }
            }
        }
    }
}