package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.TelegramLogo: ImageVector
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
                moveTo(235.57f, 27.7f)
                arcToRelative(7f, 7f, 0f, false, false, -7.13f, -1.22f)
                lineTo(25.78f, 105.79f)
                arcToRelative(12.23f, 12.23f, 0f, false, false, 2.1f, 23.39f)
                lineTo(82f, 139.81f)
                verticalLineTo(200f)
                arcToRelative(14f, 14f, 0f, false, false, 24.08f, 9.71f)
                lineToRelative(26.64f, -27.63f)
                lineToRelative(41.58f, 36.45f)
                arcToRelative(13.9f, 13.9f, 0f, false, false, 9.2f, 3.49f)
                arcToRelative(14.33f, 14.33f, 0f, false, false, 4.36f, -0.69f)
                arcToRelative(13.86f, 13.86f, 0f, false, false, 9.34f, -10.17f)
                lineTo(237.82f, 34.57f)
                arcTo(7f, 7f, 0f, false, false, 235.57f, 27.7f)
                close()
                moveTo(30.05f, 117.37f)
                horizontalLineToRelative(0f)
                arcToRelative(0.46f, 0.46f, 0f, false, true, 0f, -0.32f)
                arcToRelative(0.51f, 0.51f, 0f, false, true, 0.15f, -0.08f)
                lineTo(189.91f, 54.45f)
                lineToRelative(-103.3f, 74f)
                lineTo(30.2f, 117.41f)
                close()
                moveToRelative(67.39f, 84f)
                arcTo(2f, 2f, 0f, false, true, 94f, 200f)
                verticalLineTo(148.11f)
                lineToRelative(29.69f, 26f)
                close()
                moveToRelative(88.07f, 7.08f)
                arcToRelative(1.93f, 1.93f, 0f, false, true, -1.34f, 1.44f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -0.4f)
                lineTo(97.64f, 135.34f)
                lineTo(223f, 45.5f)
                close()
            }
        }.build()
        return _TelegramLogo!!
    }

@Suppress("ObjectPropertyName")
private var _TelegramLogo: ImageVector? = null
