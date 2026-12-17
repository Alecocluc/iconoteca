package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.WebhooksLogo: ImageVector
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
                moveTo(179.37f, 182f)
                horizontalLineTo(109.6f)
                arcToRelative(46f, 46f, 0f, true, true, -82.4f, -33.61f)
                arcToRelative(6f, 6f, 0f, false, true, 9.6f, 7.21f)
                arcTo(33.68f, 33.68f, 0f, false, false, 30f, 176f)
                arcToRelative(34f, 34f, 0f, false, false, 68f, 0f)
                arcToRelative(6f, 6f, 0f, false, true, 6f, -6f)
                horizontalLineToRelative(75.37f)
                arcToRelative(14f, 14f, 0f, true, true, 0f, 12f)
                close()
                moveTo(64f, 190f)
                arcToRelative(14f, 14f, 0f, false, false, 11.73f, -21.62f)
                lineToRelative(36.42f, -59.18f)
                arcToRelative(6f, 6f, 0f, false, false, -2f, -8.25f)
                arcToRelative(34f, 34f, 0f, true, true, 49f, -42.57f)
                arcToRelative(6f, 6f, 0f, true, false, 11f, -4.79f)
                arcTo(46f, 46f, 0f, true, false, 99f, 107.7f)
                lineTo(65.52f, 162.08f)
                curveToRelative(-0.5f, -0.05f, -1f, -0.08f, -1.52f, -0.08f)
                arcToRelative(14f, 14f, 0f, false, false, 0f, 28f)
                close()
                moveToRelative(128f, -60f)
                arcToRelative(46f, 46f, 0f, false, false, -18.8f, 4f)
                lineTo(139.73f, 79.61f)
                arcTo(14f, 14f, 0f, true, false, 128f, 86f)
                arcToRelative(12.79f, 12.79f, 0f, false, false, 1.52f, -0.09f)
                lineToRelative(36.4f, 59.17f)
                arcToRelative(6.05f, 6.05f, 0f, false, false, 3.73f, 2.69f)
                arcToRelative(6f, 6f, 0f, false, false, 4.53f, -0.73f)
                arcTo(34f, 34f, 0f, true, true, 192f, 210f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                arcToRelative(46f, 46f, 0f, false, false, 0f, -92f)
                close()
            }
        }.build()
        return _WebhooksLogo!!
    }

@Suppress("ObjectPropertyName")
private var _WebhooksLogo: ImageVector? = null
