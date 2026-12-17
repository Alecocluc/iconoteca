package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.FileImage: ImageVector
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
                moveTo(128f, 256f)
                arcToRelative(32f, 32f, 0f, true, false, -64f, 0f)
                arcToRelative(32f, 32f, 0f, true, false, 64f, 0f)
                close()
                moveTo(92.6f, 448f)
                lineToRelative(198.8f, 0f)
                curveToRelative(15.8f, 0f, 28.6f, -12.8f, 28.6f, -28.6f)
                curveToRelative(0f, -7.3f, -2.8f, -14.4f, -7.9f, -19.7f)
                lineTo(215.3f, 297.9f)
                curveToRelative(-6f, -6.3f, -14.4f, -9.9f, -23.2f, -9.9f)
                lineToRelative(-0.3f, 0f)
                curveToRelative(-8.8f, 0f, -17.1f, 3.6f, -23.2f, 9.9f)
                lineTo(71.9f, 399.7f)
                curveTo(66.8f, 405f, 64f, 412.1f, 64f, 419.4f)
                curveTo(64f, 435.2f, 76.8f, 448f, 92.6f, 448f)
                close()
            }
        }.build()
        return _FileImage!!
    }

@Suppress("ObjectPropertyName")
private var _FileImage: ImageVector? = null
