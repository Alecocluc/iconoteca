package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.WebhooksLogo: ImageVector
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
                moveTo(50.15f, 168f)
                lineToRelative(38.92f, -67.43f)
                lineToRelative(-2.24f, -3.88f)
                arcToRelative(48f, 48f, 0f, true, true, 85.05f, -44.17f)
                arcToRelative(8.17f, 8.17f, 0f, false, true, -3.19f, 10.4f)
                arcToRelative(8f, 8f, 0f, false, true, -11.35f, -3.72f)
                arcToRelative(32f, 32f, 0f, true, false, -56.77f, 29.3f)
                arcToRelative(0.57f, 0.57f, 0f, false, true, 0.08f, 0.13f)
                lineToRelative(13.83f, 23.94f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, 8f)
                lineTo(77.86f, 184f)
                arcToRelative(16f, 16f, 0f, false, true, -27.71f, -16f)
                close()
                moveToRelative(141f, -40f)
                horizontalLineTo(178.81f)
                lineTo(141.86f, 64f)
                arcToRelative(16f, 16f, 0f, false, false, -27.71f, 16f)
                lineToRelative(34.64f, 60f)
                arcToRelative(8f, 8f, 0f, false, false, 6.92f, 4f)
                horizontalLineToRelative(35.63f)
                curveToRelative(17.89f, 0f, 32.95f, 14.64f, 32.66f, 32.53f)
                arcTo(32f, 32f, 0f, false, true, 192.31f, 208f)
                arcToRelative(8.23f, 8.23f, 0f, false, false, -8.28f, 7.33f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, 8.67f)
                arcToRelative(48.05f, 48.05f, 0f, false, false, 48f, -48.93f)
                curveTo(239.49f, 148.79f, 217.48f, 128f, 191.19f, 128f)
                close()
                moveTo(208f, 175.23f)
                curveToRelative(-0.4f, -8.61f, -7.82f, -15.23f, -16.43f, -15.23f)
                horizontalLineTo(114.81f)
                arcToRelative(8f, 8f, 0f, false, false, -6.93f, 4f)
                lineTo(91.72f, 192f)
                horizontalLineToRelative(0f)
                arcToRelative(32f, 32f, 0f, true, true, -53.47f, -35f)
                arcToRelative(8.2f, 8.2f, 0f, false, false, -0.92f, -11f)
                arcToRelative(8f, 8f, 0f, false, false, -11.72f, 1.17f)
                arcTo(47.63f, 47.63f, 0f, false, false, 16f, 175.54f)
                arcTo(48f, 48f, 0f, false, false, 105.55f, 200f)
                verticalLineToRelative(0f)
                lineToRelative(4.62f, -8f)
                horizontalLineTo(192f)
                arcTo(16f, 16f, 0f, false, false, 208f, 175.23f)
                close()
            }
        }.build()
        return _WebhooksLogo!!
    }

@Suppress("ObjectPropertyName")
private var _WebhooksLogo: ImageVector? = null
