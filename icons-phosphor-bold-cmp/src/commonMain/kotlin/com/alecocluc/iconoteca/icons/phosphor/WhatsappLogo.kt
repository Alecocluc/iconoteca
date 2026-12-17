package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.WhatsappLogo: ImageVector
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
                moveTo(187.3f, 159.06f)
                arcTo(36.09f, 36.09f, 0f, false, true, 152f, 188f)
                arcToRelative(84.09f, 84.09f, 0f, false, true, -84f, -84f)
                arcTo(36.09f, 36.09f, 0f, false, true, 96.94f, 68.7f)
                arcTo(12f, 12f, 0f, false, true, 110f, 75.1f)
                lineToRelative(11.48f, 23f)
                arcToRelative(12f, 12f, 0f, false, true, -0.75f, 12f)
                lineToRelative(-8.52f, 12.78f)
                arcToRelative(44.56f, 44.56f, 0f, false, false, 20.91f, 20.91f)
                lineToRelative(12.78f, -8.52f)
                arcToRelative(12f, 12f, 0f, false, true, 12f, -0.75f)
                lineToRelative(23f, 11.48f)
                arcTo(12f, 12f, 0f, false, true, 187.3f, 159.06f)
                close()
                moveTo(236f, 128f)
                arcTo(108f, 108f, 0f, false, true, 78.77f, 224.15f)
                lineTo(46.34f, 235f)
                arcTo(20f, 20f, 0f, false, true, 21f, 209.66f)
                lineToRelative(10.81f, -32.43f)
                arcTo(108f, 108f, 0f, true, true, 236f, 128f)
                close()
                moveToRelative(-24f, 0f)
                arcTo(84f, 84f, 0f, true, false, 55.27f, 170.06f)
                arcToRelative(12f, 12f, 0f, false, true, 1f, 9.81f)
                lineToRelative(-9.93f, 29.79f)
                lineToRelative(29.79f, -9.93f)
                arcToRelative(12.1f, 12.1f, 0f, false, true, 3.8f, -0.62f)
                arcToRelative(12f, 12f, 0f, false, true, 6f, 1.62f)
                arcTo(84f, 84f, 0f, false, false, 212f, 128f)
                close()
            }
        }.build()
        return _WhatsappLogo!!
    }

@Suppress("ObjectPropertyName")
private var _WhatsappLogo: ImageVector? = null
