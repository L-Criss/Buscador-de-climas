package com.tecsup.weatherexplorer.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp

@Composable
fun LoadingView(
    modifier:Modifier=Modifier,
    message:String="Buscando información...",
    showLinearIndicator:Boolean=false
){
    Column(
        modifier=modifier
            .fillMaxWidth()
            .padding(24.dp),
        horizontalAlignment=Alignment.CenterHorizontally,
        verticalArrangement=Arrangement.Center
    ){
        if(showLinearIndicator){
            LinearProgressIndicator(modifier=Modifier.fillMaxWidth())
        }else{
            CircularProgressIndicator()
        }
        Text(
            text=message,
            modifier=Modifier.padding(top=16.dp),
            style=MaterialTheme.typography.bodyLarge,
            textAlign=TextAlign.Center
        )
    }
}