package com.tecsup.weatherexplorer.ui.components

import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.DatePicker
import androidx.compose.material3.DatePickerDialog
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.rememberDatePickerState
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DateRangePicker(

    label: String,

    selectedDate: Long?,

    onDateSelected: (Long?) -> Unit

) {

    var showDialog by remember {

        mutableStateOf(false)

    }

    val formatter = remember {

        SimpleDateFormat("dd/MM/yyyy", Locale.getDefault())

    }

    OutlinedTextField(

        value = selectedDate?.let {

            formatter.format(Date(it))

        } ?: "",

        onValueChange = {},

        modifier = Modifier.fillMaxWidth(),

        readOnly = true,

        label = {

            Text(label)

        },

        trailingIcon = {

            Button(

                onClick = {

                    showDialog = true

                }

            ) {

                Text("...")

            }

        }

    )

    if (showDialog) {

        val state = rememberDatePickerState()

        DatePickerDialog(

            onDismissRequest = {

                showDialog = false

            },

            confirmButton = {

                Button(

                    onClick = {

                        onDateSelected(

                            state.selectedDateMillis

                        )

                        showDialog = false

                    }

                ) {

                    Text("Aceptar")

                }

            },

            dismissButton = {

                Button(

                    onClick = {

                        showDialog = false

                    }

                ) {

                    Text("Cancelar")

                }

            }

        ) {

            DatePicker(

                state = state

            )

        }

    }

}