package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Regular.FileImage: ImageVector
    get() {
        if (_FileImage != null) {
            return _FileImage!!
        }
        _FileImage = ImageVector.Builder(
            name = "FileImage",
            defaultWidth = 384.dp,
            defaultHeight = 512.dp,
            viewportWidth = 384f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(176f, 48f)
                lineTo(64f, 48f)
                curveToRelative(-8.8f, 0f, -16f, 7.2f, -16f, 16f)
                lineToRelative(0f, 384f)
                curveToRelative(0f, 8.8f, 7.2f, 16f, 16f, 16f)
                lineToRelative(256f, 0f)
                curveToRelative(8.8f, 0f, 16f, -7.2f, 16f, -16f)
                lineToRelative(0f, -240f)
                lineToRelative(-88f, 0f)
                curveToRelative(-39.8f, 0f, -72f, -32.2f, -72f, -72f)
                lineToRelative(0f, -88f)
                close()
                moveTo(316.1f, 160f)
                lineTo(224f, 67.9f)
                lineTo(224f, 136f)
                curveToRelative(0f, 13.3f, 10.7f, 24f, 24f, 24f)
                lineToRelative(68.1f, 0f)
                close()
                moveTo(0f, 64f)
                curveTo(0f, 28.7f, 28.7f, 0f, 64f, 0f)
                lineTo(197.5f, 0f)
                curveToRelative(17f, 0f, 33.3f, 6.7f, 45.3f, 18.7f)
                lineTo(365.3f, 141.3f)
                curveToRelative(12f, 12f, 18.7f, 28.3f, 18.7f, 45.3f)
                lineTo(384f, 448f)
                curveToRelative(0f, 35.3f, -28.7f, 64f, -64f, 64f)
                lineTo(64f, 512f)
                curveToRelative(-35.3f, 0f, -64f, -28.7f, -64f, -64f)
                lineTo(0f, 64f)
                close()
                moveTo(259.4f, 432f)
                lineToRelative(-134.8f, 0f)
                curveToRelative(-15.8f, 0f, -28.6f, -12.8f, -28.6f, -28.6f)
                curveToRelative(0f, -6.4f, 2.1f, -12.5f, 6f, -17.6f)
                lineToRelative(67.6f, -86.9f)
                curveTo(175f, 292f, 183.3f, 288f, 192f, 288f)
                reflectiveCurveToRelative(17f, 4f, 22.4f, 10.9f)
                lineTo(282f, 385.9f)
                curveToRelative(3.9f, 5f, 6f, 11.2f, 6f, 17.6f)
                curveToRelative(0f, 15.8f, -12.8f, 28.6f, -28.6f, 28.6f)
                close()
                moveTo(112f, 224f)
                arcToRelative(32f, 32f, 0f, true, true, 0f, 64f)
                arcToRelative(32f, 32f, 0f, true, true, 0f, -64f)
                close()
            }
        }.build()
        return _FileImage!!
    }

@Suppress("ObjectPropertyName")
private var _FileImage: ImageVector? = null
