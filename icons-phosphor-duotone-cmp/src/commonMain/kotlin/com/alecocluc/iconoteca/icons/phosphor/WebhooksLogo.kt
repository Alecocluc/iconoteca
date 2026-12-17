package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.WebhooksLogo: ImageVector
    get() {
        if (_WebhooksLogo != null) {
            return _WebhooksLogo!!
        }
        _WebhooksLogo = ImageVector.Builder(
            name = "WebhooksLogo",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(128f, 112f)
                arcToRelative(40f, 40f, 0f, true, true, 40f, -40f)
                arcTo(40f, 40f, 0f, false, true, 128f, 112f)
                close()
                moveToRelative(64f, 24f)
                arcToRelative(40f, 40f, 0f, true, false, 40f, 40f)
                arcTo(40f, 40f, 0f, false, false, 192f, 136f)
                close()
                moveTo(64f, 136f)
                arcToRelative(40f, 40f, 0f, true, false, 40f, 40f)
                arcTo(40f, 40f, 0f, false, false, 64f, 136f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(178.16f, 184f)
                horizontalLineTo(111.32f)
                arcTo(48f, 48f, 0f, true, true, 25.6f, 147.19f)
                arcToRelative(8f, 8f, 0f, false, true, 12.8f, 9.61f)
                arcTo(31.69f, 31.69f, 0f, false, false, 32f, 176f)
                arcToRelative(32f, 32f, 0f, false, false, 64f, 0f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, -8f)
                horizontalLineToRelative(74.16f)
                arcToRelative(16f, 16f, 0f, true, true, 0f, 16f)
                close()
                moveTo(64f, 192f)
                arcToRelative(16f, 16f, 0f, false, false, 14.08f, -23.61f)
                lineToRelative(35.77f, -58.14f)
                arcToRelative(8f, 8f, 0f, false, false, -2.62f, -11f)
                arcToRelative(32f, 32f, 0f, true, true, 46.1f, -40.06f)
                arcTo(8f, 8f, 0f, true, false, 172f, 52.79f)
                arcToRelative(48f, 48f, 0f, true, false, -75.62f, 55.33f)
                lineTo(64.44f, 160f)
                curveToRelative(-0.15f, 0f, -0.29f, 0f, -0.44f, 0f)
                arcToRelative(16f, 16f, 0f, false, false, 0f, 32f)
                close()
                moveToRelative(128f, -64f)
                arcToRelative(48.18f, 48.18f, 0f, false, false, -18f, 3.49f)
                lineTo(142.08f, 79.6f)
                arcTo(16f, 16f, 0f, true, false, 128f, 88f)
                lineToRelative(0.44f, 0f)
                lineToRelative(35.78f, 58.15f)
                arcToRelative(8f, 8f, 0f, false, false, 11f, 2.61f)
                arcTo(32f, 32f, 0f, true, true, 192f, 208f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                arcToRelative(48f, 48f, 0f, false, false, 0f, -96f)
                close()
            }
        }.build()
        return _WebhooksLogo!!
    }

@Suppress("ObjectPropertyName")
private var _WebhooksLogo: ImageVector? = null
