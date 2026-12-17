package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.NoMeals: ImageVector
    get() {
        if (_NoMeals != null) {
            return _NoMeals!!
        }
        _NoMeals = ImageVector.Builder(
            name = "NoMeals",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(833f, 919f)
                lineTo(760f, 846f)
                lineTo(760f, 880f)
                lineTo(700f, 880f)
                lineTo(700f, 786f)
                lineTo(26f, 112f)
                lineTo(69f, 69f)
                lineTo(876f, 876f)
                lineTo(833f, 919f)
                close()
                moveTo(760f, 674f)
                lineTo(700f, 614f)
                lineTo(700f, 560f)
                lineTo(646f, 560f)
                lineTo(585f, 499f)
                lineTo(585f, 255f)
                quadTo(585f, 176f, 633f, 128f)
                quadTo(681f, 80f, 760f, 80f)
                lineTo(760f, 674f)
                close()
                moveTo(470f, 382f)
                lineTo(410f, 324f)
                lineTo(410f, 80f)
                lineTo(470f, 80f)
                lineTo(470f, 382f)
                close()
                moveTo(345f, 259f)
                lineTo(285f, 199f)
                lineTo(285f, 80f)
                lineTo(345f, 80f)
                lineTo(345f, 259f)
                close()
                moveTo(220f, 134f)
                lineTo(166f, 80f)
                lineTo(220f, 80f)
                lineTo(220f, 134f)
                close()
                moveTo(285f, 880f)
                lineTo(285f, 512f)
                quadTo(233f, 501f, 196.5f, 459.5f)
                quadTo(160f, 418f, 160f, 360f)
                lineTo(160f, 160f)
                lineTo(220f, 220f)
                lineTo(220f, 360f)
                lineTo(285f, 360f)
                lineTo(285f, 285f)
                lineTo(345f, 345f)
                lineTo(345f, 360f)
                lineTo(360f, 360f)
                lineTo(445f, 445f)
                quadTo(428f, 471f, 402f, 488.5f)
                quadTo(376f, 506f, 345f, 512f)
                lineTo(345f, 880f)
                lineTo(285f, 880f)
                close()
            }
        }.build()
        return _NoMeals!!
    }

@Suppress("ObjectPropertyName")
private var _NoMeals: ImageVector? = null
