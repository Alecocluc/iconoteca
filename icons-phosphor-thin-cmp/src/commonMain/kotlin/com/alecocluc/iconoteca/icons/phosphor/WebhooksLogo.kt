package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.WebhooksLogo: ImageVector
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
                moveTo(180.7f, 180f)
                horizontalLineTo(107.81f)
                arcToRelative(44f, 44f, 0f, true, true, -79f, -30.41f)
                arcToRelative(4f, 4f, 0f, false, true, 6.4f, 4.81f)
                arcTo(35.67f, 35.67f, 0f, false, false, 28f, 176f)
                arcToRelative(36f, 36f, 0f, false, false, 72f, 0f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, -4f)
                horizontalLineToRelative(76.7f)
                arcToRelative(12f, 12f, 0f, true, true, 0f, 8f)
                close()
                moveTo(64f, 188f)
                arcToRelative(12f, 12f, 0f, false, false, 9.33f, -19.54f)
                lineToRelative(37.11f, -60.3f)
                arcToRelative(4f, 4f, 0f, false, false, -1.31f, -5.51f)
                arcTo(36f, 36f, 0f, true, true, 161f, 57.58f)
                arcToRelative(4f, 4f, 0f, true, false, 7.33f, -3.19f)
                arcToRelative(44f, 44f, 0f, true, false, -66.71f, 52.83f)
                lineToRelative(-35.1f, 57.05f)
                arcTo(11.58f, 11.58f, 0f, false, false, 64f, 164f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                close()
                moveToRelative(128f, -56f)
                arcToRelative(44f, 44f, 0f, false, false, -19.56f, 4.58f)
                lineToRelative(-35.11f, -57f)
                arcTo(12f, 12f, 0f, true, false, 128f, 84f)
                arcToRelative(12.24f, 12.24f, 0f, false, false, 2.52f, -0.27f)
                lineTo(167.63f, 144f)
                arcToRelative(4f, 4f, 0f, false, false, 5.5f, 1.31f)
                arcTo(36f, 36f, 0f, true, true, 192f, 212f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 8f)
                arcToRelative(44f, 44f, 0f, false, false, 0f, -88f)
                close()
            }
        }.build()
        return _WebhooksLogo!!
    }

@Suppress("ObjectPropertyName")
private var _WebhooksLogo: ImageVector? = null
