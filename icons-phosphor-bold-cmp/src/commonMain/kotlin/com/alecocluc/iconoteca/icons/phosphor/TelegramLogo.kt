package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.TelegramLogo: ImageVector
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
                moveTo(239.49f, 23.16f)
                arcToRelative(13f, 13f, 0f, false, false, -13.23f, -2.26f)
                lineTo(23.6f, 100.21f)
                arcToRelative(18.22f, 18.22f, 0f, false, false, 3.12f, 34.86f)
                lineTo(76f, 144.74f)
                verticalLineTo(200f)
                arcToRelative(20f, 20f, 0f, false, false, 34.4f, 13.88f)
                lineToRelative(22.67f, -23.51f)
                lineTo(170.35f, 223f)
                arcToRelative(20f, 20f, 0f, false, false, 32.7f, -10.54f)
                lineTo(243.67f, 35.91f)
                arcTo(13f, 13f, 0f, false, false, 239.49f, 23.16f)
                close()
                moveTo(147.41f, 77.52f)
                lineTo(85.22f, 122.09f)
                lineToRelative(-34.43f, -6.75f)
                close()
                moveTo(100f, 190.06f)
                verticalLineTo(161.35f)
                lineToRelative(15f, 13.15f)
                close()
                moveToRelative(81.16f, 10.52f)
                lineToRelative(-73.88f, -64.77f)
                lineTo(213.59f, 59.63f)
                close()
            }
        }.build()
        return _TelegramLogo!!
    }

@Suppress("ObjectPropertyName")
private var _TelegramLogo: ImageVector? = null
