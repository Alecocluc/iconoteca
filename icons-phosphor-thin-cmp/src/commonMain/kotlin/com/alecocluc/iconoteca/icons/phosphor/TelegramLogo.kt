package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.TelegramLogo: ImageVector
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
                moveTo(234.27f, 29.22f)
                arcToRelative(5f, 5f, 0f, false, false, -5.1f, -0.87f)
                lineTo(26.51f, 107.66f)
                arcToRelative(10.22f, 10.22f, 0f, false, false, 1.75f, 19.56f)
                lineTo(84f, 138.16f)
                verticalLineTo(200f)
                arcToRelative(12f, 12f, 0f, false, false, 7.51f, 11.13f)
                arcTo(12.1f, 12.1f, 0f, false, false, 96f, 212f)
                arcToRelative(12f, 12f, 0f, false, false, 8.62f, -3.68f)
                lineToRelative(28f, -29f)
                lineToRelative(43f, 37.71f)
                arcToRelative(12f, 12f, 0f, false, false, 7.89f, 3f)
                arcToRelative(12.47f, 12.47f, 0f, false, false, 3.74f, -0.59f)
                arcToRelative(11.87f, 11.87f, 0f, false, false, 8f, -8.72f)
                lineTo(235.87f, 34.12f)
                arcTo(5f, 5f, 0f, false, false, 234.27f, 29.22f)
                close()
                moveTo(28f, 117.38f)
                arcToRelative(2.13f, 2.13f, 0f, false, true, 1.42f, -2.27f)
                lineTo(204.07f, 46.76f)
                lineToRelative(-117f, 83.85f)
                lineTo(29.81f, 119.37f)
                arcTo(2.12f, 2.12f, 0f, false, true, 28f, 117.38f)
                close()
                moveToRelative(70.87f, 85.38f)
                arcTo(4f, 4f, 0f, false, true, 92f, 200f)
                verticalLineTo(143.7f)
                lineTo(126.58f, 174f)
                close()
                moveToRelative(88.58f, 6.14f)
                arcToRelative(4f, 4f, 0f, false, true, -6.57f, 2.09f)
                lineTo(94.43f, 135.18f)
                lineTo(226.13f, 40.8f)
                close()
            }
        }.build()
        return _TelegramLogo!!
    }

@Suppress("ObjectPropertyName")
private var _TelegramLogo: ImageVector? = null
