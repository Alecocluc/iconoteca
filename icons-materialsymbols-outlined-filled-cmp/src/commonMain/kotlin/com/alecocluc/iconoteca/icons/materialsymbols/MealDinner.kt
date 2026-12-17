package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.MealDinner: ImageVector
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
                quadTo(217f, 551f, 148.5f, 482.5f)
                quadTo(80f, 414f, 80f, 316f)
                quadTo(80f, 219f, 146f, 150.5f)
                quadTo(212f, 82f, 309f, 80f)
                lineTo(308f, 80f)
                quadTo(291f, 105f, 282f, 133.5f)
                quadTo(273f, 162f, 273f, 192f)
                quadTo(273f, 273f, 330f, 330.5f)
                quadTo(387f, 388f, 468f, 388f)
                quadTo(487f, 388f, 505.5f, 384.5f)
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
                lineTo(129f, 820f)
                quadTo(126f, 814f, 123.5f, 808f)
                quadTo(121f, 802f, 119f, 795f)
                lineTo(84f, 656f)
                lineTo(548f, 656f)
                lineTo(514f, 795f)
                quadTo(512f, 802f, 509.5f, 808f)
                quadTo(507f, 814f, 504f, 820f)
                lineTo(737f, 820f)
                lineTo(737f, 671f)
                quadTo(702f, 657f, 678.5f, 628.5f)
                quadTo(655f, 600f, 655f, 562f)
                lineTo(655f, 245f)
                lineTo(879f, 245f)
                lineTo(879f, 562f)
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
