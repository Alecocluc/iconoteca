package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Tipi: ImageVector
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
                moveTo(235.37f, 213.84f)
                lineTo(132.75f, 53.5f)
                lineToRelative(22.62f, -35.34f)
                arcToRelative(4f, 4f, 0f, true, false, -6.74f, -4.32f)
                lineTo(128f, 46.08f)
                lineTo(107.37f, 13.84f)
                arcToRelative(4f, 4f, 0f, false, false, -6.74f, 4.32f)
                lineTo(123.25f, 53.5f)
                lineTo(20.63f, 213.84f)
                arcTo(4f, 4f, 0f, false, false, 24f, 220f)
                horizontalLineTo(232f)
                arcToRelative(4f, 4f, 0f, false, false, 3.37f, -6.16f)
                close()
                moveTo(79f, 212f)
                lineToRelative(49f, -76.58f)
                lineTo(177f, 212f)
                close()
                moveToRelative(107.52f, 0f)
                lineToRelative(-55.14f, -86.16f)
                arcToRelative(4f, 4f, 0f, false, false, -6.74f, 0f)
                lineTo(69.49f, 212f)
                horizontalLineTo(31.31f)
                lineTo(128f, 60.92f)
                lineTo(224.69f, 212f)
                close()
            }
        }.build()
        return _Tipi!!
    }

@Suppress("ObjectPropertyName")
private var _Tipi: ImageVector? = null
