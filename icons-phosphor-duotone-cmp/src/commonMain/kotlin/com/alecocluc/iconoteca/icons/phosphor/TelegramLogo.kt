package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.TelegramLogo: ImageVector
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
                fillAlpha = 0.2f,
            ) {
                moveTo(88f, 200f)
                verticalLineTo(134.87f)
                lineToRelative(44.37f, 38.91f)
                lineToRelative(-30.61f, 31.76f)
                arcTo(8f, 8f, 0f, false, true, 88f, 200f)
                close()
                moveTo(230.63f, 32.07f)
                lineTo(28f, 111.38f)
                arcTo(6.23f, 6.23f, 0f, false, false, 29f, 123.3f)
                lineToRelative(59f, 11.57f)
                lineTo(232f, 33.22f)
                arcTo(1f, 1f, 0f, false, false, 230.63f, 32.07f)
                close()
            }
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
                moveToRelative(-61.14f, 36f)
                lineTo(86.15f, 126.35f)
                lineToRelative(-49.61f, -9.73f)
                close()
                moveTo(96f, 200f)
                verticalLineTo(152.52f)
                lineToRelative(24.79f, 21.74f)
                close()
                moveToRelative(87.53f, 8f)
                lineTo(100.85f, 135.5f)
                lineToRelative(119f, -85.29f)
                close()
            }
        }.build()
        return _TelegramLogo!!
    }

@Suppress("ObjectPropertyName")
private var _TelegramLogo: ImageVector? = null
