package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.WhatsappLogo: ImageVector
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
                fillAlpha = 0.2f,
            ) {
                moveTo(128f, 32f)
                arcTo(96f, 96f, 0f, false, false, 44.89f, 176.07f)
                lineTo(32.42f, 213.46f)
                arcToRelative(8f, 8f, 0f, false, false, 10.12f, 10.12f)
                lineToRelative(37.39f, -12.47f)
                arcTo(96f, 96f, 0f, true, false, 128f, 32f)
                close()
                moveToRelative(24f, 152f)
                arcToRelative(80f, 80f, 0f, false, true, -80f, -80f)
                arcToRelative(32f, 32f, 0f, false, true, 32f, -32f)
                lineToRelative(16f, 32f)
                lineToRelative(-12.32f, 18.47f)
                arcToRelative(48.19f, 48.19f, 0f, false, false, 25.85f, 25.85f)
                lineTo(152f, 136f)
                lineToRelative(32f, 16f)
                arcTo(32f, 32f, 0f, false, true, 152f, 184f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(187.58f, 144.84f)
                lineToRelative(-32f, -16f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 0.5f)
                lineToRelative(-14.69f, 9.8f)
                arcToRelative(40.55f, 40.55f, 0f, false, true, -16f, -16f)
                lineToRelative(9.8f, -14.69f)
                arcToRelative(8f, 8f, 0f, false, false, 0.5f, -8f)
                lineToRelative(-16f, -32f)
                arcTo(8f, 8f, 0f, false, false, 104f, 64f)
                arcToRelative(40f, 40f, 0f, false, false, -40f, 40f)
                arcToRelative(88.1f, 88.1f, 0f, false, false, 88f, 88f)
                arcToRelative(40f, 40f, 0f, false, false, 40f, -40f)
                arcTo(8f, 8f, 0f, false, false, 187.58f, 144.84f)
                close()
                moveTo(152f, 176f)
                arcToRelative(72.08f, 72.08f, 0f, false, true, -72f, -72f)
                arcTo(24f, 24f, 0f, false, true, 99.29f, 80.46f)
                lineToRelative(11.48f, 23f)
                lineTo(101f, 118f)
                arcToRelative(8f, 8f, 0f, false, false, -0.73f, 7.51f)
                arcToRelative(56.47f, 56.47f, 0f, false, false, 30.15f, 30.15f)
                arcTo(8f, 8f, 0f, false, false, 138f, 155f)
                lineToRelative(14.62f, -9.74f)
                lineToRelative(23f, 11.48f)
                arcTo(24f, 24f, 0f, false, true, 152f, 176f)
                close()
                moveTo(128f, 24f)
                arcTo(104f, 104f, 0f, false, false, 36.18f, 176.88f)
                lineTo(24.83f, 210.93f)
                arcToRelative(16f, 16f, 0f, false, false, 20.24f, 20.24f)
                lineToRelative(34.05f, -11.35f)
                arcTo(104f, 104f, 0f, true, false, 128f, 24f)
                close()
                moveToRelative(0f, 192f)
                arcToRelative(87.87f, 87.87f, 0f, false, true, -44.06f, -11.81f)
                arcToRelative(8f, 8f, 0f, false, false, -6.54f, -0.67f)
                lineTo(40f, 216f)
                lineTo(52.47f, 178.6f)
                arcToRelative(8f, 8f, 0f, false, false, -0.66f, -6.54f)
                arcTo(88f, 88f, 0f, true, true, 128f, 216f)
                close()
            }
        }.build()
        return _WhatsappLogo!!
    }

@Suppress("ObjectPropertyName")
private var _WhatsappLogo: ImageVector? = null
