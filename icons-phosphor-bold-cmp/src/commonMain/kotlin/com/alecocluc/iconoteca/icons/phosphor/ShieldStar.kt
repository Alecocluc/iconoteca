package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.ShieldStar: ImageVector
    get() {
        if (_ShieldStar != null) {
            return _ShieldStar!!
        }
        _ShieldStar = ImageVector.Builder(
            name = "ShieldStar",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(76.86f, 115.55f)
                arcToRelative(12f, 12f, 0f, false, true, 15.6f, -6.69f)
                lineTo(116f, 118.28f)
                verticalLineTo(96f)
                arcToRelative(12f, 12f, 0f, false, true, 24f, 0f)
                verticalLineToRelative(22.28f)
                lineToRelative(23.54f, -9.42f)
                arcToRelative(12f, 12f, 0f, false, true, 8.92f, 22.28f)
                lineTo(147f, 141.33f)
                lineTo(161.6f, 160.8f)
                arcToRelative(12f, 12f, 0f, true, true, -19.2f, 14.4f)
                lineTo(128f, 156f)
                lineToRelative(-14.4f, 19.2f)
                arcToRelative(12f, 12f, 0f, true, true, -19.2f, -14.4f)
                lineTo(109f, 141.33f)
                lineTo(83.54f, 131.14f)
                arcTo(12f, 12f, 0f, false, true, 76.86f, 115.55f)
                close()
                moveTo(228f, 56f)
                verticalLineTo(114.8f)
                curveToRelative(0f, 92.36f, -78.1f, 123f, -93.76f, 128.18f)
                arcToRelative(19.63f, 19.63f, 0f, false, true, -12.49f, 0f)
                curveTo(106.1f, 237.78f, 28f, 207.16f, 28f, 114.8f)
                verticalLineTo(56f)
                arcTo(20f, 20f, 0f, false, true, 48f, 36f)
                horizontalLineTo(208f)
                arcTo(20f, 20f, 0f, false, true, 228f, 56f)
                close()
                moveToRelative(-24f, 4f)
                horizontalLineTo(52f)
                verticalLineToRelative(54.8f)
                curveToRelative(0f, 73.56f, 60.53f, 99.53f, 76f, 105f)
                curveToRelative(15.48f, -5.43f, 76f, -31.4f, 76f, -104.95f)
                close()
            }
        }.build()
        return _ShieldStar!!
    }

@Suppress("ObjectPropertyName")
private var _ShieldStar: ImageVector? = null
