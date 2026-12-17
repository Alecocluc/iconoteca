package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.FileAudio: ImageVector
    get() {
        if (_FileAudio != null) {
            return _FileAudio!!
        }
        _FileAudio = ImageVector.Builder(
            name = "FileAudio",
            defaultWidth = 384.dp,
            defaultHeight = 512.dp,
            viewportWidth = 384f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(0f, 64f)
                curveTo(0f, 28.7f, 28.7f, 0f, 64f, 0f)
                lineTo(213.5f, 0f)
                curveToRelative(17f, 0f, 33.3f, 6.7f, 45.3f, 18.7f)
                lineTo(365.3f, 125.3f)
                curveToRelative(12f, 12f, 18.7f, 28.3f, 18.7f, 45.3f)
                lineTo(384f, 448f)
                curveToRelative(0f, 35.3f, -28.7f, 64f, -64f, 64f)
                lineTo(64f, 512f)
                curveToRelative(-35.3f, 0f, -64f, -28.7f, -64f, -64f)
                lineTo(0f, 64f)
                close()
                moveToRelative(208f, -5.5f)
                lineToRelative(0f, 93.5f)
                curveToRelative(0f, 13.3f, 10.7f, 24f, 24f, 24f)
                lineTo(325.5f, 176f)
                lineTo(208f, 58.5f)
                close()
                moveToRelative(53.8f, 185.2f)
                curveToRelative(-9.1f, -6.3f, -21.5f, -4.1f, -27.8f, 5f)
                reflectiveCurveToRelative(-4.1f, 21.5f, 5f, 27.8f)
                curveToRelative(23.9f, 16.7f, 39.4f, 44.3f, 39.4f, 75.5f)
                reflectiveCurveToRelative(-15.6f, 58.9f, -39.4f, 75.5f)
                curveToRelative(-9.1f, 6.3f, -11.3f, 18.8f, -5f, 27.8f)
                reflectiveCurveToRelative(18.8f, 11.3f, 27.8f, 5f)
                curveToRelative(34.1f, -23.8f, 56.6f, -63.5f, 56.6f, -108.3f)
                reflectiveCurveTo(296f, 267.5f, 261.8f, 243.7f)
                close()
                moveTo(80f, 312f)
                curveToRelative(-8.8f, 0f, -16f, 7.2f, -16f, 16f)
                lineToRelative(0f, 48f)
                curveToRelative(0f, 8.8f, 7.2f, 16f, 16f, 16f)
                lineToRelative(24f, 0f)
                lineToRelative(27.2f, 34f)
                curveToRelative(3f, 3.8f, 7.6f, 6f, 12.5f, 6f)
                lineToRelative(0.3f, 0f)
                curveToRelative(8.8f, 0f, 16f, -7.2f, 16f, -16f)
                lineToRelative(0f, -128f)
                curveToRelative(0f, -8.8f, -7.2f, -16f, -16f, -16f)
                lineToRelative(-0.3f, 0f)
                curveToRelative(-4.9f, 0f, -9.5f, 2.2f, -12.5f, 6f)
                lineToRelative(-27.2f, 34f)
                lineToRelative(-24f, 0f)
                close()
                moveToRelative(128f, 72.2f)
                curveToRelative(0f, 10.7f, 10.5f, 18.2f, 18.9f, 11.6f)
                curveToRelative(12.9f, -10.3f, 21.1f, -26.1f, 21.1f, -43.8f)
                reflectiveCurveToRelative(-8.2f, -33.5f, -21.1f, -43.8f)
                curveToRelative(-8.4f, -6.7f, -18.9f, 0.9f, -18.9f, 11.6f)
                lineToRelative(0f, 64.5f)
                close()
            }
        }.build()
        return _FileAudio!!
    }

@Suppress("ObjectPropertyName")
private var _FileAudio: ImageVector? = null
