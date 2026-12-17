package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.Asterisk: ImageVector
    get() {
        if (_Asterisk != null) {
            return _Asterisk!!
        }
        _Asterisk = ImageVector.Builder(
            name = "Asterisk",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(128f, 24f)
                arcTo(104f, 104f, 0f, true, false, 232f, 128f)
                arcTo(104.11f, 104.11f, 0f, false, false, 128f, 24f)
                close()
                moveToRelative(64.12f, 133.14f)
                arcToRelative(8f, 8f, 0f, false, true, -8.24f, 13.72f)
                lineTo(136f, 142.13f)
                verticalLineTo(194f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                verticalLineTo(142.13f)
                lineTo(72.12f, 170.86f)
                arcToRelative(8f, 8f, 0f, false, true, -8.24f, -13.72f)
                lineTo(112.45f, 128f)
                lineTo(63.88f, 98.86f)
                arcToRelative(8f, 8f, 0f, false, true, 8.24f, -13.72f)
                lineTo(120f, 113.87f)
                verticalLineTo(62f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                verticalLineToRelative(51.87f)
                lineToRelative(47.88f, -28.73f)
                arcToRelative(8f, 8f, 0f, true, true, 8.24f, 13.72f)
                lineTo(143.55f, 128f)
                close()
            }
        }.build()
        return _Asterisk!!
    }

@Suppress("ObjectPropertyName")
private var _Asterisk: ImageVector? = null
