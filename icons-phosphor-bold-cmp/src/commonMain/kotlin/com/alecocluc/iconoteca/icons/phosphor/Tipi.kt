package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Tipi: ImageVector
    get() {
        if (_Tipi != null) {
            return _Tipi!!
        }
        _Tipi = ImageVector.Builder(
            name = "Tipi",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(242.11f, 209.53f)
                lineToRelative(-99.86f, -156f)
                lineToRelative(19.86f, -31f)
                arcTo(12f, 12f, 0f, true, false, 141.89f, 9.53f)
                lineTo(128f, 31.24f)
                lineTo(114.11f, 9.53f)
                arcTo(12f, 12f, 0f, false, false, 93.89f, 22.47f)
                lineToRelative(19.86f, 31f)
                lineToRelative(-99.86f, 156f)
                arcTo(12f, 12f, 0f, false, false, 24f, 228f)
                horizontalLineTo(232f)
                arcToRelative(12f, 12f, 0f, false, false, 10.11f, -18.47f)
                close()
                moveTo(96.17f, 204f)
                lineTo(128f, 154.26f)
                lineTo(159.83f, 204f)
                close()
                moveToRelative(92.16f, 0f)
                lineToRelative(-50.22f, -78.47f)
                arcToRelative(12f, 12f, 0f, false, false, -20.22f, 0f)
                lineTo(67.67f, 204f)
                horizontalLineTo(45.93f)
                lineTo(128f, 75.76f)
                lineTo(210.07f, 204f)
                close()
            }
        }.build()
        return _Tipi!!
    }

@Suppress("ObjectPropertyName")
private var _Tipi: ImageVector? = null
