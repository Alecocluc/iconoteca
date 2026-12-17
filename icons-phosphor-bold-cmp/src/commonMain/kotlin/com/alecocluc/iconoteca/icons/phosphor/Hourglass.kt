package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Hourglass: ImageVector
    get() {
        if (_Hourglass != null) {
            return _Hourglass!!
        }
        _Hourglass = ImageVector.Builder(
            name = "Hourglass",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(204f, 75.64f)
                verticalLineTo(40f)
                arcToRelative(20f, 20f, 0f, false, false, -20f, -20f)
                horizontalLineTo(72f)
                arcTo(20f, 20f, 0f, false, false, 52f, 40f)
                verticalLineTo(76f)
                arcToRelative(20.1f, 20.1f, 0f, false, false, 8f, 16f)
                lineToRelative(48f, 36f)
                lineTo(60f, 164f)
                arcToRelative(20.1f, 20.1f, 0f, false, false, -8f, 16f)
                verticalLineToRelative(36f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, 20f)
                horizontalLineTo(184f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, -20f)
                verticalLineTo(180.36f)
                arcToRelative(20.13f, 20.13f, 0f, false, false, -7.94f, -16f)
                lineTo(147.9f, 128f)
                lineToRelative(48.16f, -36.4f)
                arcTo(20.13f, 20.13f, 0f, false, false, 204f, 75.64f)
                close()
                moveTo(180f, 212f)
                horizontalLineTo(76f)
                verticalLineTo(182f)
                lineToRelative(52f, -39f)
                lineToRelative(52f, 39.33f)
                close()
                moveToRelative(0f, -138.35f)
                lineTo(128f, 113f)
                lineTo(76f, 74f)
                verticalLineTo(44f)
                horizontalLineTo(180f)
                close()
            }
        }.build()
        return _Hourglass!!
    }

@Suppress("ObjectPropertyName")
private var _Hourglass: ImageVector? = null
