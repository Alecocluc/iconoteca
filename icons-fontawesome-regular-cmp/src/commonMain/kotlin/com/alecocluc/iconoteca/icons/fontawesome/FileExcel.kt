package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Regular.FileExcel: ImageVector
    get() {
        if (_FileExcel != null) {
            return _FileExcel!!
        }
        _FileExcel = ImageVector.Builder(
            name = "FileExcel",
            defaultWidth = 384.dp,
            defaultHeight = 512.dp,
            viewportWidth = 384f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(64f, 48f)
                lineToRelative(112f, 0f)
                lineToRelative(0f, 88f)
                curveToRelative(0f, 39.8f, 32.2f, 72f, 72f, 72f)
                lineToRelative(88f, 0f)
                lineToRelative(0f, 240f)
                curveToRelative(0f, 8.8f, -7.2f, 16f, -16f, 16f)
                lineTo(64f, 464f)
                curveToRelative(-8.8f, 0f, -16f, -7.2f, -16f, -16f)
                lineTo(48f, 64f)
                curveToRelative(0f, -8.8f, 7.2f, -16f, 16f, -16f)
                close()
                moveTo(224f, 67.9f)
                lineToRelative(92.1f, 92.1f)
                lineToRelative(-68.1f, 0f)
                curveToRelative(-13.3f, 0f, -24f, -10.7f, -24f, -24f)
                lineToRelative(0f, -68.1f)
                close()
                moveTo(64f, 0f)
                curveTo(28.7f, 0f, 0f, 28.7f, 0f, 64f)
                lineTo(0f, 448f)
                curveToRelative(0f, 35.3f, 28.7f, 64f, 64f, 64f)
                lineToRelative(256f, 0f)
                curveToRelative(35.3f, 0f, 64f, -28.7f, 64f, -64f)
                lineToRelative(0f, -261.5f)
                curveToRelative(0f, -17f, -6.7f, -33.3f, -18.7f, -45.3f)
                lineTo(242.7f, 18.7f)
                curveTo(230.7f, 6.7f, 214.5f, 0f, 197.5f, 0f)
                lineTo(64f, 0f)
                close()
                moveToRelative(99.2f, 265.6f)
                curveToRelative(-8f, -10.6f, -23f, -12.8f, -33.6f, -4.8f)
                reflectiveCurveToRelative(-12.8f, 23f, -4.8f, 33.6f)
                lineTo(162f, 344f)
                lineTo(124.8f, 393.6f)
                curveToRelative(-8f, 10.6f, -5.8f, 25.6f, 4.8f, 33.6f)
                reflectiveCurveToRelative(25.6f, 5.8f, 33.6f, -4.8f)
                lineTo(192f, 384f)
                lineTo(220.8f, 422.4f)
                curveToRelative(8f, 10.6f, 23f, 12.8f, 33.6f, 4.8f)
                reflectiveCurveToRelative(12.8f, -23f, 4.8f, -33.6f)
                lineTo(222f, 344f)
                lineTo(259.2f, 294.4f)
                curveToRelative(8f, -10.6f, 5.8f, -25.6f, -4.8f, -33.6f)
                reflectiveCurveToRelative(-25.6f, -5.8f, -33.6f, 4.8f)
                lineTo(192f, 304f)
                lineTo(163.2f, 265.6f)
                close()
            }
        }.build()
        return _FileExcel!!
    }

@Suppress("ObjectPropertyName")
private var _FileExcel: ImageVector? = null
