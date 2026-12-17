package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Lapce: ImageVector
    get() {
        if (_Lapce != null) {
            return _Lapce!!
        }
        _Lapce = ImageVector.Builder(
            name = "Lapce",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3.802f, 1.267f)
                lineTo(1.608f, 0f)
                verticalLineToRelative(24f)
                lineTo(8f, 20.31f)
                verticalLineToRelative(-2.535f)
                lineTo(3.802f, 20.2f)
                close()
                moveToRelative(4.208f, 13.9f)
                verticalLineTo(6.231f)
                lineTo(18.003f, 12f)
                lineToRelative(-7.798f, 4.503f)
                verticalLineToRelative(2.533f)
                lineTo(22.392f, 12f)
                lineTo(5.806f, 2.424f)
                verticalLineTo(16.44f)
                close()
                moveToRelative(5.598f, -3.231f)
                lineTo(10.205f, 9.97f)
                verticalLineToRelative(3.93f)
                close()
            }
        }.build()
        return _Lapce!!
    }

@Suppress("ObjectPropertyName")
private var _Lapce: ImageVector? = null
