package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.WebhooksLogo: ImageVector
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
            ) {
                moveTo(114.59f, 188f)
                arcTo(52f, 52f, 0f, false, true, 12f, 176f)
                arcToRelative(51.54f, 51.54f, 0f, false, true, 10.41f, -31.21f)
                arcTo(12f, 12f, 0f, true, true, 41.59f, 159.2f)
                arcTo(27.74f, 27.74f, 0f, false, false, 36f, 176f)
                arcToRelative(28f, 28f, 0f, false, false, 56f, 0f)
                arcToRelative(12f, 12f, 0f, false, true, 12f, -12f)
                horizontalLineToRelative(88f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, 24f)
                close()
                moveToRelative(-56.88f, -1.78f)
                arcToRelative(12f, 12f, 0f, false, false, 16.51f, -3.93f)
                lineToRelative(43f, -69.94f)
                arcToRelative(12f, 12f, 0f, false, false, -3.93f, -16.51f)
                arcToRelative(28f, 28f, 0f, true, true, 40.34f, -35.06f)
                arcToRelative(12f, 12f, 0f, true, false, 22f, -9.59f)
                arcToRelative(52f, 52f, 0f, true, false, -84.42f, 57.62f)
                lineToRelative(-37.47f, 60.9f)
                arcTo(12f, 12f, 0f, false, false, 57.71f, 186.22f)
                close()
                moveTo(192f, 124f)
                arcToRelative(51.89f, 51.89f, 0f, false, false, -16.3f, 2.62f)
                lineTo(138.22f, 65.7f)
                arcToRelative(12f, 12f, 0f, false, false, -20.44f, 12.58f)
                lineToRelative(43f, 69.93f)
                arcToRelative(12f, 12f, 0f, false, false, 16.52f, 3.93f)
                arcTo(28f, 28f, 0f, true, true, 192f, 204f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                arcToRelative(52f, 52f, 0f, false, false, 0f, -104f)
                close()
            }
        }.build()
        return _WebhooksLogo!!
    }

@Suppress("ObjectPropertyName")
private var _WebhooksLogo: ImageVector? = null
