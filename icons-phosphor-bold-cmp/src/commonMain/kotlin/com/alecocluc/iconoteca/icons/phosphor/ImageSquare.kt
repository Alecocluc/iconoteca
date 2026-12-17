package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.ImageSquare: ImageVector
    get() {
        if (_ImageSquare != null) {
            return _ImageSquare!!
        }
        _ImageSquare = ImageVector.Builder(
            name = "ImageSquare",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(208f, 28f)
                horizontalLineTo(48f)
                arcTo(20f, 20f, 0f, false, false, 28f, 48f)
                verticalLineTo(208f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, 20f)
                horizontalLineTo(208f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, -20f)
                verticalLineTo(48f)
                arcTo(20f, 20f, 0f, false, false, 208f, 28f)
                close()
                moveToRelative(-4f, 24f)
                verticalLineToRelative(63.72f)
                lineTo(186.14f, 97.86f)
                arcToRelative(20f, 20f, 0f, false, false, -28.28f, 0f)
                lineTo(52f, 203.72f)
                verticalLineTo(52f)
                close()
                moveTo(85.66f, 204f)
                lineTo(172f, 117.66f)
                lineToRelative(32f, 32f)
                verticalLineTo(204f)
                close()
                moveTo(76f, 96f)
                arcToRelative(20f, 20f, 0f, true, true, 20f, 20f)
                arcTo(20f, 20f, 0f, false, true, 76f, 96f)
                close()
            }
        }.build()
        return _ImageSquare!!
    }

@Suppress("ObjectPropertyName")
private var _ImageSquare: ImageVector? = null
