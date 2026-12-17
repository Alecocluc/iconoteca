package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.ChatCircleText: ImageVector
    get() {
        if (_ChatCircleText != null) {
            return _ChatCircleText!!
        }
        _ChatCircleText = ImageVector.Builder(
            name = "ChatCircleText",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(172f, 108f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, 12f)
                horizontalLineTo(96f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, -24f)
                horizontalLineToRelative(64f)
                arcTo(12f, 12f, 0f, false, true, 172f, 108f)
                close()
                moveToRelative(-12f, 28f)
                horizontalLineTo(96f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                horizontalLineToRelative(64f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -24f)
                close()
                moveToRelative(76f, -8f)
                arcTo(108f, 108f, 0f, false, true, 78.77f, 224.15f)
                lineTo(46.34f, 235f)
                arcTo(20f, 20f, 0f, false, true, 21f, 209.66f)
                lineToRelative(10.81f, -32.43f)
                arcTo(108f, 108f, 0f, true, true, 236f, 128f)
                close()
                moveToRelative(-24f, 0f)
                arcTo(84f, 84f, 0f, true, false, 55.27f, 170.06f)
                arcToRelative(12f, 12f, 0f, false, true, 1f, 9.81f)
                lineToRelative(-9.93f, 29.79f)
                lineToRelative(29.79f, -9.93f)
                arcToRelative(12.1f, 12.1f, 0f, false, true, 3.8f, -0.62f)
                arcToRelative(12f, 12f, 0f, false, true, 6f, 1.62f)
                arcTo(84f, 84f, 0f, false, false, 212f, 128f)
                close()
            }
        }.build()
        return _ChatCircleText!!
    }

@Suppress("ObjectPropertyName")
private var _ChatCircleText: ImageVector? = null
