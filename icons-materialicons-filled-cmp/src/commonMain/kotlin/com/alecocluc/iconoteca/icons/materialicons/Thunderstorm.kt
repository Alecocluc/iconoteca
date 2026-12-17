package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Filled.Thunderstorm: ImageVector
    get() {
        if (_Thunderstorm != null) {
            return _Thunderstorm!!
        }
        _Thunderstorm = ImageVector.Builder(
            name = "Thunderstorm",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17.92f, 7.02f)
                curveTo(17.45f, 4.18f, 14.97f, 2f, 12f, 2f)
                curveTo(9.82f, 2f, 7.83f, 3.18f, 6.78f, 5.06f)
                curveTo(4.09f, 5.41f, 2f, 7.74f, 2f, 10.5f)
                curveTo(2f, 13.53f, 4.47f, 16f, 7.5f, 16f)
                horizontalLineToRelative(10f)
                curveToRelative(2.48f, 0f, 4.5f, -2.02f, 4.5f, -4.5f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, -4.08f, -4.48f)
                close()
                moveTo(14.8f, 17f)
                lineToRelative(-2.9f, 3.32f)
                lineToRelative(2f, 1f)
                lineTo(11.55f, 24f)
                horizontalLineToRelative(2.65f)
                lineToRelative(2.9f, -3.32f)
                lineToRelative(-2f, -1f)
                lineTo(17.45f, 17f)
                close()
                moveToRelative(-6f, 0f)
                lineToRelative(-2.9f, 3.32f)
                lineToRelative(2f, 1f)
                lineTo(5.55f, 24f)
                horizontalLineTo(8.2f)
                lineToRelative(2.9f, -3.32f)
                lineToRelative(-2f, -1f)
                lineTo(11.45f, 17f)
                close()
            }
        }.build()
        return _Thunderstorm!!
    }

@Suppress("ObjectPropertyName")
private var _Thunderstorm: ImageVector? = null
