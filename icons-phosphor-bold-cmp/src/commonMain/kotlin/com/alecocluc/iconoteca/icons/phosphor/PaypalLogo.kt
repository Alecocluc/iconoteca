package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.PaypalLogo: ImageVector
    get() {
        if (_PaypalLogo != null) {
            return _PaypalLogo!!
        }
        _PaypalLogo = ImageVector.Builder(
            name = "PaypalLogo",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(223.27f, 91.08f)
                arcToRelative(59.82f, 59.82f, 0f, false, false, -19.5f, -16.27f)
                arcTo(60f, 60f, 0f, false, false, 144f, 20f)
                horizontalLineTo(84f)
                arcTo(20f, 20f, 0f, false, false, 64.6f, 35.15f)
                lineToRelative(-36f, 144f)
                arcTo(20f, 20f, 0f, false, false, 48f, 204f)
                horizontalLineTo(70.39f)
                lineToRelative(-1.79f, 7.15f)
                arcTo(20f, 20f, 0f, false, false, 88f, 236f)
                horizontalLineToRelative(31.5f)
                arcToRelative(20f, 20f, 0f, false, false, 19.4f, -15.15f)
                lineTo(147.13f, 188f)
                horizontalLineTo(176f)
                arcToRelative(60f, 60f, 0f, false, false, 47.29f, -96.92f)
                close()
                moveTo(87.13f, 44f)
                horizontalLineTo(144f)
                arcToRelative(35.77f, 35.77f, 0f, false, true, 28.37f, 13.85f)
                arcTo(36.18f, 36.18f, 0f, false, true, 178f, 68.06f)
                curveToRelative(-0.66f, 0f, -1.31f, -0.06f, -2f, -0.06f)
                horizontalLineTo(120f)
                arcTo(20f, 20f, 0f, false, false, 100.6f, 83.15f)
                lineTo(76.39f, 180f)
                horizontalLineTo(53.13f)
                close()
                moveToRelative(90.76f, 48.05f)
                arcTo(35.93f, 35.93f, 0f, false, true, 144f, 116f)
                horizontalLineTo(117.13f)
                lineToRelative(6f, -24f)
                horizontalLineTo(176f)
                curveTo(176.62f, 92f, 177.26f, 92f, 177.89f, 92.05f)
                close()
                moveToRelative(33f, 44.68f)
                arcTo(35.94f, 35.94f, 0f, false, true, 176f, 164f)
                horizontalLineTo(144f)
                arcToRelative(20f, 20f, 0f, false, false, -19.4f, 15.15f)
                lineTo(116.39f, 212f)
                horizontalLineTo(93.13f)
                lineToRelative(18f, -72f)
                horizontalLineTo(144f)
                arcToRelative(59.89f, 59.89f, 0f, false, false, 56.1f, -38.75f)
                arcToRelative(36.12f, 36.12f, 0f, false, true, 10.82f, 35.48f)
                close()
            }
        }.build()
        return _PaypalLogo!!
    }

@Suppress("ObjectPropertyName")
private var _PaypalLogo: ImageVector? = null
