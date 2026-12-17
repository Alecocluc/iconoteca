package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.FileWord: ImageVector
    get() {
        if (_FileWord != null) {
            return _FileWord!!
        }
        _FileWord = ImageVector.Builder(
            name = "FileWord",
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
                moveTo(135.4f, 274.8f)
                curveToRelative(-2.9f, -12.9f, -15.7f, -21.1f, -28.6f, -18.2f)
                reflectiveCurveToRelative(-21.1f, 15.7f, -18.2f, 28.6f)
                lineToRelative(32f, 144f)
                curveToRelative(2.3f, 10.5f, 11.4f, 18.2f, 22.2f, 18.8f)
                reflectiveCurveToRelative(20.6f, -6.1f, 24f, -16.4f)
                lineToRelative(25.2f, -75.7f)
                lineToRelative(25.2f, 75.7f)
                curveToRelative(3.4f, 10.2f, 13.2f, 16.9f, 24f, 16.4f)
                reflectiveCurveToRelative(19.9f, -8.2f, 22.2f, -18.8f)
                lineToRelative(32f, -144f)
                curveToRelative(2.9f, -12.9f, -5.3f, -25.8f, -18.2f, -28.6f)
                reflectiveCurveToRelative(-25.8f, 5.3f, -28.6f, 18.2f)
                lineToRelative(-13.2f, 59.4f)
                lineToRelative(-20.6f, -61.8f)
                curveToRelative(-3.3f, -9.8f, -12.4f, -16.4f, -22.8f, -16.4f)
                reflectiveCurveToRelative(-19.5f, 6.6f, -22.8f, 16.4f)
                lineToRelative(-20.6f, 61.8f)
                lineToRelative(-13.2f, -59.4f)
                close()
            }
        }.build()
        return _FileWord!!
    }

@Suppress("ObjectPropertyName")
private var _FileWord: ImageVector? = null
