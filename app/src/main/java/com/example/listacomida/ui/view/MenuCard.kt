package com.example.listacomida.ui.view

import android.R
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.listacomida.model.Platillo
import java.util.jar.Attributes
import javax.xml.namespace.QName
import androidx.compose.ui.graphics.Color

@Composable
fun MenuCard(platillo: Platillo,
             modifier: Modifier= Modifier
){
    Card(modifier) {
        Column {
            Row {
                Image(
                    painter = painterResource(platillo.drawableResourceId),
                    contentDescription = stringResource(platillo.stringResourceId),
                    Modifier.size(100.dp).clip(CircleShape),
                    contentScale = ContentScale.Crop)
                Column {
                Text(
                    text = LocalContext.current.getString(platillo.stringResourceId),
                    modifier.padding(22.dp),
                    style = MaterialTheme.typography.headlineMedium
                )
                Text(
                    text = LocalContext.current.getString(platillo.Precio),
                    modifier.padding(22.dp),
                    style = MaterialTheme.typography.bodyMedium
                )
                Text(
                    text = LocalContext.current.getString(platillo.Oferta),
                    modifier.padding(22.dp),
                    style = MaterialTheme.typography.bodyMedium,
                    color = Color.Blue
                )
                }

            }

        }

    }

}