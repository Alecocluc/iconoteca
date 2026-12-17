package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.ChatCircleDots: ImageVector
    get() {
        if (_ChatCircleDots != null) {
            return _ChatCircleDots!!
        }
        _ChatCircleDots = ImageVector.Builder(
            name = "ChatCircleDots",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(136f, 128f)
                arcToRelative(8f, 8f, 0f, true, true, -8f, -8f)
                arcTo(8f, 8f, 0f, false, true, 136f, 128f)
                close()
                moveToRelative(-52f, -8f)
                arcToRelative(8f, 8f, 0f, true, false, 8f, 8f)
                arcTo(8f, 8f, 0f, false, false, 84f, 120f)
                close()
                moveToRelative(88f, 0f)
                arcToRelative(8f, 8f, 0f, true, false, 8f, 8f)
                arcTo(8f, 8f, 0f, false, false, 172f, 120f)
                close()
                moveToRelative(56f, 8f)
                arcTo(100f, 100f, 0f, false, true, 79.5f, 215.47f)
                lineToRelative(-35.69f, 11.9f)
                arcToRelative(12f, 12f, 0f, false, true, -15.18f, -15.18f)
                lineToRelative(11.9f, -35.69f)
                arcTo(100f, 100f, 0f, true, true, 228f, 128f)
                close()
                moveToRelative(-8f, 0f)
                arcTo(92f, 92f, 0f, true, false, 48.35f, 174.07f)
                arcToRelative(4f, 4f, 0f, false, true, 0.33f, 3.27f)
                lineTo(36.22f, 214.72f)
                arcToRelative(4f, 4f, 0f, false, false, 5.06f, 5.06f)
                lineToRelative(37.38f, -12.46f)
                arcToRelative(3.93f, 3.93f, 0f, false, true, 1.27f, -0.21f)
                arcToRelative(4.05f, 4.05f, 0f, false, true, 2f, 0.54f)
                arcTo(92f, 92f, 0f, false, false, 220f, 128f)
                close()
            }
        }.build()
        return _ChatCircleDots!!
    }

@Suppress("ObjectPropertyName")
private var _ChatCircleDots: ImageVector? = null
