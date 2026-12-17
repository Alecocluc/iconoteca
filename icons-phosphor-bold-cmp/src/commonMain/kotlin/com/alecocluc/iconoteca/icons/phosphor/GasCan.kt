package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.GasCan: ImageVector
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
                moveTo(200f, 20f)
                horizontalLineTo(131.31f)
                arcToRelative(19.86f, 19.86f, 0f, false, false, -14.14f, 5.86f)
                lineTo(105.66f, 37.37f)
                lineTo(90.14f, 21.86f)
                arcToRelative(20f, 20f, 0f, false, false, -28.28f, 0f)
                lineToRelative(-24f, 24f)
                arcToRelative(20f, 20f, 0f, false, false, 0f, 28.28f)
                lineTo(53.37f, 89.66f)
                lineTo(41.86f, 101.17f)
                arcTo(19.86f, 19.86f, 0f, false, false, 36f, 115.31f)
                verticalLineTo(216f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, 20f)
                horizontalLineTo(200f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, -20f)
                verticalLineTo(40f)
                arcTo(20f, 20f, 0f, false, false, 200f, 20f)
                close()
                moveTo(57.66f, 60f)
                lineTo(76f, 41.66f)
                lineTo(88.69f, 54.34f)
                lineTo(70.34f, 72.69f)
                close()
                moveTo(196f, 212f)
                horizontalLineTo(60f)
                verticalLineTo(117f)
                lineTo(78.83f, 98.14f)
                horizontalLineToRelative(0f)
                lineTo(133f, 44f)
                horizontalLineToRelative(63f)
                close()
                moveTo(136f, 68f)
                arcToRelative(12f, 12f, 0f, false, true, 12f, -12f)
                horizontalLineToRelative(20f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, 24f)
                horizontalLineTo(148f)
                arcTo(12f, 12f, 0f, false, true, 136f, 68f)
                close()
                moveToRelative(39.5f, 65.37f)
                lineTo(147.21f, 156f)
                lineToRelative(28.29f, 22.63f)
                arcToRelative(12f, 12f, 0f, false, true, -15f, 18.74f)
                lineToRelative(-32.5f, -26f)
                lineToRelative(-32.5f, 26f)
                arcToRelative(12f, 12f, 0f, false, true, -15f, -18.74f)
                lineTo(108.79f, 156f)
                lineTo(80.5f, 133.37f)
                arcToRelative(12f, 12f, 0f, false, true, 15f, -18.74f)
                lineToRelative(32.5f, 26f)
                lineToRelative(32.5f, -26f)
                arcToRelative(12f, 12f, 0f, false, true, 15f, 18.74f)
                close()
            }
        }.build()
        return _GasCan!!
    }

@Suppress("ObjectPropertyName")
private var _GasCan: ImageVector? = null
