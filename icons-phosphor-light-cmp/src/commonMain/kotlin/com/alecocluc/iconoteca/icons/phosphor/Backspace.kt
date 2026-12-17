package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Backspace: ImageVector
    get() {
        if (_Backspace != null) {
            return _Backspace!!
        }
        _Backspace = ImageVector.Builder(
            name = "Backspace",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(216f, 42f)
                horizontalLineTo(68.53f)
                arcToRelative(14f, 14f, 0f, false, false, -12f, 6.8f)
                lineTo(10.86f, 124.91f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 6.18f)
                lineTo(56.53f, 207.2f)
                arcToRelative(14f, 14f, 0f, false, false, 12f, 6.8f)
                horizontalLineTo(216f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, -14f)
                verticalLineTo(56f)
                arcTo(14f, 14f, 0f, false, false, 216f, 42f)
                close()
                moveToRelative(2f, 158f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(68.53f)
                arcToRelative(2f, 2f, 0f, false, true, -1.71f, -1f)
                horizontalLineToRelative(0f)
                lineTo(23f, 128f)
                lineTo(66.82f, 55f)
                arcToRelative(2f, 2f, 0f, false, true, 1.71f, -1f)
                horizontalLineTo(216f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                close()
                moveToRelative(-53.76f, -91.76f)
                lineTo(144.48f, 128f)
                lineToRelative(19.76f, 19.76f)
                arcToRelative(6f, 6f, 0f, true, true, -8.48f, 8.48f)
                lineTo(136f, 136.48f)
                lineToRelative(-19.76f, 19.76f)
                arcToRelative(6f, 6f, 0f, false, true, -8.48f, -8.48f)
                lineTo(127.52f, 128f)
                lineToRelative(-19.76f, -19.76f)
                arcToRelative(6f, 6f, 0f, false, true, 8.48f, -8.48f)
                lineTo(136f, 119.52f)
                lineToRelative(19.76f, -19.76f)
                arcToRelative(6f, 6f, 0f, false, true, 8.48f, 8.48f)
                close()
            }
        }.build()
        return _Backspace!!
    }

@Suppress("ObjectPropertyName")
private var _Backspace: ImageVector? = null
