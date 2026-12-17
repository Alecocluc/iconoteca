package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.Scissors: ImageVector
    get() {
        if (_Scissors != null) {
            return _Scissors!!
        }
        _Scissors = ImageVector.Builder(
            name = "Scissors",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(157.73f, 113.13f)
                arcTo(8f, 8f, 0f, false, true, 159.82f, 102f)
                lineToRelative(67.66f, -46.3f)
                arcToRelative(8f, 8f, 0f, false, true, 9f, 13.21f)
                lineToRelative(-67.67f, 46.3f)
                arcToRelative(8f, 8f, 0f, false, true, -11.12f, -2.09f)
                close()
                moveTo(238.6f, 198.2f)
                arcToRelative(8f, 8f, 0f, false, true, -11.12f, 2.09f)
                lineTo(136f, 137.69f)
                lineTo(93.48f, 166.78f)
                arcToRelative(36f, 36f, 0f, true, true, -9f, -13.2f)
                lineTo(121.83f, 128f)
                lineTo(84.45f, 102.42f)
                arcToRelative(36f, 36f, 0f, true, true, 9f, -13.2f)
                lineToRelative(143f, 97.86f)
                arcTo(8f, 8f, 0f, false, true, 238.6f, 198.2f)
                close()
                moveTo(72f, 180f)
                arcToRelative(12f, 12f, 0f, true, false, -12f, 12f)
                arcTo(12f, 12f, 0f, false, false, 72f, 180f)
                close()
                moveTo(72f, 76f)
                arcTo(12f, 12f, 0f, true, false, 60f, 88f)
                arcTo(12f, 12f, 0f, false, false, 72f, 76f)
                close()
            }
        }.build()
        return _Scissors!!
    }

@Suppress("ObjectPropertyName")
private var _Scissors: ImageVector? = null
