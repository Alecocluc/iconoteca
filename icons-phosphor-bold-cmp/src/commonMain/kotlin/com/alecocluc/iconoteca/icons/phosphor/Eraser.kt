package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Eraser: ImageVector
    get() {
        if (_Eraser != null) {
            return _Eraser!!
        }
        _Eraser = ImageVector.Builder(
            name = "Eraser",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(216f, 204f)
                horizontalLineTo(141f)
                lineToRelative(86.84f, -86.84f)
                arcToRelative(28f, 28f, 0f, false, false, 0f, -39.6f)
                lineTo(186.43f, 36.19f)
                arcToRelative(28f, 28f, 0f, false, false, -39.6f, 0f)
                lineTo(28.19f, 154.82f)
                arcToRelative(28f, 28f, 0f, false, false, 0f, 39.6f)
                lineToRelative(30.06f, 30.07f)
                arcTo(12f, 12f, 0f, false, false, 66.74f, 228f)
                horizontalLineTo(216f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -24f)
                close()
                moveTo(163.8f, 53.16f)
                arcToRelative(4f, 4f, 0f, false, true, 5.66f, 0f)
                lineToRelative(41.38f, 41.38f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, 5.65f)
                lineTo(160f, 151f)
                lineToRelative(-47f, -47f)
                close()
                moveTo(71.71f, 204f)
                lineTo(45.16f, 177.45f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, -5.65f)
                lineTo(96f, 121f)
                lineToRelative(47f, 47f)
                lineToRelative(-36f, 36f)
                close()
            }
        }.build()
        return _Eraser!!
    }

@Suppress("ObjectPropertyName")
private var _Eraser: ImageVector? = null
