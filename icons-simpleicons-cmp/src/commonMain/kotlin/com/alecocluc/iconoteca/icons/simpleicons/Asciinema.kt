package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Asciinema: ImageVector
    get() {
        if (_Asciinema != null) {
            return _Asciinema!!
        }
        _Asciinema = ImageVector.Builder(
            name = "Asciinema",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(1.61f, 0f)
                verticalLineTo(24f)
                lineTo(22.39f, 12f)
                lineTo(1.61f, 0f)
                moveTo(5.76f, 7.2f)
                lineTo(10.06f, 9.68f)
                lineTo(5.76f, 12.16f)
                verticalLineTo(7.2f)
                moveTo(12.55f, 11.12f)
                lineTo(14.08f, 12f)
                lineTo(5.76f, 16.8f)
                verticalLineTo(15.04f)
                lineTo(12.55f, 11.12f)
                close()
            }
        }.build()
        return _Asciinema!!
    }

@Suppress("ObjectPropertyName")
private var _Asciinema: ImageVector? = null
