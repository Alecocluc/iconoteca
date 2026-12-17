package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.TransitionSlide: ImageVector
    get() {
        if (_TransitionSlide != null) {
            return _TransitionSlide!!
        }
        _TransitionSlide = ImageVector.Builder(
            name = "TransitionSlide",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(40f, 800f)
                lineTo(40f, 160f)
                lineTo(280f, 160f)
                lineTo(280f, 800f)
                lineTo(40f, 800f)
                close()
                moveTo(100f, 741f)
                lineTo(220f, 741f)
                lineTo(220f, 220f)
                lineTo(100f, 220f)
                lineTo(100f, 741f)
                close()
                moveTo(360f, 800f)
                lineTo(360f, 160f)
                lineTo(920f, 160f)
                lineTo(920f, 800f)
                lineTo(360f, 800f)
                close()
                moveTo(420f, 741f)
                lineTo(860f, 741f)
                lineTo(860f, 220f)
                lineTo(420f, 220f)
                lineTo(420f, 741f)
                close()
                moveTo(220f, 741f)
                lineTo(220f, 220f)
                lineTo(220f, 741f)
                close()
                moveTo(420f, 741f)
                lineTo(420f, 220f)
                lineTo(420f, 741f)
                close()
            }
        }.build()
        return _TransitionSlide!!
    }

@Suppress("ObjectPropertyName")
private var _TransitionSlide: ImageVector? = null
