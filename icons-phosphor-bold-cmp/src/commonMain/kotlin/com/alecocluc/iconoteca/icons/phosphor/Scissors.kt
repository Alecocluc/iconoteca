package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Scissors: ImageVector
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
                moveTo(238.78f, 183.79f)
                lineTo(98.28f, 87.65f)
                arcTo(40.18f, 40.18f, 0f, false, false, 100f, 76f)
                arcToRelative(40f, 40f, 0f, true, false, -15.29f, 31.45f)
                lineToRelative(30f, 20.56f)
                lineToRelative(-30f, 20.56f)
                arcToRelative(40f, 40f, 0f, true, false, 3.57f, 59.74f)
                horizontalLineToRelative(0f)
                arcTo(39.73f, 39.73f, 0f, false, false, 100f, 180f)
                arcToRelative(40.18f, 40.18f, 0f, false, false, -1.72f, -11.66f)
                lineTo(136f, 142.54f)
                lineToRelative(89.22f, 61.06f)
                arcToRelative(12f, 12f, 0f, false, false, 13.56f, -19.81f)
                close()
                moveTo(71.31f, 191.33f)
                horizontalLineToRelative(0f)
                arcTo(16f, 16f, 0f, true, true, 76f, 180f)
                arcTo(16f, 16f, 0f, false, true, 71.31f, 191.33f)
                close()
                moveTo(48.69f, 87.3f)
                arcToRelative(16f, 16f, 0f, true, true, 22.62f, 0f)
                horizontalLineToRelative(0f)
                arcTo(16f, 16f, 0f, false, true, 48.69f, 87.3f)
                close()
                moveToRelative(112.82f, 23.24f)
                arcToRelative(12f, 12f, 0f, false, true, 3.13f, -16.68f)
                lineTo(225.22f, 52.4f)
                arcToRelative(12f, 12f, 0f, false, true, 13.56f, 19.81f)
                lineToRelative(-60.59f, 41.46f)
                arcToRelative(12f, 12f, 0f, false, true, -16.68f, -3.13f)
                close()
            }
        }.build()
        return _Scissors!!
    }

@Suppress("ObjectPropertyName")
private var _Scissors: ImageVector? = null
