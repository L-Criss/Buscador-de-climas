package com.tecsup.weatherexplorer.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.Public
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.TravelExplore
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.unit.dp

@Composable
fun SearchBar(
    country:String,
    city:String,
    onCountryChange:(String)->Unit,
    onCityChange:(String)->Unit,
    onSearch:()->Unit,
    onClear:()->Unit,
    focusRequester:FocusRequester,
    enabled:Boolean=true
){
    Column(modifier=Modifier.fillMaxWidth()){
        OutlinedTextField(
            value=country,
            onValueChange={onCountryChange(it.uppercase())},
            modifier=Modifier.fillMaxWidth(),
            enabled=enabled,
            singleLine=true,
            label={Text("País")},
            placeholder={Text("PE")},
            leadingIcon={
                Icon(
                    imageVector=Icons.Default.Public,
                    contentDescription=null
                )
            }
        )
        Spacer(modifier=Modifier.height(16.dp))
        OutlinedTextField(
            value=city,
            onValueChange=onCityChange,
            modifier=Modifier
                .fillMaxWidth()
                .focusRequester(focusRequester),
            enabled=enabled,
            singleLine=true,
            label={Text("Ciudad")},
            placeholder={Text("Ej. Lima")},
            leadingIcon={
                Icon(
                    imageVector=Icons.Default.TravelExplore,
                    contentDescription=null
                )
            },
            trailingIcon={
                if(city.isNotEmpty()){
                    IconButton(
                        onClick=onClear
                    ){
                        Icon(
                            imageVector=Icons.Default.Clear,
                            contentDescription="Limpiar"
                        )
                    }
                }
            },
            keyboardOptions=KeyboardOptions(
                imeAction=ImeAction.Search
            ),
            keyboardActions=KeyboardActions(
                onSearch={onSearch()}
            )
        )
        Spacer(modifier=Modifier.height(20.dp))
        Row(
            modifier=Modifier.fillMaxWidth(),
            horizontalArrangement=Arrangement.SpaceBetween
        ){
            Button(
                modifier=Modifier.weight(1f),
                onClick=onSearch,
                enabled=enabled
            ){
                Icon(
                    imageVector=Icons.Default.Search,
                    contentDescription=null
                )
                Spacer(modifier=Modifier.width(8.dp))
                Text("Buscar clima")
            }
            Spacer(modifier=Modifier.width(12.dp))
            OutlinedButton(
                modifier=Modifier.weight(1f),
                onClick=onClear,
                enabled=enabled
            ){
                Text("Limpiar")
            }
        }
    }
}