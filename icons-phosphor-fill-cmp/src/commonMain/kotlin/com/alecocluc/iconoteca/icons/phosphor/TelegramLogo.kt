package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.TelegramLogo: ImageVector
    get() {
        if (_TelegramLogo != null) {
            return _TelegramLogo!!
        }
        _TelegramLogo = ImageVector.Builder(
            name = "TelegramLogo",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(236.88f, 26.19f)
                arcToRelative(9f, 9f, 0f, false, false, -9.16f, -1.57f)
                lineTo(25.06f, 103.93f)
                arcToRelative(14.22f, 14.22f, 0f, false, false, 2.43f, 27.21f)
                lineTo(80f, 141.45f)
                verticalLineTo(200f)
                arcToRelative(15.92f, 15.92f, 0f, false, false, 10f, 14.83f)
                arcToRelative(15.91f, 15.91f, 0f, false, false, 17.51f, -3.73f)
                lineToRelative(25.32f, -26.26f)
                lineTo(173f, 220f)
                arcToRelative(15.88f, 15.88f, 0f, false, false, 10.51f, 4f)
                arcToRelative(16.3f, 16.3f, 0f, false, false, 5f, -0.79f)
                arcToRelative(15.85f, 15.85f, 0f, false, false, 10.67f, -11.63f)
                lineTo(239.77f, 35f)
                arcTo(9f, 9f, 0f, false, false, 236.88f, 26.19f)
                close()
                moveTo(183.53f, 208f)
                lineTo(100.85f, 135.5f)
                lineToRelative(119f, -85.29f)
                close()
            }
        }.build()
        return _TelegramLogo!!
    }

@Suppress("ObjectPropertyName")
private var _TelegramLogo: ImageVector? = null
