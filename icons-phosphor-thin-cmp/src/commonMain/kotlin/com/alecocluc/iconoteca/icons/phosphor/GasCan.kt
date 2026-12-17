package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.GasCan: ImageVector
    get() {
        if (_GasCan != null) {
            return _GasCan!!
        }
        _GasCan = ImageVector.Builder(
            name = "GasCan",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(200f, 28f)
                horizontalLineTo(123.31f)
                arcToRelative(12f, 12f, 0f, false, false, -8.48f, 3.51f)
                lineTo(101.66f, 44.69f)
                lineTo(88.49f, 31.51f)
                arcToRelative(12f, 12f, 0f, false, false, -17f, 0f)
                lineToRelative(-24f, 24f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 17f)
                lineTo(60.69f, 85.66f)
                lineTo(47.52f, 98.83f)
                arcTo(11.9f, 11.9f, 0f, false, false, 44f, 107.31f)
                verticalLineTo(216f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, 12f)
                horizontalLineTo(200f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                verticalLineTo(40f)
                arcTo(12f, 12f, 0f, false, false, 200f, 28f)
                close()
                moveTo(53.17f, 66.83f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, -5.66f)
                lineToRelative(24f, -24f)
                arcToRelative(4f, 4f, 0f, false, true, 5.66f, 0f)
                lineTo(96f, 50.34f)
                lineTo(66.34f, 80f)
                close()
                moveTo(204f, 216f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(56f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, -4f)
                verticalLineTo(107.31f)
                arcToRelative(4f, 4f, 0f, false, true, 1.17f, -2.82f)
                lineToRelative(16f, -16f)
                horizontalLineToRelative(0f)
                lineToRelative(35.31f, -35.31f)
                horizontalLineToRelative(0f)
                lineToRelative(16f, -16f)
                arcTo(4f, 4f, 0f, false, true, 123.31f, 36f)
                horizontalLineTo(200f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, 4f)
                close()
                moveTo(180f, 64f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(136f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, -8f)
                horizontalLineToRelative(40f)
                arcTo(4f, 4f, 0f, false, true, 180f, 64f)
                close()
                moveToRelative(-1.6f, 59.2f)
                lineTo(134.67f, 156f)
                lineToRelative(43.73f, 32.8f)
                arcToRelative(4f, 4f, 0f, false, true, -4.8f, 6.4f)
                lineTo(128f, 161f)
                lineTo(82.4f, 195.2f)
                arcToRelative(4f, 4f, 0f, false, true, -4.8f, -6.4f)
                lineTo(121.33f, 156f)
                lineTo(77.6f, 123.2f)
                arcToRelative(4f, 4f, 0f, false, true, 4.8f, -6.4f)
                lineTo(128f, 151f)
                lineToRelative(45.6f, -34.2f)
                arcToRelative(4f, 4f, 0f, true, true, 4.8f, 6.4f)
                close()
            }
        }.build()
        return _GasCan!!
    }

@Suppress("ObjectPropertyName")
private var _GasCan: ImageVector? = null
