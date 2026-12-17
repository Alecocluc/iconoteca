package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.WhatsappLogo: ImageVector
    get() {
        if (_WhatsappLogo != null) {
            return _WhatsappLogo!!
        }
        _WhatsappLogo = ImageVector.Builder(
            name = "WhatsappLogo",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(185.79f, 148.42f)
                lineToRelative(-32f, -16f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, 0.25f)
                lineToRelative(-16.64f, 11.1f)
                arcToRelative(44.56f, 44.56f, 0f, false, true, -20.91f, -20.91f)
                lineToRelative(11.1f, -16.64f)
                arcToRelative(4f, 4f, 0f, false, false, 0.25f, -4f)
                lineToRelative(-16f, -32f)
                arcTo(4f, 4f, 0f, false, false, 104f, 68f)
                arcToRelative(36f, 36f, 0f, false, false, -36f, 36f)
                arcToRelative(84.09f, 84.09f, 0f, false, false, 84f, 84f)
                arcToRelative(36f, 36f, 0f, false, false, 36f, -36f)
                arcTo(4f, 4f, 0f, false, false, 185.79f, 148.42f)
                close()
                moveTo(152f, 180f)
                arcToRelative(76.08f, 76.08f, 0f, false, true, -76f, -76f)
                arcToRelative(28f, 28f, 0f, false, true, 25.58f, -27.9f)
                lineToRelative(13.8f, 27.61f)
                lineToRelative(-11f, 16.54f)
                arcTo(4f, 4f, 0f, false, false, 104f, 124f)
                arcToRelative(52.43f, 52.43f, 0f, false, false, 28f, 28f)
                arcToRelative(4f, 4f, 0f, false, false, 3.76f, -0.37f)
                lineToRelative(16.54f, -11f)
                lineToRelative(27.61f, 13.8f)
                arcTo(28f, 28f, 0f, false, true, 152f, 180f)
                close()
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
        return _WhatsappLogo!!
    }

@Suppress("ObjectPropertyName")
private var _WhatsappLogo: ImageVector? = null
