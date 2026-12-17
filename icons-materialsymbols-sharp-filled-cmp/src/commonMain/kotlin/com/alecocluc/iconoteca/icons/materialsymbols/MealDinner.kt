package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.MealDinner: ImageVector
    get() {
        if (_MealDinner != null) {
            return _MealDinner!!
        }
        _MealDinner = ImageVector.Builder(
            name = "MealDinner",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(315f, 551f)
                quadTo(217f, 551f, 148.5f, 482.6f)
                quadTo(80f, 414.21f, 80f, 316.5f)
                quadTo(80f, 218.79f, 146f, 150.4f)
                quadTo(212f, 82f, 309f, 80f)
                lineTo(308f, 80f)
                quadTo(291f, 105f, 282f, 133.39f)
                quadTo(273f, 161.78f, 273f, 192f)
                quadTo(273f, 273f, 329.88f, 330.5f)
                quadTo(386.75f, 388f, 468f, 388f)
                quadTo(487.22f, 388f, 505.61f, 384.5f)
                quadTo(524f, 381f, 542f, 374f)
                quadTo(522f, 452f, 459f, 501.5f)
                quadTo(396f, 551f, 315f, 551f)
                close()
                moveTo(715f, 450f)
                lineTo(819f, 450f)
                lineTo(819f, 305f)
                lineTo(715f, 305f)
                lineTo(715f, 450f)
                close()
                moveTo(40f, 880f)
                lineTo(40f, 820f)
                lineTo(125f, 820f)
                lineTo(84f, 656f)
                lineTo(548f, 656f)
                lineTo(508f, 820f)
                lineTo(737f, 820f)
                lineTo(737f, 671f)
                quadTo(702f, 657f, 678.5f, 628.5f)
                quadTo(655f, 600f, 655f, 562.32f)
                lineTo(655f, 245f)
                lineTo(879f, 245f)
                lineTo(879f, 562.32f)
                quadTo(879f, 600f, 855.5f, 628.5f)
                quadTo(832f, 657f, 797f, 671f)
                lineTo(797f, 820f)
                lineTo(920f, 820f)
                lineTo(920f, 880f)
                lineTo(40f, 880f)
                close()
            }
        }.build()
        return _MealDinner!!
    }

@Suppress("ObjectPropertyName")
private var _MealDinner: ImageVector? = null
