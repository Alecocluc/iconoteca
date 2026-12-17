package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Highlighter: ImageVector
    get() {
        if (_Highlighter != null) {
            return _Highlighter!!
        }
        _Highlighter = ImageVector.Builder(
            name = "Highlighter",
            defaultWidth = 576.dp,
            defaultHeight = 512.dp,
            viewportWidth = 576f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(315f, 315f)
                lineTo(473.4f, 99.9f)
                lineTo(444.1f, 70.6f)
                lineTo(229f, 229f)
                lineTo(315f, 315f)
                close()
                moveToRelative(-187f, 5f)
                lineToRelative(0f, 0f)
                lineToRelative(0f, -71.7f)
                curveToRelative(0f, -15.3f, 7.2f, -29.6f, 19.5f, -38.6f)
                lineTo(420.6f, 8.4f)
                curveTo(428f, 2.9f, 437f, 0f, 446.2f, 0f)
                curveTo(457.6f, 0f, 468.5f, 4.5f, 476.6f, 12.6f)
                lineToRelative(54.8f, 54.8f)
                curveToRelative(8.1f, 8.1f, 12.6f, 19f, 12.6f, 30.5f)
                curveToRelative(0f, 9.2f, -2.9f, 18.2f, -8.4f, 25.6f)
                lineTo(334.4f, 396.5f)
                curveToRelative(-9f, 12.3f, -23.4f, 19.5f, -38.6f, 19.5f)
                lineToRelative(-71.7f, 0f)
                lineToRelative(-25.4f, 25.4f)
                curveToRelative(-12.5f, 12.5f, -32.8f, 12.5f, -45.3f, 0f)
                lineToRelative(-50.7f, -50.7f)
                curveToRelative(-12.5f, -12.5f, -12.5f, -32.8f, 0f, -45.3f)
                lineTo(128f, 320f)
                close()
                moveTo(7f, 466.3f)
                lineToRelative(51.7f, -51.7f)
                lineToRelative(70.6f, 70.6f)
                lineToRelative(-19.7f, 19.7f)
                curveToRelative(-4.5f, 4.5f, -10.6f, 7f, -17f, 7f)
                lineTo(24f, 512f)
                curveToRelative(-13.3f, 0f, -24f, -10.7f, -24f, -24f)
                lineToRelative(0f, -4.7f)
                curveToRelative(0f, -6.4f, 2.5f, -12.5f, 7f, -17f)
                close()
            }
        }.build()
        return _Highlighter!!
    }

@Suppress("ObjectPropertyName")
private var _Highlighter: ImageVector? = null
