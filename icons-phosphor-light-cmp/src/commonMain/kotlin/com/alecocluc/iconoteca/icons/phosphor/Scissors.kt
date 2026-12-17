package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Scissors: ImageVector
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
                moveTo(159.38f, 112f)
                arcToRelative(6f, 6f, 0f, false, true, 1.57f, -8.34f)
                lineToRelative(67.66f, -46.31f)
                arcToRelative(6f, 6f, 0f, false, true, 6.78f, 9.91f)
                lineToRelative(-67.67f, 46.3f)
                arcToRelative(6f, 6f, 0f, false, true, -8.34f, -1.56f)
                close()
                moveTo(237f, 197.09f)
                arcToRelative(6f, 6f, 0f, false, true, -8.34f, 1.56f)
                lineTo(136f, 135.27f)
                lineTo(91f, 166.06f)
                arcTo(34f, 34f, 0f, true, true, 84f, 156f)
                arcToRelative(1.8f, 1.8f, 0f, false, false, 0.19f, 0.2f)
                lineTo(125.37f, 128f)
                lineTo(84.23f, 99.84f)
                lineTo(84f, 100f)
                arcToRelative(34f, 34f, 0f, true, true, 7f, -10.1f)
                lineToRelative(144.38f, 98.8f)
                arcTo(6f, 6f, 0f, false, true, 237f, 197.09f)
                close()
                moveTo(75.56f, 91.55f)
                arcToRelative(22f, 22f, 0f, true, false, -31.12f, 0f)
                arcToRelative(21.88f, 21.88f, 0f, false, false, 31.12f, 0f)
                close()
                moveTo(82f, 180f)
                arcToRelative(22f, 22f, 0f, true, false, -6.44f, 15.56f)
                horizontalLineToRelative(0f)
                arcTo(21.88f, 21.88f, 0f, false, false, 82f, 180f)
                close()
            }
        }.build()
        return _Scissors!!
    }

@Suppress("ObjectPropertyName")
private var _Scissors: ImageVector? = null
