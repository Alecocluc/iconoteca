package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.ChatCircleDots: ImageVector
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
                moveTo(128f, 24f)
                arcTo(104f, 104f, 0f, false, false, 36.18f, 176.88f)
                lineTo(24.83f, 210.93f)
                arcToRelative(16f, 16f, 0f, false, false, 20.24f, 20.24f)
                lineToRelative(34.05f, -11.35f)
                arcTo(104f, 104f, 0f, true, false, 128f, 24f)
                close()
                moveTo(84f, 140f)
                arcToRelative(12f, 12f, 0f, true, true, 12f, -12f)
                arcTo(12f, 12f, 0f, false, true, 84f, 140f)
                close()
                moveToRelative(44f, 0f)
                arcToRelative(12f, 12f, 0f, true, true, 12f, -12f)
                arcTo(12f, 12f, 0f, false, true, 128f, 140f)
                close()
                moveToRelative(44f, 0f)
                arcToRelative(12f, 12f, 0f, true, true, 12f, -12f)
                arcTo(12f, 12f, 0f, false, true, 172f, 140f)
                close()
            }
        }.build()
        return _ChatCircleDots!!
    }

@Suppress("ObjectPropertyName")
private var _ChatCircleDots: ImageVector? = null
