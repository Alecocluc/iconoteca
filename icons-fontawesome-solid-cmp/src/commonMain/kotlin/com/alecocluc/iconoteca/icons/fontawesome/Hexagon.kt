package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Hexagon: ImageVector
    get() {
        if (_Hexagon != null) {
            return _Hexagon!!
        }
        _Hexagon = ImageVector.Builder(
            name = "Hexagon",
            defaultWidth = 576.dp,
            defaultHeight = 512.dp,
            viewportWidth = 576f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(33.5f, 220.3f)
                curveToRelative(-12.7f, 22.2f, -12.7f, 49.4f, 0f, 71.5f)
                lineToRelative(96.2f, 168.1f)
                curveToRelative(12.8f, 22.4f, 36.7f, 36.2f, 62.5f, 36.2f)
                lineToRelative(191.6f, 0f)
                curveToRelative(25.8f, 0f, 49.7f, -13.8f, 62.5f, -36.2f)
                lineToRelative(96.2f, -168.1f)
                curveToRelative(12.7f, -22.2f, 12.7f, -49.4f, 0f, -71.5f)
                lineTo(446.3f, 52.2f)
                curveTo(433.5f, 29.8f, 409.6f, 16f, 383.8f, 16f)
                lineTo(192.2f, 16f)
                curveToRelative(-25.8f, 0f, -49.7f, 13.8f, -62.5f, 36.2f)
                lineTo(33.5f, 220.3f)
                close()
            }
        }.build()
        return _Hexagon!!
    }

@Suppress("ObjectPropertyName")
private var _Hexagon: ImageVector? = null
