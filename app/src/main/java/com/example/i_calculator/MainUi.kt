package com.example.i_calculator

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Text

import androidx.compose.runtime.Composable
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

val buttonlist = listOf(
   "C","(",")","/",
    "7","8","9","*",
    "4","5","6","-",
    "1","2","3","+",
    "0","AC",".","="

)
@Composable
fun MainUi(modifier: Modifier = Modifier, viewmodel: simpleview) {
    val equation = viewmodel.equation.observeAsState()
    val result = viewmodel.result.observeAsState()


    Box(modifier = modifier) {

        Column(modifier = Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.End
        ) {
            Spacer(modifier = Modifier.height(30.dp))
            Text(
                text = equation.value?:"",
                style = TextStyle(
                    fontSize = 35.sp, fontWeight = FontWeight.Bold,
                    textAlign = TextAlign.End,
                    fontFamily = FontFamily.Default,),
                maxLines = 5,
                overflow = TextOverflow.Ellipsis,
            )
            Spacer(modifier = Modifier.weight(1f))
            Text(
                text = result.value?:"",
                style = TextStyle(
                    fontSize = 60.sp, fontWeight = FontWeight.Bold,
                    fontFamily = FontFamily.Default,),
                maxLines = 2,

            )
            Spacer(modifier = Modifier.height(10.dp))
            LazyVerticalGrid(
                columns = GridCells.Fixed(4)
            ) {
                items(buttonlist){
                    buttonUi(btn = it,
                        onClick = {
                           viewmodel.logic(it)
                        })
                        }
                }
            }
        }
    }


@Composable
fun buttonUi(btn : String,onClick :() -> Unit)
{
    Box(modifier = Modifier.padding(12.dp)) {
        FloatingActionButton(
            onClick =
                onClick,
            modifier = Modifier.size(80.dp),
            containerColor = color(btn),
            contentColor = Color.White,
            shape = CircleShape
        ) {
            Text(text = btn,fontSize = 28.sp)
        }


    }


}
fun color(btn: String):Color{
    if(btn in listOf("+","-","*","/"))
        return Color.Red
    if(btn == "=")
        return Color.Green
    if(btn == "AC")
        return Color.Gray
    if(btn == ".")
        return Color.Blue
    if(btn == "C" || btn == "(" || btn == ")")
        return Color(0xFFD81B60)
    if(btn in listOf("0","1","2","3","4","5","6","7","8","9"))
        return Color(0xFF03DAC5)
    return Color.Black


}