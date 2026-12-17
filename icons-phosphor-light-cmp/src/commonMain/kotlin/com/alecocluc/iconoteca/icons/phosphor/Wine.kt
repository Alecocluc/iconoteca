package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Wine: ImageVector
    get() {
        if (_Wine != null) {
            return _Wine!!
        }
        _Wine = ImageVector.Builder(
            name = "Wine",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(203.41f, 96.23f)
                lineTo(181.64f, 22.3f)
                arcToRelative(6f, 6f, 0f, false, false, -5.75f, -4.3f)
                horizontalLineTo(80.11f)
                arcToRelative(6f, 6f, 0f, false, false, -5.75f, 4.3f)
                lineTo(52.59f, 96.23f)
                arcToRelative(61.48f, 61.48f, 0f, false, false, 16.87f, 62.65f)
                arcTo(85.35f, 85.35f, 0f, false, false, 122f, 181.77f)
                verticalLineTo(226f)
                horizontalLineTo(88f)
                arcToRelative(6f, 6f, 0f, true, false, 0f, 12f)
                horizontalLineToRelative(80f)
                arcToRelative(6f, 6f, 0f, true, false, 0f, -12f)
                horizontalLineTo(134f)
                verticalLineTo(181.77f)
                arcToRelative(85.38f, 85.38f, 0f, false, false, 52.54f, -22.89f)
                arcTo(61.48f, 61.48f, 0f, false, false, 203.41f, 96.23f)
                close()
                moveTo(84.6f, 30f)
                horizontalLineToRelative(86.8f)
                lineToRelative(20.51f, 69.63f)
                curveToRelative(0.26f, 0.9f, 0.5f, 1.8f, 0.71f, 2.7f)
                curveToRelative(-22.54f, 9.07f, -48.17f, -0.73f, -61.91f, -7.68f)
                curveTo(104.1f, 81.17f, 83.48f, 80.34f, 68.83f, 83.52f)
                close()
                moveToRelative(93.75f, 120.11f)
                arcToRelative(73.67f, 73.67f, 0f, false, true, -100.7f, 0f)
                arcTo(49.53f, 49.53f, 0f, false, true, 64.09f, 99.63f)
                lineToRelative(0.74f, -2.51f)
                curveToRelative(12.34f, -4.46f, 32.26f, -6.05f, 60.46f, 8.23f)
                curveToRelative(11f, 5.55f, 28.65f, 12.64f, 47.52f, 12.64f)
                arcTo(65.56f, 65.56f, 0f, false, false, 194f, 114.62f)
                arcTo(49.22f, 49.22f, 0f, false, true, 178.35f, 150.11f)
                close()
            }
        }.build()
        return _Wine!!
    }

@Suppress("ObjectPropertyName")
private var _Wine: ImageVector? = null
