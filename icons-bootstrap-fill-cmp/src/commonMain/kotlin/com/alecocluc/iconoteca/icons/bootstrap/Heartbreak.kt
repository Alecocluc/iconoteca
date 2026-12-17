package com.alecocluc.iconoteca.icons.bootstrap

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Bootstrap.Fill.Heartbreak: ImageVector
    get() {
        if (_Heartbreak != null) {
            return _Heartbreak!!
        }
        _Heartbreak = ImageVector.Builder(
            name = "Heartbreak",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.931f, 0.586f)
                lineTo(7f, 3f)
                lineToRelative(1.5f, 4f)
                lineToRelative(-2f, 3f)
                lineTo(8f, 15f)
                curveTo(22.534f, 5.396f, 13.757f, -2.21f, 8.931f, 0.586f)
                moveTo(7.358f, 0.77f)
                lineTo(5.5f, 3f)
                lineTo(7f, 7f)
                lineToRelative(-1.5f, 3f)
                lineToRelative(1.815f, 4.537f)
                curveTo(-6.533f, 4.96f, 2.685f, -2.467f, 7.358f, 0.77f)
            }
        }.build()
        return _Heartbreak!!
    }

@Suppress("ObjectPropertyName")
private var _Heartbreak: ImageVector? = null
