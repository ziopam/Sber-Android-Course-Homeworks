package ru.hse.android.homework_2

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.constraintlayout.compose.ConstraintLayout
import androidx.constraintlayout.compose.Dimension
import kotlinx.coroutines.delay
import ru.hse.android.homework_2.ui.theme.HomeWork_2Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            HomeWork_2Theme {
                ProfileScreen()
            }
        }
    }
}

//работа с Box
//работа с LazyColumn
@Composable
fun ProfileScreen() {
    LazyColumn(modifier = Modifier.fillMaxSize().background(MaterialTheme.colorScheme.background).systemBarsPadding()) {
        item {
            Box( modifier = Modifier.padding(top = 5.dp)) {
                //порядок модифаеров имеет значение
                Header(
                    modifier = Modifier
                        .padding(top = 35.dp)
                        .module(MaterialTheme.colorScheme.surface)
                        .padding(top = 16.dp)
                )
                Image(
                    painter = painterResource(R.drawable.profile),
                    contentDescription = "Avatar",
                    modifier = Modifier
                        .size(70.dp)
                        .clip(RoundedCornerShape(24.dp))
                        .align(Alignment.TopCenter)
                        .background(Color.DarkGray)
                )
            }
        }

        item {
            LessonCard(
                titleEng = "Lesson 1",
                titleRus = "Урок 1",
                mark = 2,
            )
        }

        item {
            LessonCard(
                titleEng = "Lesson 2",
                titleRus = "Урок 2",
                mark = 6,
            )
        }

        item {
            LessonCard(
                titleEng = "Lesson 3",
                titleRus = "Урок 3",
                mark = 9,
            )
        }
    }
}

//работа с column
@Composable
private fun Header(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Саша",
            style = MaterialTheme.typography.headlineLarge,
            color = MaterialTheme.colorScheme.onBackground,
        )
        Text(
            text = "Клиент Сбера",
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onBackground,
        )

        Row(
            modifier = Modifier.padding(top = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            HotKey(painterResource(R.drawable.profile))
            HotKey(painterResource(R.drawable.profile))
            HotKey(painterResource(R.drawable.profile))
            HotKey(painterResource(R.drawable.profile))
        }
    }
}

//работа с row
@Composable
private fun HotKey(painter: Painter, modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .clip(RoundedCornerShape(16.dp))
            .background(Color.DarkGray)
    ) {
        Image(
            painter = painter,
            contentDescription = "Avatar",
            modifier = Modifier
                .size(46.dp)
                .align(Alignment.Center)
        )
    }
}

//Box + state
@Composable
private fun LessonCard(
    modifier: Modifier = Modifier,
    titleEng: String,
    titleRus: String,
    mark: Int,
    teacher: String = "Ivanov Ivan",
) {
// Пример того, как круг меняет цвет в зависимости от оценки
//    var mark by remember { mutableStateOf(2) }
//
//    LaunchedEffect(Unit) {
//        delay(1000)
//        mark = 6
//        delay(1000)
//        mark = 9
//    }

    Column(
        modifier = modifier
            .fillMaxWidth()
            .module(MaterialTheme.colorScheme.surface),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        ConstraintLayout(
            modifier = Modifier
                .fillMaxWidth()
        ) {
           val (imageRef, titleEngRef, titleRusRef, markRef, teacherRef) = createRefs()

            Image(
                painter = painterResource(R.drawable.profile),
                contentDescription = "Avatar",
                modifier = Modifier.fillMaxWidth()
                    .background(MaterialTheme.colorScheme.onSurface)
                    .constrainAs(imageRef) {
                    centerHorizontallyTo(parent)
                    height = Dimension.percent(0.6f)
                }
            )

            Text(
                text = titleEng,
                color = MaterialTheme.colorScheme.onBackground,
                fontSize = 25.sp,
                modifier = Modifier
                    .constrainAs(titleRusRef) {
                        top.linkTo(imageRef.bottom)
                        start.linkTo(parent.start)
                    }
                    .padding(top = 5.dp, start = 5.dp)
            )

            Text(
                text = titleRus,
                color = MaterialTheme.colorScheme.onBackground,
                fontSize = 20.sp,
                modifier = Modifier
                    .constrainAs(titleEngRef) {
                        top.linkTo(titleRusRef.bottom)
                        start.linkTo(parent.start)
                    }
                    .padding(start = 5.dp)
            )

            MarkCircle(
                mark = mark,
                modifier = Modifier
                    .constrainAs(markRef) {
                        top.linkTo(imageRef.bottom, margin = 10.dp)
                        end.linkTo(parent.end)
                    }
                    .padding(end = 5.dp)
            )

            Text(
                text="Teacher: $teacher",
                color = MaterialTheme.colorScheme.onBackground,
                modifier = Modifier
                    .constrainAs(teacherRef) {
                        top.linkTo(markRef.bottom, margin = 5.dp)
                        end.linkTo(parent.end)
                    }
                    .padding(end = 5.dp),
            )
        }
    }
}

@Composable
fun MarkCircle(
    mark : Int,
    modifier: Modifier = Modifier,
    baseFontSize: androidx.compose.ui.unit.TextUnit = 16.sp
){
    val safeMark = mark.coerceIn(0, 10)

    val color by animateColorAsState(
        when {
            mark <= 3 -> Color.Red
            mark in 4..7 -> Color.Yellow
            else -> Color.Green
        },
        animationSpec = tween(durationMillis = 500)
    )

    val density = LocalDensity.current
    val dpFontSize = with(density) { baseFontSize.toDp()  }
    val minCircleSize = maxOf(48.dp, dpFontSize * 2.5f)

    Box(
        modifier = modifier
            .padding(4.dp)
            .size(minCircleSize),
        contentAlignment = Alignment.Center
    ) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            drawCircle(
                color = color,
                radius = size.minDimension / 2,
                style = androidx.compose.ui.graphics.drawscope.Stroke(width = 3.dp.toPx())
            )
        }

        Text(
            text = "$safeMark/10",
            fontSize = baseFontSize,
            color = color,
            maxLines = 1,
            overflow = TextOverflow.Clip
        )
    }

}

//кастомный модифаер
private fun Modifier.module(
    color: Color = Color.Gray,
    onClick: (() -> Unit)? = null
): Modifier {
    val clickableModifier = if (onClick != null) {
        Modifier.clickable(
            role = Role.Button,
            onClick = onClick
        )
    } else {
        Modifier
    }
    val shape = RoundedCornerShape(16.dp)
    return this.then(
        Modifier
            .fillMaxWidth()
            .padding(PaddingValues(8.dp))
            .background(
                color = color,
                shape = shape
            )
            .clip(shape)
            .then(clickableModifier)
            .padding(PaddingValues(8.dp))
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    HomeWork_2Theme {
        ProfileScreen()
    }
}