package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.FileExcel: ImageVector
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
                moveTo(164f, 266.7f)
                curveToRelative(-7.4f, -11f, -22.3f, -14f, -33.3f, -6.7f)
                reflectiveCurveToRelative(-14f, 22.3f, -6.7f, 33.3f)
                lineTo(163.2f, 352f)
                lineTo(124f, 410.7f)
                curveToRelative(-7.4f, 11f, -4.4f, 25.9f, 6.7f, 33.3f)
                reflectiveCurveToRelative(25.9f, 4.4f, 33.3f, -6.7f)
                lineToRelative(28f, -42f)
                lineToRelative(28f, 42f)
                curveToRelative(7.4f, 11f, 22.3f, 14f, 33.3f, 6.7f)
                reflectiveCurveToRelative(14f, -22.3f, 6.7f, -33.3f)
                lineTo(220.8f, 352f)
                lineTo(260f, 293.3f)
                curveToRelative(7.4f, -11f, 4.4f, -25.9f, -6.7f, -33.3f)
                reflectiveCurveToRelative(-25.9f, -4.4f, -33.3f, 6.7f)
                lineToRelative(-28f, 42f)
                lineToRelative(-28f, -42f)
                close()
            }
        }.build()
        return _FileExcel!!
    }

@Suppress("ObjectPropertyName")
private var _FileExcel: ImageVector? = null
