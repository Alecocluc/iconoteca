package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.ChatCircle: ImageVector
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
                moveTo(128f, 28f)
                arcTo(100f, 100f, 0f, false, false, 40.53f, 176.5f)
                lineToRelative(-11.9f, 35.69f)
                arcToRelative(12f, 12f, 0f, false, false, 15.18f, 15.18f)
                lineToRelative(35.69f, -11.9f)
                arcTo(100f, 100f, 0f, true, false, 128f, 28f)
                close()
                moveToRelative(0f, 192f)
                arcToRelative(92f, 92f, 0f, false, true, -46.07f, -12.35f)
                arcToRelative(4.05f, 4.05f, 0f, false, false, -2f, -0.54f)
                arcToRelative(3.93f, 3.93f, 0f, false, false, -1.27f, 0.21f)
                lineTo(41.28f, 219.78f)
                arcToRelative(4f, 4f, 0f, false, true, -5.06f, -5.06f)
                lineToRelative(12.46f, -37.38f)
                arcToRelative(4f, 4f, 0f, false, false, -0.33f, -3.27f)
                arcTo(92f, 92f, 0f, true, true, 128f, 220f)
                close()
            }
        }.build()
        return _ChatCircle!!
    }

@Suppress("ObjectPropertyName")
private var _ChatCircle: ImageVector? = null
