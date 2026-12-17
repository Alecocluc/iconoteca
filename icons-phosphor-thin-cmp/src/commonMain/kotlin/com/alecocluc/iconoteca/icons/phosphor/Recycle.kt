package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Recycle: ImageVector
    get() {
        if (_Recycle != null) {
            return _Recycle!!
        }
        _Recycle = ImageVector.Builder(
            name = "Recycle",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(92f, 208f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(40f)
                arcToRelative(20f, 20f, 0f, false, true, -17.31f, -30f)
                lineToRelative(39.14f, -67.62f)
                lineToRelative(-23.43f, 6.27f)
                arcToRelative(4f, 4f, 0f, true, true, -2.07f, -7.72f)
                lineToRelative(32.77f, -8.77f)
                arcTo(4f, 4f, 0f, false, true, 74f, 107f)
                lineToRelative(8.79f, 32.77f)
                arcToRelative(4f, 4f, 0f, false, true, -2.82f, 4.9f)
                arcToRelative(3.77f, 3.77f, 0f, false, true, -1f, 0.14f)
                arcToRelative(4f, 4f, 0f, false, true, -3.86f, -3f)
                lineToRelative(-6.3f, -23.47f)
                lineTo(29.65f, 186f)
                arcTo(12f, 12f, 0f, false, false, 40f, 204f)
                horizontalLineTo(88f)
                arcTo(4f, 4f, 0f, false, true, 92f, 208f)
                close()
                moveToRelative(141.28f, -26f)
                lineToRelative(-23.14f, -40f)
                arcToRelative(4f, 4f, 0f, false, false, -6.93f, 4f)
                lineToRelative(23.14f, 40f)
                arcTo(12f, 12f, 0f, false, true, 216f, 204f)
                horizontalLineTo(137.66f)
                lineToRelative(17.17f, -17.17f)
                arcToRelative(4f, 4f, 0f, false, false, -5.66f, -5.66f)
                lineToRelative(-24f, 24f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 5.66f)
                lineToRelative(24f, 24f)
                arcToRelative(4f, 4f, 0f, false, false, 5.66f, -5.66f)
                lineTo(137.66f, 212f)
                horizontalLineTo(216f)
                arcToRelative(20f, 20f, 0f, false, false, 17.31f, -30f)
                close()
                moveTo(138.38f, 34f)
                lineToRelative(39.14f, 67.62f)
                lineToRelative(-23.43f, -6.28f)
                arcToRelative(4f, 4f, 0f, false, false, -2.07f, 7.73f)
                lineToRelative(32.78f, 8.78f)
                arcToRelative(3.65f, 3.65f, 0f, false, false, 1f, 0.14f)
                arcToRelative(4f, 4f, 0f, false, false, 3.86f, -3f)
                lineToRelative(8.79f, -32.79f)
                arcToRelative(4f, 4f, 0f, true, false, -7.72f, -2.07f)
                lineToRelative(-6.3f, 23.47f)
                lineTo(145.31f, 30f)
                arcToRelative(20f, 20f, 0f, false, false, -34.62f, 0f)
                lineTo(87.53f, 70f)
                arcToRelative(4f, 4f, 0f, false, false, 6.93f, 4f)
                lineToRelative(23.15f, -40f)
                arcToRelative(12f, 12f, 0f, false, true, 20.77f, 0f)
                close()
            }
        }.build()
        return _Recycle!!
    }

@Suppress("ObjectPropertyName")
private var _Recycle: ImageVector? = null
