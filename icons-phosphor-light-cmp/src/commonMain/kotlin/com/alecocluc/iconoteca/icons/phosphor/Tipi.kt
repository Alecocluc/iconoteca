package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Tipi: ImageVector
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
                moveTo(237.05f, 212.77f)
                lineTo(135.12f, 53.5f)
                lineToRelative(21.93f, -34.26f)
                arcTo(6f, 6f, 0f, true, false, 147f, 12.77f)
                lineTo(128f, 42.37f)
                lineToRelative(-19f, -29.6f)
                arcTo(6f, 6f, 0f, true, false, 99f, 19.24f)
                lineTo(120.88f, 53.5f)
                lineTo(19f, 212.77f)
                arcTo(6f, 6f, 0f, false, false, 24f, 222f)
                horizontalLineTo(232f)
                arcToRelative(6f, 6f, 0f, false, false, 5.05f, -9.23f)
                close()
                moveTo(82.64f, 210f)
                lineTo(128f, 139.13f)
                lineTo(173.36f, 210f)
                close()
                moveToRelative(105f, 0f)
                lineToRelative(-54.55f, -85.23f)
                arcToRelative(6f, 6f, 0f, false, false, -10.1f, 0f)
                lineTo(68.4f, 210f)
                horizontalLineTo(35f)
                lineTo(128f, 64.63f)
                lineTo(221f, 210f)
                close()
            }
        }.build()
        return _Tipi!!
    }

@Suppress("ObjectPropertyName")
private var _Tipi: ImageVector? = null
