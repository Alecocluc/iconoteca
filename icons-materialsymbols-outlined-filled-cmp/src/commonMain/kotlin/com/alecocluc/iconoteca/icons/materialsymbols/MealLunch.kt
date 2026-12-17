package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.MealLunch: ImageVector
    get() {
        if (_MealLunch != null) {
            return _MealLunch!!
        }
        _MealLunch = ImageVector.Builder(
            name = "MealLunch",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(81f, 510f)
                lineTo(81f, 409f)
                lineTo(141f, 409f)
                lineTo(141f, 510f)
                lineTo(81f, 510f)
                close()
                moveTo(372f, 414f)
                lineTo(301f, 343f)
                lineTo(343f, 300f)
                lineTo(415f, 372f)
                lineTo(372f, 414f)
                close()
                moveTo(81f, 305f)
                lineTo(81f, 80f)
                lineTo(305f, 80f)
                lineTo(305f, 110f)
                quadTo(305f, 191f, 248.5f, 248f)
                quadTo(192f, 305f, 111f, 305f)
                lineTo(81f, 305f)
                close()
                moveTo(409f, 140f)
                lineTo(409f, 80f)
                lineTo(510f, 80f)
                lineTo(510f, 140f)
                lineTo(409f, 140f)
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
                lineTo(570f, 820f)
                lineTo(624f, 596f)
                lineTo(508f, 596f)
                lineTo(492f, 409f)
                lineTo(878f, 409f)
                lineTo(844f, 820f)
                lineTo(920f, 820f)
                lineTo(920f, 880f)
                lineTo(40f, 880f)
                close()
            }
        }.build()
        return _MealLunch!!
    }

@Suppress("ObjectPropertyName")
private var _MealLunch: ImageVector? = null
