package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.LinuxLogo: ImageVector
    get() {
        if (_LinuxLogo != null) {
            return _LinuxLogo!!
        }
        _LinuxLogo = ImageVector.Builder(
            name = "LinuxLogo",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(161.22f, 217.74f)
                arcToRelative(4f, 4f, 0f, false, true, -3.31f, 6.26f)
                horizontalLineTo(98.1f)
                arcToRelative(4f, 4f, 0f, false, true, -3.31f, -6.26f)
                arcToRelative(40f, 40f, 0f, false, true, 66.43f, 0f)
                close()
                moveToRelative(68.93f, 3.37f)
                arcToRelative(8.29f, 8.29f, 0f, false, true, -6.43f, 2.89f)
                horizontalLineTo(184.56f)
                arcToRelative(4f, 4f, 0f, false, true, -3.76f, -2.65f)
                arcToRelative(56f, 56f, 0f, false, false, -105.59f, 0f)
                arcTo(4f, 4f, 0f, false, true, 71.45f, 224f)
                horizontalLineTo(32.23f)
                arcToRelative(8.2f, 8.2f, 0f, false, true, -6.42f, -2.93f)
                arcTo(8f, 8f, 0f, false, true, 25.75f, 211f)
                curveToRelative(0.06f, -0.07f, 7.64f, -9.78f, 15.12f, -28.72f)
                curveTo(47.77f, 164.8f, 56f, 135.64f, 56f, 96f)
                arcToRelative(72f, 72f, 0f, false, true, 144f, 0f)
                curveToRelative(0f, 39.64f, 8.23f, 68.8f, 15.13f, 86.28f)
                curveToRelative(7.48f, 18.94f, 15.06f, 28.65f, 15.13f, 28.74f)
                arcTo(8f, 8f, 0f, false, true, 230.15f, 221.11f)
                close()
                moveTo(88f, 108f)
                arcToRelative(12f, 12f, 0f, true, false, 12f, -12f)
                arcTo(12f, 12f, 0f, false, false, 88f, 108f)
                close()
                moveToRelative(79.16f, 32.42f)
                arcToRelative(8f, 8f, 0f, false, false, -10.73f, -3.58f)
                lineTo(128f, 151.06f)
                lineTo(99.58f, 136.84f)
                arcToRelative(8f, 8f, 0f, false, false, -7.15f, 14.32f)
                lineToRelative(32f, 16f)
                arcToRelative(8f, 8f, 0f, false, false, 7.15f, 0f)
                lineToRelative(32f, -16f)
                arcTo(8f, 8f, 0f, false, false, 167.16f, 140.42f)
                close()
                moveTo(168f, 108f)
                arcToRelative(12f, 12f, 0f, true, false, -12f, 12f)
                arcTo(12f, 12f, 0f, false, false, 168f, 108f)
                close()
            }
        }.build()
        return _LinuxLogo!!
    }

@Suppress("ObjectPropertyName")
private var _LinuxLogo: ImageVector? = null
