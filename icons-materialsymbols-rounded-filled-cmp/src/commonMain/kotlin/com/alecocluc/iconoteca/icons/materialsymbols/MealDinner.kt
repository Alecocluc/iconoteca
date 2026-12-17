package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.MealDinner: ImageVector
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
                quadTo(80f, 228f, 135.5f, 162.5f)
                quadTo(191f, 97f, 276f, 83f)
                quadTo(286f, 81f, 291.5f, 90f)
                quadTo(297f, 99f, 292f, 108f)
                quadTo(283f, 128f, 278f, 149f)
                quadTo(273f, 170f, 273f, 192f)
                quadTo(273f, 273f, 330f, 330.5f)
                quadTo(387f, 388f, 468f, 388f)
                quadTo(479f, 388f, 490f, 386.5f)
                quadTo(501f, 385f, 512f, 383f)
                quadTo(522f, 381f, 528.5f, 388f)
                quadTo(535f, 395f, 532f, 404f)
                quadTo(506f, 470f, 447f, 510.5f)
                quadTo(388f, 551f, 315f, 551f)
                close()
                moveTo(715f, 450f)
                lineTo(819f, 450f)
                lineTo(819f, 305f)
                lineTo(715f, 305f)
                lineTo(715f, 450f)
                close()
                moveTo(70f, 880f)
                quadTo(57f, 880f, 48.5f, 871.5f)
                quadTo(40f, 863f, 40f, 850f)
                quadTo(40f, 837f, 48.5f, 828.5f)
                quadTo(57f, 820f, 70f, 820f)
                lineTo(129f, 820f)
                quadTo(126f, 814f, 123.5f, 808f)
                quadTo(121f, 802f, 119f, 795f)
                lineTo(93f, 693f)
                quadTo(89f, 679f, 98f, 667.5f)
                quadTo(107f, 656f, 122f, 656f)
                lineTo(510f, 656f)
                quadTo(524f, 656f, 533.5f, 667.5f)
                quadTo(543f, 679f, 539f, 693f)
                lineTo(514f, 795f)
                quadTo(512f, 802f, 509.5f, 808f)
                quadTo(507f, 814f, 504f, 820f)
                lineTo(737f, 820f)
                lineTo(737f, 671f)
                quadTo(702f, 657f, 678.5f, 628.5f)
                quadTo(655f, 600f, 655f, 562f)
                lineTo(655f, 275f)
                quadTo(655f, 262f, 663.5f, 253.5f)
                quadTo(672f, 245f, 685f, 245f)
                lineTo(849f, 245f)
                quadTo(862f, 245f, 870.5f, 253.5f)
                quadTo(879f, 262f, 879f, 275f)
                lineTo(879f, 562f)
                quadTo(879f, 600f, 855.5f, 628.5f)
                quadTo(832f, 657f, 797f, 671f)
                lineTo(797f, 820f)
                lineTo(890f, 820f)
                quadTo(903f, 820f, 911.5f, 828.5f)
                quadTo(920f, 837f, 920f, 850f)
                quadTo(920f, 863f, 911.5f, 871.5f)
                quadTo(903f, 880f, 890f, 880f)
                lineTo(70f, 880f)
                close()
            }
        }.build()
        return _MealDinner!!
    }

@Suppress("ObjectPropertyName")
private var _MealDinner: ImageVector? = null
