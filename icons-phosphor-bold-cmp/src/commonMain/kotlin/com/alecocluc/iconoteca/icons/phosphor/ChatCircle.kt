package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.ChatCircle: ImageVector
    get() {
        if (_ChatCircle != null) {
            return _ChatCircle!!
        }
        _ChatCircle = ImageVector.Builder(
            name = "ChatCircle",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(128f, 20f)
                arcTo(108f, 108f, 0f, false, false, 31.85f, 177.23f)
                lineTo(21f, 209.66f)
                arcTo(20f, 20f, 0f, false, false, 46.34f, 235f)
                lineToRelative(32.43f, -10.81f)
                arcTo(108f, 108f, 0f, true, false, 128f, 20f)
                close()
                moveToRelative(0f, 192f)
                arcToRelative(84f, 84f, 0f, false, true, -42.06f, -11.27f)
                arcToRelative(12f, 12f, 0f, false, false, -6f, -1.62f)
                arcToRelative(12.1f, 12.1f, 0f, false, false, -3.8f, 0.62f)
                lineToRelative(-29.79f, 9.93f)
                lineToRelative(9.93f, -29.79f)
                arcToRelative(12f, 12f, 0f, false, false, -1f, -9.81f)
                arcTo(84f, 84f, 0f, true, true, 128f, 212f)
                close()
            }
        }.build()
        return _ChatCircle!!
    }

@Suppress("ObjectPropertyName")
private var _ChatCircle: ImageVector? = null
