package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.LinuxLogo: ImageVector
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
                moveTo(231.49f, 225.38f)
                arcToRelative(12f, 12f, 0f, false, true, -16.89f, -1.9f)
                curveTo(213.19f, 221.72f, 180f, 179.24f, 180f, 96f)
                arcTo(52f, 52f, 0f, true, false, 76f, 96f)
                curveToRelative(0f, 83.24f, -33.21f, 125.72f, -34.62f, 127.48f)
                arcTo(12f, 12f, 0f, false, true, 22.6f, 208.53f)
                curveTo(23f, 208f, 52f, 170.06f, 52f, 96f)
                arcToRelative(76f, 76f, 0f, true, true, 152f, 0f)
                curveToRelative(0f, 74.19f, 29.1f, 112.16f, 29.4f, 112.54f)
                arcTo(12f, 12f, 0f, false, true, 231.49f, 225.38f)
                close()
                moveTo(104f, 128f)
                arcToRelative(16f, 16f, 0f, true, false, -16f, -16f)
                arcTo(16f, 16f, 0f, false, false, 104f, 128f)
                close()
                moveToRelative(64f, -16f)
                arcToRelative(16f, 16f, 0f, true, false, -16f, 16f)
                arcTo(16f, 16f, 0f, false, false, 168f, 112f)
                close()
                moveTo(95.26f, 163f)
                lineToRelative(28f, 12f)
                arcToRelative(12f, 12f, 0f, false, false, 9.45f, 0f)
                lineToRelative(28f, -12f)
                arcTo(12f, 12f, 0f, false, false, 151.26f, 141f)
                lineToRelative(-23.27f, 10f)
                lineToRelative(-23.27f, -10f)
                arcTo(12f, 12f, 0f, false, false, 95.26f, 163f)
                close()
                moveTo(128f, 192f)
                arcToRelative(57.12f, 57.12f, 0f, false, false, -38.66f, 15.15f)
                arcToRelative(12f, 12f, 0f, false, false, 16.23f, 17.69f)
                arcToRelative(32.86f, 32.86f, 0f, false, true, 44.85f, 0f)
                arcToRelative(12f, 12f, 0f, true, false, 16.23f, -17.69f)
                arcTo(57.1f, 57.1f, 0f, false, false, 128f, 192f)
                close()
            }
        }.build()
        return _LinuxLogo!!
    }

@Suppress("ObjectPropertyName")
private var _LinuxLogo: ImageVector? = null
