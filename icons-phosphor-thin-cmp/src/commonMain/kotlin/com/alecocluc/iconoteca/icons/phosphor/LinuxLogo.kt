package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.LinuxLogo: ImageVector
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
                moveTo(226.49f, 219.12f)
                arcToRelative(4f, 4f, 0f, false, true, -5.61f, -0.62f)
                curveTo(219.54f, 216.82f, 188f, 176.48f, 188f, 96f)
                arcTo(60f, 60f, 0f, false, false, 68f, 96f)
                curveToRelative(0f, 80.48f, -31.53f, 120.82f, -32.88f, 122.5f)
                arcToRelative(4f, 4f, 0f, false, true, -6.25f, -5f)
                curveTo(29.18f, 213.11f, 60f, 173.45f, 60f, 96f)
                arcToRelative(68f, 68f, 0f, false, true, 136f, 0f)
                curveToRelative(0f, 40.48f, 8.47f, 70.27f, 15.57f, 88.14f)
                curveToRelative(7.69f, 19.35f, 15.48f, 29.27f, 15.56f, 29.36f)
                arcTo(4f, 4f, 0f, false, true, 226.49f, 219.12f)
                close()
                moveTo(100f, 100f)
                arcToRelative(8f, 8f, 0f, true, false, 8f, 8f)
                arcTo(8f, 8f, 0f, false, false, 100f, 100f)
                close()
                moveToRelative(64f, 8f)
                arcToRelative(8f, 8f, 0f, true, false, -8f, 8f)
                arcTo(8f, 8f, 0f, false, false, 164f, 108f)
                close()
                moveTo(97.79f, 140.42f)
                arcToRelative(4f, 4f, 0f, true, false, -3.58f, 7.16f)
                lineToRelative(32f, 16f)
                arcToRelative(4f, 4f, 0f, false, false, 3.58f, 0f)
                lineToRelative(32f, -16f)
                arcToRelative(4f, 4f, 0f, false, false, -3.58f, -7.16f)
                lineTo(128f, 155.53f)
                close()
                moveTo(128f, 188f)
                arcToRelative(50.05f, 50.05f, 0f, false, false, -43.49f, 26.05f)
                arcToRelative(4f, 4f, 0f, true, false, 7f, 3.89f)
                arcToRelative(41.34f, 41.34f, 0f, false, true, 73f, 0f)
                arcTo(4f, 4f, 0f, false, false, 168f, 220f)
                arcToRelative(3.94f, 3.94f, 0f, false, false, 1.94f, -0.51f)
                arcToRelative(4f, 4f, 0f, false, false, 1.55f, -5.44f)
                arcTo(50.07f, 50.07f, 0f, false, false, 128f, 188f)
                close()
            }
        }.build()
        return _LinuxLogo!!
    }

@Suppress("ObjectPropertyName")
private var _LinuxLogo: ImageVector? = null
