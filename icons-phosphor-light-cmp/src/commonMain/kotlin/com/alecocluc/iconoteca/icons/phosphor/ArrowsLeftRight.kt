package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.ArrowsLeftRight: ImageVector
    get() {
        if (_ArrowsLeftRight != null) {
            return _ArrowsLeftRight!!
        }
        _ArrowsLeftRight = ImageVector.Builder(
            name = "ArrowsLeftRight",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(212.24f, 171.76f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, 8.48f)
                lineToRelative(-32f, 32f)
                arcToRelative(6f, 6f, 0f, false, true, -8.48f, -8.48f)
                lineTo(193.51f, 182f)
                horizontalLineTo(48f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, -12f)
                horizontalLineTo(193.51f)
                lineToRelative(-21.75f, -21.76f)
                arcToRelative(6f, 6f, 0f, false, true, 8.48f, -8.48f)
                close()
                moveTo(75.76f, 116.24f)
                arcToRelative(6f, 6f, 0f, false, false, 8.48f, -8.48f)
                lineTo(62.49f, 86f)
                horizontalLineTo(208f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -12f)
                horizontalLineTo(62.49f)
                lineTo(84.24f, 52.24f)
                arcToRelative(6f, 6f, 0f, false, false, -8.48f, -8.48f)
                lineToRelative(-32f, 32f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 8.48f)
                close()
            }
        }.build()
        return _ArrowsLeftRight!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowsLeftRight: ImageVector? = null
